package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.*
import javax.inject.Inject

class GetPersonalMilestonesUseCase @Inject constructor() {

    operator fun invoke(entries: List<JournalEntry>, currentStreak: Int): List<Milestone> {
        val totalEntries = entries.size
        val hasFavorite = entries.any { it.isFavorite }
        val hasPhoto = entries.any { entry -> entry.mediaAttachments.any { it.type == MediaType.IMAGE } }
        val hasVideo = entries.any { entry -> entry.mediaAttachments.any { it.type == MediaType.VIDEO } }
        val hasAudio = entries.any { entry -> entry.mediaAttachments.any { it.type == MediaType.AUDIO } }

        return listOf(
            Milestone(
                id = "first_entry",
                title = "First Entry",
                description = "Write your very first journal entry",
                category = MilestoneCategory.WRITING,
                iconName = "auto_stories",
                isUnlocked = totalEntries >= 1,
                progressCurrent = totalEntries.coerceAtMost(1),
                progressTarget = 1
            ),
            Milestone(
                id = "entries_10",
                title = "10 Entries",
                description = "Write 10 journal entries",
                category = MilestoneCategory.WRITING,
                iconName = "book",
                isUnlocked = totalEntries >= 10,
                progressCurrent = totalEntries.coerceAtMost(10),
                progressTarget = 10
            ),
            Milestone(
                id = "entries_30",
                title = "30 Entries",
                description = "Write 30 journal entries",
                category = MilestoneCategory.WRITING,
                iconName = "menu_book",
                isUnlocked = totalEntries >= 30,
                progressCurrent = totalEntries.coerceAtMost(30),
                progressTarget = 30
            ),
            Milestone(
                id = "streak_3",
                title = "3-Day Streak",
                description = "Maintain a 3-day writing streak",
                category = MilestoneCategory.CONSISTENCY,
                iconName = "local_fire_department",
                isUnlocked = currentStreak >= 3,
                progressCurrent = currentStreak.coerceAtMost(3),
                progressTarget = 3
            ),
            Milestone(
                id = "streak_7",
                title = "7-Day Streak",
                description = "Maintain a 7-day writing streak",
                category = MilestoneCategory.CONSISTENCY,
                iconName = "local_fire_department",
                isUnlocked = currentStreak >= 7,
                progressCurrent = currentStreak.coerceAtMost(7),
                progressTarget = 7
            ),
            Milestone(
                id = "first_favorite",
                title = "First Favorite",
                description = "Mark an entry as your favorite",
                category = MilestoneCategory.PERSONAL,
                iconName = "favorite",
                isUnlocked = hasFavorite,
                progressCurrent = if (hasFavorite) 1 else 0,
                progressTarget = 1
            ),
            Milestone(
                id = "first_photo",
                title = "Photo Memory",
                description = "Attach a photo to any journal entry",
                category = MilestoneCategory.PERSONAL,
                iconName = "perm_media",
                isUnlocked = hasPhoto,
                progressCurrent = if (hasPhoto) 1 else 0,
                progressTarget = 1
            ),
            Milestone(
                id = "first_video",
                title = "Video Memory",
                description = "Attach a video to any journal entry",
                category = MilestoneCategory.PERSONAL,
                iconName = "videocam",
                isUnlocked = hasVideo,
                progressCurrent = if (hasVideo) 1 else 0,
                progressTarget = 1
            )
        )
    }
}
