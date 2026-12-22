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
                // Last 4 weeks or daily of current month (e.g. 30 days grouped in 5 blocks or last 30 days)
                val points = mutableListOf<WritingActivityPoint>()
                val sdf = SimpleDateFormat("MMM d", Locale.getDefault())

                for (i in 29 downTo 0 step 3) {
                    val targetCal = Calendar.getInstance(TimeZone.getDefault()).apply {
                        timeInMillis = now
                        add(Calendar.DAY_OF_YEAR, -i)
                    }
                    val start = targetCal.clone() as Calendar
                    start.set(Calendar.HOUR_OF_DAY, 0)

                    val end = targetCal.clone() as Calendar
                    end.add(Calendar.DAY_OF_YEAR, 2)
                    end.set(Calendar.HOUR_OF_DAY, 23)

                    val count = entries.count { it.timestamp in start.timeInMillis..end.timeInMillis }
                    points.add(
                        WritingActivityPoint(
                            label = sdf.format(targetCal.time),
                            count = count,
                            dateLabel = sdf.format(targetCal.time),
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
