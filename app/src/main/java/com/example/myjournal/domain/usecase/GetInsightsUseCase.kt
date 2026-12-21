package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.InsightsData
import com.example.myjournal.domain.model.InsightsPeriod
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.MediaType
import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject
import kotlin.math.max

class GetInsightsUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>, period: InsightsPeriod): InsightsData {
        val now = System.currentTimeMillis()
        val filteredEntries = filterEntriesByPeriod(entries, period, now)

        val totalEntries = filteredEntries.size
        val favoriteCount = filteredEntries.count { it.isFavorite }
        val totalWords = filteredEntries.sumOf { it.wordCount }

        val allMedia = filteredEntries.flatMap { it.mediaAttachments }
        val mediaCount = allMedia.size
        val photoCount = allMedia.count { it.type == MediaType.IMAGE }
        val videoCount = allMedia.count { it.type == MediaType.VIDEO }
        val audioCount = allMedia.count { it.type == MediaType.AUDIO }

        // Active writing days (distinct calendar days)
        val activeDaysSet = filteredEntries.map { entry ->
            val cal = Calendar.getInstance(TimeZone.getDefault()).apply { timeInMillis = entry.timestamp }
            "${cal.get(Calendar.YEAR)}-${cal.get(Calendar.DAY_OF_YEAR)}"
        }.toSet()
        val activeWritingDays = activeDaysSet.size

        val periodDays = getPeriodDaysCount(period, now)
        val avgEntriesPerActiveDay = if (activeWritingDays > 0) totalEntries.toFloat() / activeWritingDays.toFloat() else 0f

        val (currentStreak, longestStreak) = calculateStreaks(entries)

        val moodCounts = filteredEntries.groupingBy { it.mood.title }.eachCount()
        val topMood = moodCounts.maxByOrNull { it.value }?.key ?: "Calm"
        val moodsLoggedCount = moodCounts.size

        return InsightsData(
            period = period,
            totalEntries = totalEntries,
            currentStreak = currentStreak,
            longestStreak = longestStreak,
            favoriteCount = favoriteCount,
            totalWords = totalWords,
            mediaCount = mediaCount,
            photoCount = photoCount,
            videoCount = videoCount,
            audioCount = audioCount,
            activeWritingDays = activeWritingDays,
            avgEntriesPerActiveDay = avgEntriesPerActiveDay,
            topMood = topMood,
            moodsLoggedCount = moodsLoggedCount
        )
    }

    private fun filterEntriesByPeriod(entries: List<JournalEntry>, period: InsightsPeriod, currentTimeMillis: Long): List<JournalEntry> {
        if (period == InsightsPeriod.ALL_TIME) return entries
        val cal = Calendar.getInstance(TimeZone.getDefault()).apply { timeInMillis = currentTimeMillis }
        val cutoffTime = when (period) {
            InsightsPeriod.WEEK -> {
                cal.add(Calendar.DAY_OF_YEAR, -7)
                cal.timeInMillis
            }
            InsightsPeriod.MONTH -> {
                cal.add(Calendar.MONTH, -1)
                cal.timeInMillis
            }
            InsightsPeriod.YEAR -> {
                cal.add(Calendar.YEAR, -1)
                cal.timeInMillis
            }
            InsightsPeriod.ALL_TIME -> 0L
        }
        return entries.filter { it.timestamp >= cutoffTime }
    }

    private fun getPeriodDaysCount(period: InsightsPeriod, currentTimeMillis: Long): Int {
        return when (period) {
            InsightsPeriod.WEEK -> 7
            InsightsPeriod.MONTH -> 30
            InsightsPeriod.YEAR -> 365
            InsightsPeriod.ALL_TIME -> 365
        }
    }

    private fun calculateStreaks(entries: List<JournalEntry>): Pair<Int, Int> {
        if (entries.isEmpty()) return Pair(0, 0)

        val entryDays = entries.map { entry ->
            val cal = Calendar.getInstance(TimeZone.getDefault()).apply { timeInMillis = entry.timestamp }
            // Normalize to start of day in epoch days
            val year = cal.get(Calendar.YEAR)
            val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
            year * 1000 + dayOfYear
        }.distinct().sortedDescending()

        if (entryDays.isEmpty()) return Pair(0, 0)

        val todayCal = Calendar.getInstance(TimeZone.getDefault())
        val todayKey = todayCal.get(Calendar.YEAR) * 1000 + todayCal.get(Calendar.DAY_OF_YEAR)

        val yesterdayCal = Calendar.getInstance(TimeZone.getDefault()).apply { add(Calendar.DAY_OF_YEAR, -1) }
        val yesterdayKey = yesterdayCal.get(Calendar.YEAR) * 1000 + yesterdayCal.get(Calendar.DAY_OF_YEAR)

        var currentStreak = 0
        var expectedDay = if (entryDays.contains(todayKey)) {
            todayKey
        } else if (entryDays.contains(yesterdayKey)) {
            yesterdayKey
        } else {
            -1
        }

        if (expectedDay != -1) {
            for (day in entryDays) {
                if (day == expectedDay) {
                    currentStreak++
                    expectedDay = getPreviousDayKey(expectedDay)
                } else if (day < expectedDay) {
                    break
                }
            }
        }

        // Longest streak calculation
        var longestStreak = 0
        var tempStreak = 0
        var prevDay = -1
        val sortedAsc = entryDays.sorted()
        for (day in sortedAsc) {
            if (prevDay == -1 || day == getNextDayKey(prevDay)) {
                tempStreak++
            } else {
                tempStreak = 1
            }
            longestStreak = max(longestStreak, tempStreak)
            prevDay = day
        }

        return Pair(currentStreak, max(longestStreak, currentStreak))
    }

    private fun getPreviousDayKey(dayKey: Int): Int {
        val year = dayKey / 1000
        val doy = dayKey % 1000
        if (doy > 1) {
            return year * 1000 + (doy - 1)
        } else {
            return (year - 1) * 1000 + 365 // simplified leap year approximation
        }
    }

    private fun getNextDayKey(dayKey: Int): Int {
        val year = dayKey / 1000
        val doy = dayKey % 1000
        if (doy < 365) {
            return year * 1000 + (doy + 1)
        } else {
            return (year + 1) * 1000 + 1
        }
    }
}
