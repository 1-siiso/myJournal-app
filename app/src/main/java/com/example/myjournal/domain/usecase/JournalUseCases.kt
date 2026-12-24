package com.example.myjournal.domain.usecase

import com.example.myjournal.domain.model.JournalEntry
import com.example.myjournal.domain.repository.JournalRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEntriesUseCase @Inject constructor(
    private val repository: JournalRepository
) {
    operator fun invoke(): Flow<List<JournalEntry>> = repository.getAllEntries()
}

class GetEntryByIdUseCase @Inject constructor(
    private val repository: JournalRepository
) {
    operator fun invoke(id: Long): Flow<JournalEntry?> = repository.getEntryById(id)
}

class SaveJournalEntryUseCase @Inject constructor(
    private val repository: JournalRepository
) {
    suspend operator fun invoke(entry: JournalEntry): Long {
        if (entry.id == 0L) {
            return repository.insertEntry(entry)
        } else {
            repository.updateEntry(entry)
            return entry.id
        }
    }
}

class DeleteJournalEntryUseCase @Inject constructor(
    private val repository: JournalRepository
) {
    suspend operator fun invoke(entry: JournalEntry) = repository.deleteEntry(entry)
}

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: JournalRepository
) {
    suspend operator fun invoke(id: Long, isFavorite: Boolean) = repository.toggleFavorite(id, isFavorite)
}

data class JournalUseCases(
    val getEntries: GetEntriesUseCase,
    val getEntryById: GetEntryByIdUseCase,
    val saveEntry: SaveJournalEntryUseCase,
    val deleteEntry: DeleteJournalEntryUseCase,
    val toggleFavorite: ToggleFavoriteUseCase,
    val getInsights: GetInsightsUseCase,
    val getHomeDashboard: GetHomeDashboardUseCase,
    val getCalendarMonth: GetCalendarMonthUseCase,
    val getHistoryEntries: GetHistoryEntriesUseCase
)
