package com.example.myjournal.ui.screens.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.model.CalendarDayInfo
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.usecase.JournalUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject

data class CalendarUiState(
    val year: Int = Calendar.getInstance(TimeZone.getDefault()).get(Calendar.YEAR),
    val month: Int = Calendar.getInstance(TimeZone.getDefault()).get(Calendar.MONTH), // 0-11
    val selectedDay: Int? = Calendar.getInstance(TimeZone.getDefault()).get(Calendar.DAY_OF_MONTH),
    val calendarDays: List<CalendarDayInfo> = emptyList(),
    val selectedDayEntries: List<JournalEntry> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val journalUseCases: JournalUseCases
) : ViewModel() {

    private val _year = MutableStateFlow(Calendar.getInstance(TimeZone.getDefault()).get(Calendar.YEAR))
    private val _month = MutableStateFlow(Calendar.getInstance(TimeZone.getDefault()).get(Calendar.MONTH))
    private val _selectedDay = MutableStateFlow<Int?>(Calendar.getInstance(TimeZone.getDefault()).get(Calendar.DAY_OF_MONTH))

    val uiState: StateFlow<CalendarUiState> = combine(
        _year,
        _month,
        _selectedDay,
        journalUseCases.getEntries()
    ) { year, month, selDay, entries ->
        val calendarDays = journalUseCases.getCalendarMonth(entries, year, month, selDay)
        val selectedDayInfo = calendarDays.firstOrNull { it.isCurrentMonth && it.dayOfMonth == selDay }
        val dayEntries = selectedDayInfo?.entries ?: emptyList()

        CalendarUiState(
            year = year,
            month = month,
            selectedDay = selDay,
            calendarDays = calendarDays,
            selectedDayEntries = dayEntries,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CalendarUiState()
    )

    fun nextMonth() {
        var m = _month.value + 1
        var y = _year.value
        if (m > 11) {
            m = 0
            y++
        }
        _month.value = m
        _year.value = y
        _selectedDay.value = null
    }

    fun prevMonth() {
        var m = _month.value - 1
        var y = _year.value
        if (m < 0) {
            m = 11
            y--
        }
        _month.value = m
        _year.value = y
        _selectedDay.value = null
    }

    fun selectDay(dayOfMonth: Int) {
        _selectedDay.value = dayOfMonth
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
