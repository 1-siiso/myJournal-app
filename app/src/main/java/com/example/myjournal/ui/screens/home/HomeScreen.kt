package com.example.myjournal.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.ui.components.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onNewEntryClick: () -> Unit,
    onEntryClick: (Long) -> Unit,
    onDeleteEntry: (JournalEntry) -> Unit,
    onToggleFavorite: (JournalEntry) -> Unit,
    onToggleLock: () -> Unit,
    onArchiveClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("EEE, MMM d", Locale.getDefault())
    val currentDateStr = dateFormat.format(Date())
    val user = uiState.userProfile
    val dashboard = uiState.dashboardData

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewEntryClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "New Memory")
            }
        }
    ) { paddingVals ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Header: Date & Personalized Greeting
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = currentDateStr,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Good morning, ${user.username}",
                            style = MaterialTheme.typography.displayLarge
                        )
                    }

                    IconButton(onClick = onToggleLock) {
                        Icon(
                            imageVector = if (user.isJournalLocked) Icons.Default.Lock else Icons.Default.LockOpen,
                            contentDescription = "Lock journal",
                            tint = if (user.isJournalLocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Today's Reflection Card
            item {
                TodayReflectionCard(
                    hasWrittenToday = dashboard.todayEntry != null,
                    onWriteClick = {
                        if (dashboard.todayEntry != null) {
                            onEntryClick(dashboard.todayEntry.id)
                        } else {
                            onNewEntryClick()
                        }
                    }
                )
            }

            // Stats Row: Total Entries & Writing Streak
            item {
                JournalStatsSummaryCard(
                    totalEntries = dashboard.totalEntries,
                    currentStreak = dashboard.currentStreak
                )
            }

            // Favorite Memory Card
            if (dashboard.topFavoriteEntry != null) {
                item {
                    FavoriteMemoryCard(
                        entry = dashboard.topFavoriteEntry,
                        onCardClick = onEntryClick,
                        onSeeAllClick = onArchiveClick
                    )
                }
            }

            // Recent Entries List
            item {
                RecentEntriesSection(
                    entries = dashboard.recentEntries,
                    onEntryClick = onEntryClick,
                    onDeleteEntry = onDeleteEntry,
                    onToggleFavorite = onToggleFavorite,
                    onArchiveClick = onArchiveClick
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
