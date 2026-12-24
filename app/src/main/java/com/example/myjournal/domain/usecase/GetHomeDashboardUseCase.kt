package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.InsightsPeriod
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.Mood
import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject

data class HomeDashboardData(
    val totalEntries: Int = 0,
    val currentStreak: Int = 0,
    val todayEntry: JournalEntry? = null,
    val todayMood: Mood? = todayEntry?.mood,
    val topFavoriteEntry: JournalEntry? = null,
    val recentEntries: List<JournalEntry> = emptyList()
)

class GetHomeDashboardUseCase @Inject constructor(
    private val getInsightsUseCase: GetInsightsUseCase
) {
    operator fun invoke(entries: List<JournalEntry>): HomeDashboardData {
        if (entries.isEmpty()) return HomeDashboardData()

        val todayCal = Calendar.getInstance(TimeZone.getDefault())
        val todayYear = todayCal.get(Calendar.YEAR)
        val todayDOY = todayCal.get(Calendar.DAY_OF_YEAR)

        val todayEntry = entries.firstOrNull { entry ->
            val cal = Calendar.getInstance(TimeZone.getDefault()).apply { timeInMillis = entry.timestamp }
            cal.get(Calendar.YEAR) == todayYear && cal.get(Calendar.DAY_OF_YEAR) == todayDOY
        }

        val insights = getInsightsUseCase(entries, InsightsPeriod.ALL_TIME)
        val topFavorite = entries.firstOrNull { it.isFavorite }

        return HomeDashboardData(
            totalEntries = entries.size,
            currentStreak = insights.currentStreak,
            todayEntry = todayEntry,
            todayMood = todayEntry?.mood,
            topFavoriteEntry = topFavorite,
            recentEntries = entries.take(10)
        )
    }
}
