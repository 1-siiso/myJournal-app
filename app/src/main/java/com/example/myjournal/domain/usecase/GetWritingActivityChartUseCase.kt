package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.InsightsPeriod
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.WritingActivityPoint
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

class GetWritingActivityChartUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>, period: InsightsPeriod): List<WritingActivityPoint> {
        val cal = Calendar.getInstance(TimeZone.getDefault())
        val now = System.currentTimeMillis()

        return when (period) {
            InsightsPeriod.WEEK -> {
                // Last 7 days
                cal.timeInMillis = now
                val points = mutableListOf<WritingActivityPoint>()
                val sdfDay = SimpleDateFormat("EEE", Locale.getDefault())
                val sdfDate = SimpleDateFormat("MMM d", Locale.getDefault())

                for (i in 6 downTo 0) {
                    val targetCal = Calendar.getInstance(TimeZone.getDefault()).apply {
                        timeInMillis = now
                        add(Calendar.DAY_OF_YEAR, -i)
                    }
                    val startOfDay = targetCal.clone() as Calendar
                    startOfDay.set(Calendar.HOUR_OF_DAY, 0)
                    startOfDay.set(Calendar.MINUTE, 0)
                    startOfDay.set(Calendar.SECOND, 0)

                    val endOfDay = targetCal.clone() as Calendar
                    endOfDay.set(Calendar.HOUR_OF_DAY, 23)
                    endOfDay.set(Calendar.MINUTE, 59)
                    endOfDay.set(Calendar.SECOND, 59)

                    val count = entries.count { it.timestamp in startOfDay.timeInMillis..endOfDay.timeInMillis }
                    points.add(
                        WritingActivityPoint(
                            label = sdfDay.format(targetCal.time),
                            count = count,
                            dateLabel = sdfDate.format(targetCal.time),
                            timestamp = targetCal.timeInMillis
                        )
                    )
                }
                points
            }
            InsightsPeriod.MONTH -> {
                // Last 7 days with date number only (month shown as header)
                val points = mutableListOf<WritingActivityPoint>()
                val sdfDayNum = SimpleDateFormat("d", Locale.getDefault())
                val sdfFull = SimpleDateFormat("MMMM d", Locale.getDefault())

                for (i in 6 downTo 0) {
                    val targetCal = Calendar.getInstance(TimeZone.getDefault()).apply {
                        timeInMillis = now
                        add(Calendar.DAY_OF_YEAR, -i)
                    }
                    val start = targetCal.clone() as Calendar
                    start.set(Calendar.HOUR_OF_DAY, 0)
                    start.set(Calendar.MINUTE, 0)
                    start.set(Calendar.SECOND, 0)

                    val end = targetCal.clone() as Calendar
                    end.set(Calendar.HOUR_OF_DAY, 23)
                    end.set(Calendar.MINUTE, 59)
                    end.set(Calendar.SECOND, 59)

                    val count = entries.count { it.timestamp in start.timeInMillis..end.timeInMillis }
                    points.add(
                        WritingActivityPoint(
                            label = sdfDayNum.format(targetCal.time),
                            count = count,
                            dateLabel = sdfFull.format(targetCal.time),
                            timestamp = targetCal.timeInMillis
                        )
                    )
                }
                points
            }
            InsightsPeriod.YEAR, InsightsPeriod.ALL_TIME -> {
                // 12 months of the year
                val points = mutableListOf<WritingActivityPoint>()
                val sdfMonth = SimpleDateFormat("MMM", Locale.getDefault())

                for (i in 11 downTo 0) {
                    val targetCal = Calendar.getInstance(TimeZone.getDefault()).apply {
                        timeInMillis = now
                        add(Calendar.MONTH, -i)
                    }
                    val year = targetCal.get(Calendar.YEAR)
                    val month = targetCal.get(Calendar.MONTH)

                    val start = Calendar.getInstance(TimeZone.getDefault()).apply {
                        set(year, month, 1, 0, 0, 0)
                    }
                    val end = Calendar.getInstance(TimeZone.getDefault()).apply {
                        set(year, month, start.getActualMaximum(Calendar.DAY_OF_MONTH), 23, 59, 59)
                    }

                    val count = entries.count { it.timestamp in start.timeInMillis..end.timeInMillis }
                    points.add(
                        WritingActivityPoint(
                            label = sdfMonth.format(targetCal.time),
                            count = count,
                            dateLabel = sdfMonth.format(targetCal.time),
                            timestamp = targetCal.timeInMillis
                        )
                    )
                }
                points
            }
        }
    }
}
