package com.example.myjournal.domain.model

enum class MilestoneCategory {
    WRITING, CONSISTENCY, PERSONAL
}

data class Milestone(
    val id: String,
    val title: String,
    val description: String,
    val category: MilestoneCategory,
    val iconName: String,
    val isUnlocked: Boolean,
    val progressCurrent: Int,
    val progressTarget: Int,
    val unlockedDate: Long? = null
)
