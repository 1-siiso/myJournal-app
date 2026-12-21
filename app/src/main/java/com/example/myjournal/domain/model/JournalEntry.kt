package com.example.myjournal.domain.model

data class JournalEntry(
    val id: Long = 0,
    val title: String,
    val content: String,
    val mood: Mood,
    val timestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val wordCount: Int = content.split("\\s+".toRegex()).filter { it.isNotBlank() }.size,
    val mediaAttachments: List<MediaAttachment> = emptyList()
)
