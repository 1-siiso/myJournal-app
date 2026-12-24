package com.example.myjournal.data.repository

import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesRepositoryImpl @Inject constructor() : UserPreferencesRepository {

    private val _userProfile = MutableStateFlow(UserProfile(username = "Elena", isJournalLocked = false))

    override fun getUserProfile(): Flow<UserProfile> = _userProfile

    override suspend fun updateUsername(name: String) {
        _userProfile.value = _userProfile.value.copy(username = name)
    }

    override suspend fun setJournalLocked(locked: Boolean) {
        _userProfile.value = _userProfile.value.copy(isJournalLocked = locked)
    }
}
