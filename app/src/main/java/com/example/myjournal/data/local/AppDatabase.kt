package com.example.myjournal.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myjournal.data.local.dao.JournalDao
import com.example.myjournal.data.local.entity.JournalEntryEntity
import com.example.myjournal.data.local.entity.MediaAttachmentEntity

@Database(
    entities = [JournalEntryEntity::class, MediaAttachmentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val journalDao: JournalDao

    companion object {
        const val DATABASE_NAME = "my_journal.db"
    }
}
