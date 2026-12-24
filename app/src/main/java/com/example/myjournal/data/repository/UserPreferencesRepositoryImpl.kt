package com.example.myjournal.data.repository

import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesRepositoryImpl @Inject constructor() : UserPreferencesRepository {

    private val _userProfile = MutableStateFlow(
        UserProfile(
            username = "",
            isJournalLocked = false,
            isSetupCompleted = false
        )
    )

    override fun getUserProfile(): Flow<UserProfile> = _userProfile

    override suspend fun updateUsername(name: String) {
        _userProfile.value = _userProfile.value.copy(username = name)
    }

    override suspend fun updateProfilePicture(uri: String?) {
        _userProfile.value = _userProfile.value.copy(profilePictureUri = uri)
    }

    override suspend fun setJournalLocked(locked: Boolean) {
        _userProfile.value = _userProfile.value.copy(isJournalLocked = locked)
    }

    override suspend fun updatePin(pin: String) {
        _userProfile.value = _userProfile.value.copy(pinCode = pin)
    }

    override suspend fun setBiometricEnabled(enabled: Boolean) {
        _userProfile.value = _userProfile.value.copy(isBiometricEnabled = enabled)
    }

    override suspend fun setAutoLockTimeout(minutes: Int) {
        _userProfile.value = _userProfile.value.copy(autoLockTimeoutMinutes = minutes)
    }

    override suspend fun setThemeMode(themeMode: AppThemeMode) {
        _userProfile.value = _userProfile.value.copy(themeMode = themeMode)
    }

    override suspend fun completeSetup(username: String, pin: String, pinLength: Int) {
        _userProfile.value = _userProfile.value.copy(
            username = username,
            pinCode = pin,
            pinLength = pinLength,
            isJournalLocked = true,
            isSetupCompleted = true
        )
    }
}
