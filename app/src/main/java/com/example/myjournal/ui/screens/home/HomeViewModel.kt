package com.example.myjournal.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.UserProfile
import com.example.myjournal.domain.repository.UserPreferencesRepository
import com.example.myjournal.domain.usecase.HomeDashboardData
import com.example.myjournal.domain.usecase.JournalUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val userProfile: UserProfile = UserProfile(),
    val dashboardData: HomeDashboardData = HomeDashboardData(),
    val isLoading: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val journalUseCases: JournalUseCases,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        userPreferencesRepository.getUserProfile(),
        journalUseCases.getEntries()
    ) { profile, entries ->
        val dashboardData = journalUseCases.getHomeDashboard(entries)
        HomeUiState(
            userProfile = profile,
            dashboardData = dashboardData,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )

    fun toggleJournalLock() {
        viewModelScope.launch {
            val currentLocked = uiState.value.userProfile.isJournalLocked
            userPreferencesRepository.setJournalLocked(!currentLocked)
        }
    }

    fun deleteEntry(entry: JournalEntry) {
        viewModelScope.launch {
            journalUseCases.deleteEntry(entry)
        }
    }

    fun toggleFavorite(entry: JournalEntry) {
        viewModelScope.launch {
            journalUseCases.toggleFavorite(entry.id, !entry.isFavorite)
        }
    }
}
