package com.example.myjournal.domain.repository

import com.example.myjournal.domain.model.AppThemeMode
import com.example.myjournal.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    fun getUserProfile(): Flow<UserProfile>
    suspend fun updateUsername(name: String)
    suspend fun updateProfilePicture(uri: String?)
    suspend fun setJournalLocked(locked: Boolean)
    suspend fun updatePin(pin: String)
    suspend fun setBiometricEnabled(enabled: Boolean)
    suspend fun setAutoLockTimeout(minutes: Int)
    suspend fun setThemeMode(themeMode: AppThemeMode)
    suspend fun completeSetup(username: String, pin: String, pinLength: Int)
}
