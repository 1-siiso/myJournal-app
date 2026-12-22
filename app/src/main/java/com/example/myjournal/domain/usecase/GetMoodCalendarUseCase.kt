package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.MoodCalendarDay
import java.util.*
import javax.inject.Inject

class GetMoodCalendarUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>, year: Int, month: Int): List<MoodCalendarDay> {
        val cal = Calendar.getInstance(TimeZone.getDefault()).apply {
            set(year, month, 1, 0, 0, 0)
        }
        val maxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        val firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1 // 0-indexed offset

        val days = mutableListOf<MoodCalendarDay>()

        // Padding for previous month trailing days
        for (i in 0 until firstDayOfWeek) {
            days.add(MoodCalendarDay(dayOfMonth = 0, year = year, month = month, isCurrentMonth = false))
        }

        // Days of current month
        for (day in 1..maxDays) {
            val dayCal = Calendar.getInstance(TimeZone.getDefault()).apply {
                set(year, month, day, 0, 0, 0)
            }
            val startOfDay = dayCal.timeInMillis
            val endOfDay = dayCal.clone() as Calendar
            endOfDay.set(Calendar.HOUR_OF_DAY, 23)
            endOfDay.set(Calendar.MINUTE, 59)
            endOfDay.set(Calendar.SECOND, 59)

            val matchingEntries = entries.filter { it.timestamp in startOfDay..endOfDay.timeInMillis }

            days.add(
                MoodCalendarDay(
                    dayOfMonth = day,
                    year = year,
                    month = month,
                    isCurrentMonth = true,
                    entries = matchingEntries
                )
            )
        }

        return days
    }
}
