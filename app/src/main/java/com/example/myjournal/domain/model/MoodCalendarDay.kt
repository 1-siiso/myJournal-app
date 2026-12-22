package com.example.myjournal.domain.model

data class MoodCalendarDay(
    val dayOfMonth: Int,
    val year: Int,
    val month: Int, // 0-11
    val isCurrentMonth: Boolean,
    val entries: List<JournalEntry> = emptyList()
) {
    val primaryMood: Mood? get() = entries.firstOrNull()?.mood
    val entriesCount: Int get() = entries.size
    val hasMultipleEntries: Boolean get() = entries.size > 1
    val hasEntries: Boolean get() = entries.isNotEmpty()
}
