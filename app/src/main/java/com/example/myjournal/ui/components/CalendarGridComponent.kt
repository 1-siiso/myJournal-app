package com.example.myjournal.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.CalendarDayInfo

@Composable
fun CalendarGridComponent(
    calendarDays: List<CalendarDayInfo>,
    onDayClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        shape = MaterialTheme.shapes.large,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Days of Week Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa").forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Grid Cells
            val rows = calendarDays.chunked(7)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { weekDays ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        weekDays.forEach { dayInfo ->
                            CalendarDayCell(
                                dayInfo = dayInfo,
                                onClick = {
                                    if (dayInfo.isCurrentMonth) {
                                        onDayClick(dayInfo.dayOfMonth)
                                    }
                                }
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = "Memory recorded",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.tertiary)
                    )
                    Text(
                        text = "Favorite memory",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun CalendarDayCell(
    dayInfo: CalendarDayInfo,
    onClick: () -> Unit
) {
    val isCurrent = dayInfo.isCurrentMonth
    val hasEntries = dayInfo.hasEntries
    val isSelected = dayInfo.isSelected
    val isFavoriteDay = dayInfo.entries.any { it.isFavorite }

    val containerColor = when {
        !isCurrent -> MaterialTheme.colorScheme.surfaceContainerLow
        isSelected -> MaterialTheme.colorScheme.primary
        hasEntries && isFavoriteDay -> MaterialTheme.colorScheme.tertiaryContainer
        hasEntries -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }

    val textColor = when {
        !isCurrent -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.38f)
        isSelected -> MaterialTheme.colorScheme.onPrimary
        hasEntries && isFavoriteDay -> MaterialTheme.colorScheme.onTertiaryContainer
        hasEntries -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }

    val dotColor = when {
        isSelected -> MaterialTheme.colorScheme.onPrimary
        isFavoriteDay -> MaterialTheme.colorScheme.tertiary
        hasEntries -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }

    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(containerColor)
            .clickable(enabled = isCurrent, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (isCurrent) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${dayInfo.dayOfMonth}",
                    style = MaterialTheme.typography.labelMedium,
                    color = textColor
                )
                if (hasEntries) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(dotColor)
                    )
                }
            }
        }
    }
}
