package com.example.myjournal.ui.screens.insights

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.InsightsData
import com.example.myjournal.domain.model.InsightsPeriod
import com.example.myjournal.domain.usecase.JournalUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class InsightsUiState(
    val selectedPeriod: InsightsPeriod = InsightsPeriod.MONTH,
    val insightsData: InsightsData = InsightsData(InsightsPeriod.MONTH),
    val isLoading: Boolean = false
)

@HiltViewModel
class InsightsViewModel @Inject constructor(
    journalUseCases: JournalUseCases
) : ViewModel() {

    private val _selectedPeriod = MutableStateFlow(InsightsPeriod.MONTH)

    val uiState: StateFlow<InsightsUiState> = combine(
        _selectedPeriod,
        journalUseCases.getEntries()
    ) { period, entries ->
        val insights = journalUseCases.getInsights(entries, period)
        InsightsUiState(
            selectedPeriod = period,
            insightsData = insights,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = InsightsUiState()
    )

    fun setPeriod(period: InsightsPeriod) {
        _selectedPeriod.value = period
    }
}
