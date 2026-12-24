package com.example.myjournal.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.MediaAttachment
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.usecase.JournalUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JournalEditorViewModel @Inject constructor(
    private val journalUseCases: JournalUseCases
) : ViewModel() {

    private val _currentEntry = MutableStateFlow<JournalEntry?>(null)
    val currentEntry: StateFlow<JournalEntry?> = _currentEntry

    fun loadEntry(entryId: Long) {
        if (entryId <= 0L) {
            _currentEntry.value = null
            return
        }
        viewModelScope.launch {
            journalUseCases.getEntryById(entryId).collect { entry ->
                _currentEntry.value = entry
            }
        }
    }

    fun saveEntry(
        title: String,
        content: String,
        mood: Mood,
        isFavorite: Boolean,
        mediaAttachments: List<MediaAttachment>,
        onSaved: () -> Unit
    ) {
        viewModelScope.launch {
            val existing = _currentEntry.value
            val entryToSave = JournalEntry(
                id = existing?.id ?: 0L,
                title = title.trim().ifBlank { "Untitled Memory" },
                content = content,
                mood = mood,
                timestamp = existing?.timestamp ?: System.currentTimeMillis(),
                isFavorite = isFavorite,
                mediaAttachments = mediaAttachments
            )
            journalUseCases.saveEntry(entryToSave)
            onSaved()
        }
    }

    fun toggleFavorite(isFavorite: Boolean) {
        val existing = _currentEntry.value ?: return
        viewModelScope.launch {
            journalUseCases.toggleFavorite(existing.id, isFavorite)
        }
    }
}
