package com.example.myjournal.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.usecase.SortOrder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorySearchAndFilterBar(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    sortOrder: SortOrder,
    onSortOrderChange: (SortOrder) -> Unit,
    selectedMood: Mood?,
    onMoodSelected: (Mood?) -> Unit,
    favoritesOnly: Boolean,
    onFavoritesToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text("Search memories...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Sort Filter Chip
            FilterChip(
                selected = sortOrder == SortOrder.OLDEST,
                onClick = {
                    onSortOrderChange(if (sortOrder == SortOrder.NEWEST) SortOrder.OLDEST else SortOrder.NEWEST)
                },
                label = { Text(if (sortOrder == SortOrder.NEWEST) "Newest first" else "Oldest first") }
            )

            // Favorites Filter Chip
            FilterChip(
                selected = favoritesOnly,
                onClick = onFavoritesToggle,
                label = { Text("Favorites") },
                leadingIcon = {
                    if (favoritesOnly) {
                        Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            )

            // Mood Filter Chips
            Mood.entries.forEach { mood ->
                FilterChip(
                    selected = selectedMood == mood,
                    onClick = { onMoodSelected(mood) },
                    label = { Text(mood.title) }
                )
            }
        }
    }
}
