package com.example.myjournal.domain.repository

import com.example.myjournal.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    fun getUserProfile(): Flow<UserProfile>
    suspend fun updateUsername(name: String)
    suspend fun setJournalLocked(locked: Boolean)
}
