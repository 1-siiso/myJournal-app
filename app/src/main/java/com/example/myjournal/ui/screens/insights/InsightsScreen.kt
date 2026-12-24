package com.example.myjournal.ui.screens.insights

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.InsightsPeriod
import com.example.myjournal.domain.model.Milestone
import com.example.myjournal.domain.model.MoodCalendarDay
import com.example.myjournal.ui.components.*

@Composable
fun InsightsScreen(
    uiState: InsightsUiState,
    onPeriodSelected: (InsightsPeriod) -> Unit,
    onNavigateToEditor: () -> Unit,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onEntryClick: (Long) -> Unit
) {
    val data = uiState.insightsData
    var selectedDayDialog by remember { mutableStateOf<MoodCalendarDay?>(null) }
    var selectedMilestoneDialog by remember { mutableStateOf<Milestone?>(null) }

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
            // Header & Period selector
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Personal reflection",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Your Insights",
                        style = MaterialTheme.typography.displayLarge
                    )
                    Text(
                        text = "A little look into your journey.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Period selector pills
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(50))
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    InsightsPeriod.entries.forEach { period ->
                        val selected = uiState.selectedPeriod == period
                        val bg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow
                        val textColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(50))
                                .background(bg)
                                .clickable { onPeriodSelected(period) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = period.displayName,
                                style = MaterialTheme.typography.labelMedium,
                                color = textColor
                            )
                        }
                    }
                }
            }

            // Empty State or Analytics Dashboard
            if (data.totalEntries == 0) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Your story starts here.",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "Write your first journal memory and your personal insights will appear here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(onClick = onNavigateToEditor) {
                                Text("Write Memory")
                            }
                        }
                    }
                }
            } else {
                // 1. Overview Statistics Cards
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(
                                title = "Memories",
                                value = data.totalEntries.toString(),
                                icon = Icons.Default.MenuBook,
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Current streak",
                                value = "${data.currentStreak} days",
                                icon = Icons.Default.LocalFireDepartment,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(
                                title = "Favorites",
                                value = data.favoriteCount.toString(),
                                icon = Icons.Default.Favorite,
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                title = "Media items",
                                value = data.mediaCount.toString(),
                                icon = Icons.Default.PermMedia,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // 2. Writing Activity Charts (Part 2)
                item {
                    WritingActivityChartComponent(activityPoints = data.writingActivityPoints)
                }

                // 3. Mood Distribution (Part 2)
                item {
                    MoodDistributionComponent(distribution = data.moodDistribution)
                }

                // 4. Mood Calendar (Part 2)
                item {
                    MoodCalendarComponent(
                        year = uiState.calendarYear,
                        month = uiState.calendarMonth,
                        calendarDays = data.calendarDays,
                        onPrevMonth = onPrevMonth,
                        onNextMonth = onNextMonth,
                        onDayClick = { day ->
                            if (day.hasEntries) {
                                selectedDayDialog = day
                            }
                        }
                    )
                }

                // 5. Writing Habits (Part 2)
                item {
                    WritingHabitsComponent(data = data)
                }

                // 6. Media Memories & Recent Memories (Part 3)
                item {
                    MediaMemoriesComponent(summary = data.mediaMemorySummary)
                }

                item {
                    RecentMemoriesGrid(
                        attachments = data.mediaMemorySummary.recentAttachments,
                        onEntryClick = onEntryClick
                    )
                }

                // 7. Personal Milestones (Part 3)
                item {
                    PersonalMilestonesGrid(
                        milestones = data.milestones,
                        onMilestoneClick = { milestone ->
                            selectedMilestoneDialog = milestone
                        }
                    )
                }
            }
        }
    }

    selectedDayDialog?.let { day ->
        DateEntriesDialog(
            day = day,
            onDismiss = { selectedDayDialog = null },
            onEntryClick = { entryId ->
                selectedDayDialog = null
                onEntryClick(entryId)
            }
        )
    }

    selectedMilestoneDialog?.let { milestone ->
        MilestoneDetailDialog(
            milestone = milestone,
            onDismiss = { selectedMilestoneDialog = null }
        )
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.surfaceContainerLow,
    contentColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = contentColor
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                color = contentColor
            )
        }
    }
}
