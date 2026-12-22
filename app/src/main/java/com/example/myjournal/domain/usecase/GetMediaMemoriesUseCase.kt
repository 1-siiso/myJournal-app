package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.*
import javax.inject.Inject

class GetMediaMemoriesUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>): MediaMemorySummary {
        val allAttachmentsWithEntry = entries.flatMap { entry ->
            entry.mediaAttachments.map { attachment ->
                MediaAttachmentWithEntry(
                    attachment = attachment,
                    entryId = entry.id,
                    entryTitle = entry.title.ifBlank { "Untitled" },
                    entryDate = entry.timestamp
                )
            }
        }.sortedByDescending { it.attachment.timestamp }

        val photos = allAttachmentsWithEntry.count { it.attachment.type == MediaType.IMAGE }
        val videos = allAttachmentsWithEntry.count { it.attachment.type == MediaType.VIDEO }
        val audio = allAttachmentsWithEntry.count { it.attachment.type == MediaType.AUDIO }

        return MediaMemorySummary(
            totalPhotos = photos,
            totalVideos = videos,
            totalAudio = audio,
            totalAttachments = allAttachmentsWithEntry.size,
            recentAttachments = allAttachmentsWithEntry.take(10)
        )
    }
}
