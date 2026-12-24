package com.example.myjournal.ui.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.usecase.JournalUseCases
import com.example.myjournal.domain.usecase.SortOrder
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HistoryUiState(
    val searchQuery: String = "",
    val sortOrder: SortOrder = SortOrder.NEWEST,
    val selectedMood: Mood? = null,
    val favoritesOnly: Boolean = false,
    val entries: List<JournalEntry> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val journalUseCases: JournalUseCases
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _sortOrder = MutableStateFlow(SortOrder.NEWEST)
    private val _selectedMood = MutableStateFlow<Mood?>(null)
    private val _favoritesOnly = MutableStateFlow(false)

    val uiState: StateFlow<HistoryUiState> = combine(
        _searchQuery,
        _sortOrder,
        _selectedMood,
        _favoritesOnly,
        journalUseCases.getEntries()
    ) { query, sort, mood, favs, allEntries ->
        val filtered = journalUseCases.getHistoryEntries(
            entries = allEntries,
            query = query,
            sortOrder = sort,
            selectedMood = mood,
            favoritesOnly = favs
        )

        HistoryUiState(
            searchQuery = query,
            sortOrder = sort,
            selectedMood = mood,
            favoritesOnly = favs,
            entries = filtered,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HistoryUiState()
    )

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSortOrder(sort: SortOrder) {
        _sortOrder.value = sort
    }

    fun setSelectedMood(mood: Mood?) {
        _selectedMood.value = if (_selectedMood.value == mood) null else mood
    }

    fun toggleFavoritesOnly() {
        _favoritesOnly.value = !_favoritesOnly.value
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
