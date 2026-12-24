package com.example.myjournal.domain.model

data class UserProfile(
    val username: String = "Elena",
    val profilePictureUri: String? = null,
    val isJournalLocked: Boolean = false
)
