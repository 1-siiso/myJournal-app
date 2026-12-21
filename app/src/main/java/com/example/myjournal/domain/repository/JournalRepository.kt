package com.example.myjournal.domain.repository

import com.example.myjournal.domain.model.JournalEntry
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun getAllEntries(): Flow<List<JournalEntry>>
    fun getEntryById(id: Long): Flow<JournalEntry?>
    suspend fun insertEntry(entry: JournalEntry): Long
    suspend fun updateEntry(entry: JournalEntry)
    suspend fun deleteEntry(entry: JournalEntry)
    suspend fun toggleFavorite(id: Long, isFavorite: Boolean)
}
