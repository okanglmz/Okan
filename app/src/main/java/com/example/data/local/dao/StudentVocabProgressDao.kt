package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.StudentVocabProgressEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for managing student vocabulary progress and quiz mastery levels.
 */
@Dao
interface StudentVocabProgressDao {

    @Query("SELECT * FROM student_vocab_progress ORDER BY lastPracticedTimestamp DESC")
    fun getAllProgress(): Flow<List<StudentVocabProgressEntity>>

    @Query("SELECT * FROM student_vocab_progress WHERE unitId = :unitId ORDER BY word ASC")
    fun getProgressByUnit(unitId: String): Flow<List<StudentVocabProgressEntity>>

    @Query("SELECT * FROM student_vocab_progress WHERE word = :word LIMIT 1")
    fun getProgressForWord(word: String): Flow<StudentVocabProgressEntity?>

    @Query("SELECT * FROM student_vocab_progress WHERE word = :word LIMIT 1")
    suspend fun getProgressForWordDirect(word: String): StudentVocabProgressEntity?

    @Query("SELECT * FROM student_vocab_progress WHERE quizMasteryLevel >= :minMastery ORDER BY quizMasteryLevel DESC, word ASC")
    fun getMasteredWords(minMastery: Int = 3): Flow<List<StudentVocabProgressEntity>>

    @Query("SELECT * FROM student_vocab_progress WHERE quizMasteryLevel < :maxMastery ORDER BY quizMasteryLevel ASC, lastPracticedTimestamp ASC")
    fun getWordsNeedingReview(maxMastery: Int = 2): Flow<List<StudentVocabProgressEntity>>

    @Query("SELECT * FROM student_vocab_progress WHERE isBookmarked = 1 ORDER BY lastPracticedTimestamp DESC")
    fun getBookmarkedWords(): Flow<List<StudentVocabProgressEntity>>

    @Query("""
        SELECT * FROM student_vocab_progress 
        WHERE word LIKE '%' || :query || '%' 
           OR translation LIKE '%' || :query || '%'
        ORDER BY word ASC
    """)
    fun searchProgress(query: String): Flow<List<StudentVocabProgressEntity>>

    @Query("SELECT COUNT(*) FROM student_vocab_progress")
    fun getTotalTrackedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM student_vocab_progress WHERE quizMasteryLevel >= :minMastery")
    fun getMasteredCount(minMastery: Int = 3): Flow<Int>

    @Query("SELECT AVG(quizMasteryLevel) FROM student_vocab_progress")
    fun getAverageMasteryLevel(): Flow<Double?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: StudentVocabProgressEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgressList(progressList: List<StudentVocabProgressEntity>)

    @Update
    suspend fun updateProgress(progress: StudentVocabProgressEntity)

    @Query("""
        UPDATE student_vocab_progress 
        SET quizMasteryLevel = :masteryLevel, 
            lastPracticedTimestamp = :timestamp 
        WHERE word = :word
    """)
    suspend fun updateMasteryLevel(
        word: String,
        masteryLevel: Int,
        timestamp: Long = System.currentTimeMillis()
    )

    @Query("""
        UPDATE student_vocab_progress 
        SET isBookmarked = :isBookmarked 
        WHERE word = :word
    """)
    suspend fun setBookmarked(word: String, isBookmarked: Boolean)

    @Delete
    suspend fun deleteProgress(progress: StudentVocabProgressEntity)

    @Query("DELETE FROM student_vocab_progress WHERE word = :word")
    suspend fun deleteProgressForWord(word: String)

    @Query("DELETE FROM student_vocab_progress WHERE unitId = :unitId")
    suspend fun deleteProgressForUnit(unitId: String)

    @Query("DELETE FROM student_vocab_progress")
    suspend fun clearAllProgress()
}
