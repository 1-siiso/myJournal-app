package com.example.myjournal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.ui.components.*
import com.example.myjournal.ui.screens.calendar.CalendarUiState

@Composable
fun CalendarScreen(
    uiState: CalendarUiState,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDayClick: (Int) -> Unit,
    onEntryClick: (Long) -> Unit,
    onDeleteEntry: (JournalEntry) -> Unit,
    onToggleFavorite: (JournalEntry) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingVals ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                CalendarMonthHeader(
                    year = uiState.year,
                    month = uiState.month,
                    onPrevMonth = onPrevMonth,
                    onNextMonth = onNextMonth
                )
            }

            item {
                CalendarGridComponent(
                    calendarDays = uiState.calendarDays,
                    onDayClick = onDayClick
                )
            }

            item {
                SelectedDateEntriesSection(
                    selectedDay = uiState.selectedDay,
                    selectedMonth = uiState.month,
                    selectedYear = uiState.year,
                    entries = uiState.selectedDayEntries,
                    onEntryClick = onEntryClick,
                    onDeleteEntry = onDeleteEntry,
                    onToggleFavorite = onToggleFavorite
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
