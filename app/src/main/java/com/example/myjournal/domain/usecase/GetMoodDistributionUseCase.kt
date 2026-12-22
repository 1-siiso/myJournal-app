package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.model.MoodDistributionItem
import javax.inject.Inject

class GetMoodDistributionUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>): List<MoodDistributionItem> {
        if (entries.isEmpty()) return emptyList()

        val total = entries.size.toFloat()
        val moodCounts = entries.groupingBy { it.mood }.eachCount()

        return Mood.entries.map { mood ->
            val count = moodCounts[mood] ?: 0
            val percentage = if (total > 0f) (count.toFloat() / total) * 100f else 0f
            MoodDistributionItem(
                mood = mood,
                count = count,
                percentage = percentage
            )
        }.sortedByDescending { it.count }
    }
}
