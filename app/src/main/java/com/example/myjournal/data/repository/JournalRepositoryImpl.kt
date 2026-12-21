package com.example.myjournal.data.repository

import com.example.myjournal.data.local.dao.JournalDao
import com.example.myjournal.data.local.entity.JournalEntryEntity
import com.example.myjournal.data.local.entity.MediaAttachmentEntity
import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.model.MediaAttachment
import com.example.myjournal.domain.model.MediaType
import com.example.myjournal.domain.model.Mood
import com.example.myjournal.domain.repository.JournalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class JournalRepositoryImpl @Inject constructor(
    private val dao: JournalDao
) : JournalRepository {

    override fun getAllEntries(): Flow<List<JournalEntry>> {
        return dao.getAllEntries().map { entities ->
            val allMedia = dao.getAllMediaAttachments()
            entities.map { entity ->
                val mediaForEntry = allMedia.filter { it.entryId == entity.id }.map { m ->
                    MediaAttachment(
                        id = m.id,
                        entryId = m.entryId,
                        uri = m.uri,
                        type = try { MediaType.valueOf(m.type) } catch (e: Exception) { MediaType.IMAGE },
                        timestamp = m.timestamp
                    )
                }
                JournalEntry(
                    id = entity.id,
                    title = entity.title,
                    content = entity.content,
                    mood = Mood.fromTitle(entity.mood),
                    timestamp = entity.timestamp,
                    isFavorite = entity.isFavorite,
                    wordCount = entity.wordCount,
                    mediaAttachments = mediaForEntry
                )
            }
        }
    }

    override fun getEntryById(id: Long): Flow<JournalEntry?> {
        return dao.getEntryById(id).map { entity ->
            if (entity == null) return@map null
            val mediaEntities = dao.getAllMediaAttachments().filter { it.entryId == id }
            val media = mediaEntities.map { m ->
                MediaAttachment(
                    id = m.id,
                    entryId = m.entryId,
                    uri = m.uri,
                    type = try { MediaType.valueOf(m.type) } catch (e: Exception) { MediaType.IMAGE },
                    timestamp = m.timestamp
                )
            }
            JournalEntry(
                id = entity.id,
                title = entity.title,
                content = entity.content,
                mood = Mood.fromTitle(entity.mood),
                timestamp = entity.timestamp,
                isFavorite = entity.isFavorite,
                wordCount = entity.wordCount,
                mediaAttachments = media
            )
        }
    }

    override suspend fun insertEntry(entry: JournalEntry): Long {
        val entity = JournalEntryEntity(
            title = entry.title,
            content = entry.content,
            mood = entry.mood.title,
            timestamp = entry.timestamp,
            isFavorite = entry.isFavorite,
            wordCount = entry.wordCount
        )
        val id = dao.insertEntry(entity)
        entry.mediaAttachments.forEach { media ->
            dao.insertMedia(
                MediaAttachmentEntity(
                    entryId = id,
                    uri = media.uri,
                    type = media.type.name,
                    timestamp = media.timestamp
                )
            )
        }
        return id
    }

    override suspend fun updateEntry(entry: JournalEntry) {
        val entity = JournalEntryEntity(
            id = entry.id,
            title = entry.title,
            content = entry.content,
            mood = entry.mood.title,
            timestamp = entry.timestamp,
            isFavorite = entry.isFavorite,
            wordCount = entry.wordCount
        )
        dao.updateEntry(entity)
        dao.deleteMediaForEntry(entry.id)
        entry.mediaAttachments.forEach { media ->
            dao.insertMedia(
                MediaAttachmentEntity(
                    entryId = entry.id,
                    uri = media.uri,
                    type = media.type.name,
                    timestamp = media.timestamp
                )
            )
        }
    }

    override suspend fun deleteEntry(entry: JournalEntry) {
        dao.deleteMediaForEntry(entry.id)
        dao.deleteEntry(
            JournalEntryEntity(
                id = entry.id,
                title = entry.title,
                content = entry.content,
                mood = entry.mood.title,
                timestamp = entry.timestamp,
                isFavorite = entry.isFavorite,
                wordCount = entry.wordCount
            )
        )
    }

    override suspend fun toggleFavorite(id: Long, isFavorite: Boolean) {
        dao.toggleFavorite(id, isFavorite)
    }
}
