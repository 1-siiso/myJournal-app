package com.example.myjournal.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.MediaAttachmentWithEntry
import com.example.myjournal.domain.model.MediaType
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun RecentMemoriesGrid(
    attachments: List<MediaAttachmentWithEntry>,
    onEntryClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    if (attachments.isEmpty()) return

    val dateFormat = SimpleDateFormat("MMM d", Locale.getDefault())

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Recent Memories",
            style = MaterialTheme.typography.headlineMedium
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(attachments) { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    modifier = Modifier
                        .width(140.dp)
                        .clickable { onEntryClick(item.entryId) }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(80.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                            contentAlignment = Alignment.Center
                        ) {
                            when (item.attachment.type) {
                                MediaType.VIDEO -> Icon(Icons.Default.Videocam, contentDescription = "Video", tint = MaterialTheme.colorScheme.primary)
                                MediaType.AUDIO -> Icon(Icons.Default.Mic, contentDescription = "Audio", tint = MaterialTheme.colorScheme.tertiary)
                                MediaType.IMAGE -> Text("📷", style = MaterialTheme.typography.titleLarge)
                            }
                        }

                        Text(
                            text = item.entryTitle,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1
                        )
                        Text(
                            text = dateFormat.format(Date(item.entryDate)),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
