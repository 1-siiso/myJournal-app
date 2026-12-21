package com.example.myjournal.domain.model

data class InsightsData(
    val period: InsightsPeriod,
    val totalEntries: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val favoriteCount: Int = 0,
    val totalWords: Int = 0,
    val mediaCount: Int = 0,
    val photoCount: Int = 0,
    val videoCount: Int = 0,
    val audioCount: Int = 0,
    val activeWritingDays: Int = 0,
    val avgEntriesPerActiveDay: Float = 0f,
    val topMood: String = "Calm",
    val moodsLoggedCount: Int = 0,
    val totalMoodsAvailable: Int = 8
)
