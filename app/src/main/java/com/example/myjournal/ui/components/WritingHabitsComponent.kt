package com.example.myjournal.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.InsightsData

@Composable
fun WritingHabitsComponent(
    data: InsightsData,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Writing Habits",
                style = MaterialTheme.typography.headlineMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                HabitMetricItem("Writing Days", "${data.activeWritingDays}", Modifier.weight(1f))
                HabitMetricItem("Best Streak", "${data.longestStreak}d", Modifier.weight(1f))
                HabitMetricItem("Avg / Week", String.format("%.1f", data.entriesPerWeek), Modifier.weight(1f))
            }

            Divider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                HabitMetricItem("Avg Words", "${data.avgWordsPerEntry}", Modifier.weight(1f))
                HabitMetricItem("Active Day", data.mostActiveDay, Modifier.weight(1f))
                HabitMetricItem("Total Words", "${data.totalWords}", Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun HabitMetricItem(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
