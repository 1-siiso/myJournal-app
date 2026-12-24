package com.example.myjournal.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import com.example.myjournal.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val userProfile: UserProfile = UserProfile(),
    val appVersion: String = "1.0.0 (Build 100)",
    val isLoading: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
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
