package com.example.myjournal.domain.model

data class CalendarDayInfo(
    val dayOfMonth: Int,
    val month: Int, // 0-11
    val year: Int,
    val isCurrentMonth: Boolean,
    val isToday: Boolean = false,
    val isSelected: Boolean = false,
    val entries: List<JournalEntry> = emptyList()
) {
    val hasEntries: Boolean get() = entries.isNotEmpty()
    val entriesCount: Int get() = entries.size
    val primaryMood: Mood? get() = entries.firstOrNull()?.mood
    val hasMultipleEntries: Boolean get() = entries.size > 1
}
