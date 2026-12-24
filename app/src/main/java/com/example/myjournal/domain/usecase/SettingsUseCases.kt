package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.repository.JournalRepository
import com.example.myjournal.domain.repository.UserPreferencesRepository
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository
) {
    suspend fun updateUsername(name: String) = preferencesRepository.updateUsername(name)
    suspend fun updateProfilePicture(uri: String?) = preferencesRepository.updateProfilePicture(uri)
}

class UpdateSecuritySettingsUseCase @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository
) {
    suspend fun setLocked(locked: Boolean) = preferencesRepository.setJournalLocked(locked)
    suspend fun updatePin(pin: String) = preferencesRepository.updatePin(pin)
    suspend fun setBiometric(enabled: Boolean) = preferencesRepository.setBiometricEnabled(enabled)
    suspend fun setAutoLock(minutes: Int) = preferencesRepository.setAutoLockTimeout(minutes)
}

class UpdateThemeUseCase @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository
) {
    suspend operator fun invoke(mode: AppThemeMode) = preferencesRepository.setThemeMode(mode)
}

class DeleteAllDataUseCase @Inject constructor(
    private val journalRepository: JournalRepository
) {
    suspend operator fun invoke(entries: List<JournalEntry>) {
        entries.forEach { journalRepository.deleteEntry(it) }
    }
}
