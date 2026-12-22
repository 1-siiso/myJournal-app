package com.example.myjournal.domain.model

data class MediaMemorySummary(
    val totalPhotos: Int = 0,
    val totalVideos: Int = 0,
    val totalAudio: Int = 0,
    val totalAttachments: Int = 0,
    val recentAttachments: List<MediaAttachmentWithEntry> = emptyList()
)

data class MediaAttachmentWithEntry(
    val attachment: MediaAttachment,
    val entryId: Long,
    val entryTitle: String,
    val entryDate: Long
)
