package com.example.myjournal.data.repository

import android.content.Context
import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context
) : UserPreferencesRepository {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _userProfile = MutableStateFlow(loadProfile())

    private fun loadProfile(): UserProfile {
        val savedTheme = prefs.getString(KEY_THEME_MODE, AppThemeMode.SYSTEM.name)
        val themeMode = AppThemeMode.entries.firstOrNull { it.name == savedTheme }
            ?: AppThemeMode.SYSTEM

        return UserProfile(
            username = prefs.getString(KEY_USERNAME, "") ?: "",
            profilePictureUri = prefs.getString(KEY_PROFILE_PIC_URI, null),
            isJournalLocked = prefs.getBoolean(KEY_IS_LOCKED, false),
            pinCode = prefs.getString(KEY_PIN_CODE, "") ?: "",
            pinLength = prefs.getInt(KEY_PIN_LENGTH, 4),
            isBiometricEnabled = prefs.getBoolean(KEY_BIOMETRIC_ENABLED, false),
            autoLockTimeoutMinutes = prefs.getInt(KEY_AUTO_LOCK_MINUTES, 5),
            themeMode = themeMode,
            isSetupCompleted = prefs.getBoolean(KEY_SETUP_COMPLETED, false)
        )
    }

    private fun updateAndSave(transform: (UserProfile) -> UserProfile) {
        val updated = transform(_userProfile.value)
        _userProfile.value = updated
        prefs.edit().apply {
            putString(KEY_USERNAME, updated.username)
            if (updated.profilePictureUri != null) {
                putString(KEY_PROFILE_PIC_URI, updated.profilePictureUri)
            } else {
                remove(KEY_PROFILE_PIC_URI)
            }
            putBoolean(KEY_IS_LOCKED, updated.isJournalLocked)
            putString(KEY_PIN_CODE, updated.pinCode)
            putInt(KEY_PIN_LENGTH, updated.pinLength)
            putBoolean(KEY_BIOMETRIC_ENABLED, updated.isBiometricEnabled)
            putInt(KEY_AUTO_LOCK_MINUTES, updated.autoLockTimeoutMinutes)
            putString(KEY_THEME_MODE, updated.themeMode.name)
            putBoolean(KEY_SETUP_COMPLETED, updated.isSetupCompleted)
            apply()
        }
    }

    override fun getUserProfile(): Flow<UserProfile> = _userProfile

    override suspend fun updateUsername(name: String) {
        updateAndSave { it.copy(username = name) }
    }

    override suspend fun updateProfilePicture(uri: String?) {
        updateAndSave { it.copy(profilePictureUri = uri) }
    }

    override suspend fun setJournalLocked(locked: Boolean) {
        updateAndSave { it.copy(isJournalLocked = locked) }
    }

    override suspend fun updatePin(pin: String) {
        updateAndSave { it.copy(pinCode = pin) }
    }

    override suspend fun setBiometricEnabled(enabled: Boolean) {
        updateAndSave { it.copy(isBiometricEnabled = enabled) }
    }

    override suspend fun setAutoLockTimeout(minutes: Int) {
        updateAndSave { it.copy(autoLockTimeoutMinutes = minutes) }
    }

    override suspend fun setThemeMode(themeMode: AppThemeMode) {
        updateAndSave { it.copy(themeMode = themeMode) }
    }

    override suspend fun completeSetup(username: String, pin: String, pinLength: Int) {
        updateAndSave {
            it.copy(
                username = username,
                pinCode = pin,
                pinLength = pinLength,
                isJournalLocked = true,
                isSetupCompleted = true
            )
        }
    }

    private companion object {
        const val PREFS_NAME = "my_journal_prefs"
        const val KEY_USERNAME = "username"
        const val KEY_PROFILE_PIC_URI = "profile_picture_uri"
        const val KEY_IS_LOCKED = "is_journal_locked"
        const val KEY_PIN_CODE = "pin_code"
        const val KEY_PIN_LENGTH = "pin_length"
        const val KEY_BIOMETRIC_ENABLED = "is_biometric_enabled"
        const val KEY_AUTO_LOCK_MINUTES = "auto_lock_timeout_minutes"
        const val KEY_THEME_MODE = "theme_mode"
        const val KEY_SETUP_COMPLETED = "is_setup_completed"
    }
}
