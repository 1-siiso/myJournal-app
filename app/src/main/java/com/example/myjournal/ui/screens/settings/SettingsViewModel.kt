package com.example.myjournal.ui.screens.settings

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.MediaAttachment
import com.example.myjournal.domain.model.MediaType
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import com.example.myjournal.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class SettingsUiState(
    val userProfile: UserProfile = UserProfile(),
    val appVersion: String = "1.0.0 (Build 100)",
    val isLoading: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val preferencesRepository: UserPreferencesRepository,
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val updateSecuritySettingsUseCase: UpdateSecuritySettingsUseCase,
    private val updateThemeUseCase: UpdateThemeUseCase,
    private val deleteAllDataUseCase: DeleteAllDataUseCase,
    private val journalUseCases: JournalUseCases
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = preferencesRepository.getUserProfile()
        .map { profile ->
            SettingsUiState(userProfile = profile)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SettingsUiState()
        )

    fun updateUsername(name: String) {
        viewModelScope.launch {
            updateProfileUseCase.updateUsername(name)
        }
    }

    fun updateProfilePicture(uri: String?) {
        viewModelScope.launch {
            updateProfileUseCase.updateProfilePicture(uri)
        }
    }

    fun setJournalLocked(locked: Boolean) {
        viewModelScope.launch {
            updateSecuritySettingsUseCase.setLocked(locked)
        }
    }

    fun updatePin(pin: String) {
        viewModelScope.launch {
            updateSecuritySettingsUseCase.updatePin(pin)
        }
    }

    fun setBiometric(enabled: Boolean) {
        viewModelScope.launch {
            updateSecuritySettingsUseCase.setBiometric(enabled)
        }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch {
            updateThemeUseCase(mode)
        }
    }

    fun exportJsonBackup(uri: Uri, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                try {
                    val memories = journalUseCases.getEntries().first()
                    val root = JSONObject()
                    root.put("app", "MyJournal")
                    root.put("exportedAt", System.currentTimeMillis())
                    val arr = JSONArray()
                    memories.forEach { memory ->
                        val obj = JSONObject().apply {
                            put("title", memory.title)
                            put("content", memory.content)
                            put("mood", memory.mood.title)
                            put("timestamp", memory.timestamp)
                            put("isFavorite", memory.isFavorite)
                            val mediaArr = JSONArray()
                            memory.mediaAttachments.forEach { m ->
                                mediaArr.put(JSONObject().apply {
                                    put("uri", m.uri)
                                    put("type", m.type.name)
                                    put("timestamp", m.timestamp)
                                })
                            }
                            put("mediaAttachments", mediaArr)
                        }
                        arr.put(obj)
                    }
                    root.put("memories", arr)

                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(root.toString(2).toByteArray(Charsets.UTF_8))
                    } ?: return@withContext Pair(false, "Could not open file for writing")

                    Pair(true, "Exported ${memories.size} memories to JSON")
                } catch (e: Exception) {
                    Pair(false, "Export failed: ${e.message ?: "Unknown error"}")
                }
            }
            onResult(result.first, result.second)
        }
    }

    fun exportTextBackup(uri: Uri, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                try {
                    val memories = journalUseCases.getEntries().first()
                    val sdf = SimpleDateFormat("EEE, MMM d, yyyy • h:mm a", Locale.getDefault())
                    val sb = StringBuilder()
                    sb.appendLine("MyJournal Memories Export")
                    sb.appendLine("=========================")
                    sb.appendLine()
                    memories.forEach { memory ->
                        sb.appendLine(memory.title)
                        sb.appendLine("${sdf.format(Date(memory.timestamp))} | Mood: ${memory.mood.title}${if (memory.isFavorite) " | ★ Favorite" else ""}")
                        sb.appendLine()
                        sb.appendLine(memory.content)
                        if (memory.mediaAttachments.isNotEmpty()) {
                            sb.appendLine()
                            sb.appendLine("Attachments: ${memory.mediaAttachments.size}")
                        }
                        sb.appendLine()
                        sb.appendLine("-------------------------")
                        sb.appendLine()
                    }

                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(sb.toString().toByteArray(Charsets.UTF_8))
                    } ?: return@withContext Pair(false, "Could not open file for writing")

                    Pair(true, "Exported ${memories.size} memories as text")
                } catch (e: Exception) {
                    Pair(false, "Export failed: ${e.message ?: "Unknown error"}")
                }
            }
            onResult(result.first, result.second)
        }
    }

    fun importJsonBackup(uri: Uri, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                try {
                    val text = context.contentResolver.openInputStream(uri)?.use { input ->
                        input.bufferedReader(Charsets.UTF_8).readText()
                    } ?: return@withContext Pair(false, "Could not read backup file")

                    val root = JSONObject(text)
                    val arr = root.optJSONArray("memories")
                        ?: root.optJSONArray("entries")
                        ?: return@withContext Pair(false, "Invalid backup file format")

                    var count = 0
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val mediaList = mutableListOf<MediaAttachment>()
                        val mediaArr = obj.optJSONArray("mediaAttachments")
                        if (mediaArr != null) {
                            for (j in 0 until mediaArr.length()) {
                                val m = mediaArr.getJSONObject(j)
                                val type = try {
                                    MediaType.valueOf(m.optString("type", "IMAGE"))
                                } catch (_: Exception) {
                                    MediaType.IMAGE
                                }
                                mediaList.add(
                                    MediaAttachment(
                                        entryId = 0L,
                                        uri = m.optString("uri", ""),
                                        type = type,
                                        timestamp = m.optLong("timestamp", System.currentTimeMillis())
                                    )
                                )
                            }
                        }

                        val memory = JournalEntry(
                            id = 0L,
                            title = obj.optString("title", "Imported Memory"),
                            content = obj.optString("content", ""),
                            mood = Mood.fromTitle(obj.optString("mood", "Calm")),
                            timestamp = obj.optLong("timestamp", System.currentTimeMillis()),
                            isFavorite = obj.optBoolean("isFavorite", false),
                            mediaAttachments = mediaList
                        )
                        journalUseCases.saveEntry(memory)
                        count++
                    }

                    Pair(true, "Imported $count memories")
                } catch (e: Exception) {
                    Pair(false, "Import failed: ${e.message ?: "Invalid JSON"}")
                }
            }
            onResult(result.first, result.second)
        }
    }

    fun deleteAllData() {
        viewModelScope.launch {
            journalUseCases.getEntries().first().let { entries ->
                deleteAllDataUseCase(entries)
            }
        }
    }

    fun clearMessage() {
        // Clear status message if needed
    }
}
