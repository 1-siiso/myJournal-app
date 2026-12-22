package com.example.myjournal.domain.model

data class MoodDistributionItem(
    val mood: Mood,
    val count: Int,
    val percentage: Float
)
