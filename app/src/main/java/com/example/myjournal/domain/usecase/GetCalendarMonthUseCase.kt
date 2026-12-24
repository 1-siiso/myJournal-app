package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.CalendarDayInfo
import com.example.myjournal.domain.model.JournalEntry
import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject

class GetCalendarMonthUseCase @Inject constructor() {

    operator fun invoke(
        entries: List<JournalEntry>,
        year: Int,
        month: Int, // 0-11
        selectedDay: Int? = null
    ): List<CalendarDayInfo> {
        val todayCal = Calendar.getInstance(TimeZone.getDefault())
        val todayYear = todayCal.get(Calendar.YEAR)
        val todayMonth = todayCal.get(Calendar.MONTH)
        val todayDay = todayCal.get(Calendar.DAY_OF_MONTH)

        val cal = Calendar.getInstance(TimeZone.getDefault()).apply {
            set(year, month, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1 // 0 = Sunday
        val maxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH)

        val daysList = mutableListOf<CalendarDayInfo>()

        // 1. Previous month padding cells
        val prevMonthCal = (cal.clone() as Calendar).apply { add(Calendar.MONTH, -1) }
        val maxDaysPrevMonth = prevMonthCal.getActualMaximum(Calendar.DAY_OF_MONTH)
        val prevMonth = prevMonthCal.get(Calendar.MONTH)
        val prevYear = prevMonthCal.get(Calendar.YEAR)

        for (i in (firstDayOfWeek - 1) downTo 0) {
            val day = maxDaysPrevMonth - i
            daysList.add(
                CalendarDayInfo(
                    dayOfMonth = day,
                    month = prevMonth,
                    year = prevYear,
                    isCurrentMonth = false
                )
            )
        }

        // 2. Current month days
        for (day in 1..maxDays) {
            val dayStart = Calendar.getInstance(TimeZone.getDefault()).apply {
                set(year, month, day, 0, 0, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val dayEnd = Calendar.getInstance(TimeZone.getDefault()).apply {
                set(year, month, day, 23, 59, 59)
                set(Calendar.MILLISECOND, 999)
            }.timeInMillis

            val matchingEntries = entries.filter { it.timestamp in dayStart..dayEnd }

            val isToday = (year == todayYear && month == todayMonth && day == todayDay)
            val isSelected = (selectedDay == day)

            daysList.add(
                CalendarDayInfo(
                    dayOfMonth = day,
                    month = month,
                    year = year,
                    isCurrentMonth = true,
                    isToday = isToday,
                    isSelected = isSelected,
                    entries = matchingEntries
                )
            )
        }

        // 3. Next month padding cells to complete 35 or 42 grid cells
        val nextMonthCal = (cal.clone() as Calendar).apply { add(Calendar.MONTH, 1) }
        val nextMonth = nextMonthCal.get(Calendar.MONTH)
        val nextYear = nextMonthCal.get(Calendar.YEAR)
        val remainingCells = (7 - (daysList.size % 7)) % 7

        for (day in 1..remainingCells) {
            daysList.add(
                CalendarDayInfo(
                    dayOfMonth = day,
                    month = nextMonth,
                    year = nextYear,
                    isCurrentMonth = false
                )
            )
        }

        return daysList
    }
}
