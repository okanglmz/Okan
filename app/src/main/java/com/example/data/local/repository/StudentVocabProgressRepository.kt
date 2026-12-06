package com.example.data.local.repository

import com.example.data.local.AppDatabase
import com.example.data.local.dao.StudentVocabProgressDao
import com.example.data.local.entity.StudentVocabProgressEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Repository for managing student vocabulary learning and quiz progress.
 * Abstracts DAO interactions and encapsulates progressive mastery tracking logic.
 */
class StudentVocabProgressRepository(
    private val dao: StudentVocabProgressDao
) {
    constructor(database: AppDatabase) : this(database.studentVocabProgressDao())

    val allProgress: Flow<List<StudentVocabProgressEntity>> = dao.getAllProgress()
    val bookmarkedWords: Flow<List<StudentVocabProgressEntity>> = dao.getBookmarkedWords()
    val totalTrackedCount: Flow<Int> = dao.getTotalTrackedCount()
    val averageMasteryLevel: Flow<Double?> = dao.getAverageMasteryLevel()

    fun getProgressByUnit(unitId: String): Flow<List<StudentVocabProgressEntity>> =
        dao.getProgressByUnit(unitId)

    fun getProgressForWord(word: String): Flow<StudentVocabProgressEntity?> =
        dao.getProgressForWord(word)

    fun getMasteredWords(minMastery: Int = 3): Flow<List<StudentVocabProgressEntity>> =
        dao.getMasteredWords(minMastery)

    fun getWordsNeedingReview(maxMastery: Int = 2): Flow<List<StudentVocabProgressEntity>> =
        dao.getWordsNeedingReview(maxMastery)

    fun searchProgress(query: String): Flow<List<StudentVocabProgressEntity>> =
        dao.searchProgress(query.trim())

    fun getMasteredCount(minMastery: Int = 3): Flow<Int> =
        dao.getMasteredCount(minMastery)

    suspend fun getProgressForWordDirect(word: String): StudentVocabProgressEntity? =
        withContext(Dispatchers.IO) {
            dao.getProgressForWordDirect(word)
        }

    suspend fun upsertProgress(progress: StudentVocabProgressEntity): Long =
        withContext(Dispatchers.IO) {
            dao.upsertProgress(progress)
        }

    suspend fun upsertProgressList(items: List<StudentVocabProgressEntity>) =
        withContext(Dispatchers.IO) {
            dao.upsertProgressList(items)
        }

    suspend fun updateMasteryLevel(
        word: String,
        newLevel: Int,
        timestamp: Long = System.currentTimeMillis()
    ) = withContext(Dispatchers.IO) {
        dao.updateMasteryLevel(word, newLevel.coerceIn(0, 5), timestamp)
    }

    suspend fun recordQuizResult(
        word: String,
        translation: String,
        unitId: String = "",
        isCorrect: Boolean
    ): StudentVocabProgressEntity = withContext(Dispatchers.IO) {
        val existing = dao.getProgressForWordDirect(word)
        val now = System.currentTimeMillis()
        val updated = if (existing != null) {
            val newCorrect = if (isCorrect) existing.correctCount + 1 else existing.correctCount
            val newIncorrect = if (!isCorrect) existing.incorrectCount + 1 else existing.incorrectCount
            val newMastery = if (isCorrect) {
                (existing.quizMasteryLevel + 1).coerceAtMost(5)
            } else {
                (existing.quizMasteryLevel - 1).coerceAtLeast(0)
            }
            existing.copy(
                translation = if (translation.isNotBlank()) translation else existing.translation,
                unitId = if (unitId.isNotBlank()) unitId else existing.unitId,
                quizMasteryLevel = newMastery,
                correctCount = newCorrect,
                incorrectCount = newIncorrect,
                lastPracticedTimestamp = now
            )
        } else {
            StudentVocabProgressEntity(
                word = word,
                translation = translation,
                unitId = unitId,
                quizMasteryLevel = if (isCorrect) 1 else 0,
                correctCount = if (isCorrect) 1 else 0,
                incorrectCount = if (!isCorrect) 1 else 0,
                lastPracticedTimestamp = now
            )
        }
        dao.upsertProgress(updated)
        updated
    }

    suspend fun toggleBookmark(word: String, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.setBookmarked(word, isBookmarked)
    }

    suspend fun deleteProgress(progress: StudentVocabProgressEntity) = withContext(Dispatchers.IO) {
        dao.deleteProgress(progress)
    }

    suspend fun deleteProgressForWord(word: String) = withContext(Dispatchers.IO) {
        dao.deleteProgressForWord(word)
    }

    suspend fun clearAll() = withContext(Dispatchers.IO) {
        dao.clearAllProgress()
    }
}
