package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.JournalEntry
import java.util.*
import javax.inject.Inject

class GetWritingHabitsUseCase @Inject constructor() {

    data class WritingHabitsResult(
        val totalWords: Int,
        val avgWordsPerEntry: Int,
        val entriesPerWeek: Float,
        val mostActiveDay: String
    )

    operator fun invoke(entries: List<JournalEntry>): WritingHabitsResult {
        if (entries.isEmpty()) return WritingHabitsResult(0, 0, 0f, "None")

        val totalWords = entries.sumOf { it.wordCount }
        val avgWords = totalWords / entries.size

        val dayCounts = mutableMapOf<Int, Int>()
        entries.forEach { entry ->
            val cal = Calendar.getInstance(TimeZone.getDefault()).apply { timeInMillis = entry.timestamp }
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            dayCounts[dayOfWeek] = (dayCounts[dayOfWeek] ?: 0) + 1
        }

        val mostActiveDayOfWeek = dayCounts.maxByOrNull { it.value }?.key ?: Calendar.MONDAY
        val mostActiveDayName = when (mostActiveDayOfWeek) {
            Calendar.SUNDAY -> "Sunday"
            Calendar.MONDAY -> "Monday"
            Calendar.TUESDAY -> "Tuesday"
            Calendar.WEDNESDAY -> "Wednesday"
            Calendar.THURSDAY -> "Thursday"
            Calendar.FRIDAY -> "Friday"
            Calendar.SATURDAY -> "Saturday"
            else -> "Monday"
        }

        // Estimate entries per week based on active span or total
        val entriesPerWeek = if (entries.size <= 7) entries.size.toFloat() else (entries.size.toFloat() / 4.2f)

        return WritingHabitsResult(
            totalWords = totalWords,
            avgWordsPerEntry = avgWords,
            entriesPerWeek = entriesPerWeek,
            mostActiveDay = mostActiveDayName
        )
    }
}
