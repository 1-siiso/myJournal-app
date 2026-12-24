package com.example.myjournal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.ui.components.HistorySearchAndFilterBar
import com.example.myjournal.ui.components.JournalCardItem
import com.example.myjournal.ui.screens.history.HistoryUiState

@Composable
fun HistoryScreen(
    uiState: HistoryUiState,
    onSearchChange: (String) -> Unit,
    onSortChange: (com.example.myjournal.domain.usecase.SortOrder) -> Unit,
    onMoodSelect: (com.example.myjournal.domain.model.Mood?) -> Unit,
    onFavoritesToggle: () -> Unit,
    onEntryClick: (Long) -> Unit,
    onDeleteEntry: (JournalEntry) -> Unit,
    onToggleFavorite: (JournalEntry) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingVals ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Journal Archive",
                style = MaterialTheme.typography.displayLarge
            )

            HistorySearchAndFilterBar(
                searchQuery = uiState.searchQuery,
                onSearchQueryChange = onSearchChange,
                sortOrder = uiState.sortOrder,
                onSortOrderChange = onSortChange,
                selectedMood = uiState.selectedMood,
                onMoodSelected = onMoodSelect,
                favoritesOnly = uiState.favoritesOnly,
                onFavoritesToggle = onFavoritesToggle
            )

            if (uiState.entries.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (uiState.searchQuery.isNotBlank() || uiState.selectedMood != null || uiState.favoritesOnly)
                                "No matching journal memories found."
                            else
                                "Your journal archive is empty.",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(uiState.entries) { entry ->
                        JournalCardItem(
                            entry = entry,
                            onClick = { onEntryClick(entry.id) },
                            onDelete = { onDeleteEntry(entry) },
                            onToggleFavorite = { onToggleFavorite(entry) }
                        )
                    }
                }
            }
        }
    }
}
