package com.example.myjournal.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.Milestone

@Composable
fun PersonalMilestonesGrid(
    milestones: List<Milestone>,
    onMilestoneClick: (Milestone) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Personal Milestones",
            style = MaterialTheme.typography.headlineMedium
        )

        // Render as vertical grid or columns
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            milestones.chunked(2).forEach { rowMilestones ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowMilestones.forEach { milestone ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (milestone.isUnlocked) MaterialTheme.colorScheme.tertiaryContainer
                                else MaterialTheme.colorScheme.surfaceContainerLow
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onMilestoneClick(milestone) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = when (milestone.iconName) {
                                        "favorite" -> Icons.Default.Favorite
                                        "local_fire_department" -> Icons.Default.LocalFireDepartment
                                        "perm_media" -> Icons.Default.PermMedia
                                        "videocam" -> Icons.Default.Videocam
                                        else -> Icons.Default.WorkspacePremium
                                    },
                                    contentDescription = null,
                                    tint = if (milestone.isUnlocked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Column {
                                    Text(
                                        text = milestone.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (milestone.isUnlocked) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (milestone.isUnlocked) "Unlocked" else "${milestone.progressCurrent}/${milestone.progressTarget}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                    if (rowMilestones.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
