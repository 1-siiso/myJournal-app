package com.example.myjournal.ui.screens.insights

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.*
import com.example.myjournal.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import java.util.*
import javax.inject.Inject

data class InsightsUiState(
    val selectedPeriod: InsightsPeriod = InsightsPeriod.MONTH,
    val insightsData: InsightsData = InsightsData(InsightsPeriod.MONTH),
    val calendarYear: Int = Calendar.getInstance().get(Calendar.YEAR),
    val calendarMonth: Int = Calendar.getInstance().get(Calendar.MONTH),
    val isLoading: Boolean = false
)

@HiltViewModel
class InsightsViewModel @Inject constructor(
    private val journalUseCases: JournalUseCases,
    private val getWritingActivityChartUseCase: GetWritingActivityChartUseCase,
    private val getMoodDistributionUseCase: GetMoodDistributionUseCase,
    private val getMoodCalendarUseCase: GetMoodCalendarUseCase,
    private val getWritingHabitsUseCase: GetWritingHabitsUseCase,
    private val getMediaMemoriesUseCase: GetMediaMemoriesUseCase,
    private val getPersonalMilestonesUseCase: GetPersonalMilestonesUseCase
) : ViewModel() {

    private val _selectedPeriod = MutableStateFlow(InsightsPeriod.MONTH)
    private val _calendarYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    private val _calendarMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH))

    val uiState: StateFlow<InsightsUiState> = combine(
        _selectedPeriod,
        _calendarYear,
        _calendarMonth,
        journalUseCases.getEntries()
    ) { period, year, month, entries ->
        val baseInsights = journalUseCases.getInsights(entries, period)
        val activityPoints = getWritingActivityChartUseCase(entries, period)
        val moodDist = getMoodDistributionUseCase(entries)
        val calendarDays = getMoodCalendarUseCase(entries, year, month)
        val habits = getWritingHabitsUseCase(entries)
        val mediaSummary = getMediaMemoriesUseCase(entries)
        val milestones = getPersonalMilestonesUseCase(entries, baseInsights.currentStreak)

        val enrichedInsights = baseInsights.copy(
            totalWords = habits.totalWords,
            avgWordsPerEntry = habits.avgWordsPerEntry,
            entriesPerWeek = habits.entriesPerWeek,
            mostActiveDay = habits.mostActiveDay,
            writingActivityPoints = activityPoints,
            moodDistribution = moodDist,
            calendarDays = calendarDays,
            mediaMemorySummary = mediaSummary,
            milestones = milestones
        )

        InsightsUiState(
            selectedPeriod = period,
            insightsData = enrichedInsights,
            calendarYear = year,
            calendarMonth = month,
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

    fun nextMonth() {
        var m = _calendarMonth.value + 1
        var y = _calendarYear.value
        if (m > 11) {
            m = 0
            y++
        }
        _calendarMonth.value = m
        _calendarYear.value = y
    }

    fun prevMonth() {
        var m = _calendarMonth.value - 1
        var y = _calendarYear.value
        if (m < 0) {
            m = 11
            y--
        }
        _calendarMonth.value = m
        _calendarYear.value = y
    }
}

