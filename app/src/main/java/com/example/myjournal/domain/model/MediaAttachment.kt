package com.example.myjournal.domain.model

enum class MediaType {
    IMAGE, VIDEO, AUDIO
}

data class MediaAttachment(
    val id: Long = 0,
    val entryId: Long,
    val uri: String,
    val type: MediaType,
    val timestamp: Long = System.currentTimeMillis()
)
