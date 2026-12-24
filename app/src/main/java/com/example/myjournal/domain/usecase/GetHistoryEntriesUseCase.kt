package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.Mood
import javax.inject.Inject

enum class SortOrder {
    NEWEST, OLDEST
}

class GetHistoryEntriesUseCase @Inject constructor() {

    operator fun invoke(
        entries: List<JournalEntry>,
        query: String = "",
        sortOrder: SortOrder = SortOrder.NEWEST,
        selectedMood: Mood? = null,
        favoritesOnly: Boolean = false
    ): List<JournalEntry> {
        val filtered = entries.filter { entry ->
            val matchesQuery = query.isBlank() ||
                    entry.title.contains(query, ignoreCase = true) ||
                    entry.content.contains(query, ignoreCase = true)

            val matchesMood = selectedMood == null || entry.mood == selectedMood
            val matchesFavorite = !favoritesOnly || entry.isFavorite

            matchesQuery && matchesMood && matchesFavorite
        }

        return when (sortOrder) {
            SortOrder.NEWEST -> filtered.sortedByDescending { it.timestamp }
            SortOrder.OLDEST -> filtered.sortedBy { it.timestamp }
        }
    }
}
