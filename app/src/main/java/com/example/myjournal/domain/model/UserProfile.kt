package com.example.myjournal.domain.model

enum class AppThemeMode {
    SYSTEM, LIGHT, DARK
}

data class UserProfile(
    val username: String = "Elena",
    val profilePictureUri: String? = null,
    val isJournalLocked: Boolean = false,
    val pinCode: String = "",
    val isBiometricEnabled: Boolean = false,
    val autoLockTimeoutMinutes: Int = 5,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM
)
