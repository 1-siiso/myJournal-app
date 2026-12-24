package com.example.myjournal.domain.model

enum class AppThemeMode {
    SYSTEM, LIGHT, DARK
}

data class UserProfile(
    val username: String = "",
    val profilePictureUri: String? = null,
    val isJournalLocked: Boolean = true,
    val pinCode: String = "",
    val pinLength: Int = 4,
    val isBiometricEnabled: Boolean = false,
    val autoLockTimeoutMinutes: Int = 5,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val isSetupCompleted: Boolean = false
)
