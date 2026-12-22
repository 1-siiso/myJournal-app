package com.example.myjournal.data.local.dao

import androidx.room.*
import com.example.myjournal.data.local.entity.JournalEntryEntity
import com.example.myjournal.data.local.entity.MediaAttachmentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {

    @Query("SELECT * FROM journal_entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<JournalEntryEntity>>

    @Query("SELECT * FROM journal_entries WHERE id = :id")
    fun getEntryById(id: Long): Flow<JournalEntryEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: JournalEntryEntity): Long

    @Update
    suspend fun updateEntry(entry: JournalEntryEntity)

    @Delete
    suspend fun deleteEntry(entry: JournalEntryEntity)

    @Query("UPDATE journal_entries SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Long, isFavorite: Boolean)

    @Query("SELECT * FROM media_attachments WHERE entryId = :entryId")
    fun getMediaForEntry(entryId: Long): Flow<List<MediaAttachmentEntity>>

    @Query("SELECT * FROM media_attachments")
    suspend fun getAllMediaAttachments(): List<MediaAttachmentEntity>

    @Query("SELECT COUNT(*) FROM journal_entries WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun getEntryCountInRange(startTime: Long, endTime: Long): Int


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedia(media: MediaAttachmentEntity)

    @Query("DELETE FROM media_attachments WHERE entryId = :entryId")
    suspend fun deleteMediaForEntry(entryId: Long)
}
