package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.VocabWordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabWordDao {

    @Query("SELECT * FROM vocab_words WHERE grade = :grade AND unitNumber = :unitNumber AND book = :book ORDER BY id ASC")
    fun getWordsForUnit(grade: Int, unitNumber: Int, book: Int = 1): Flow<List<VocabWordEntity>>

    @Query("SELECT * FROM vocab_words WHERE grade = :grade AND book = :book ORDER BY unitNumber ASC, id ASC")
    fun getWordsForGrade(grade: Int, book: Int = 1): Flow<List<VocabWordEntity>>

    @Query("SELECT * FROM vocab_words WHERE grade = :grade ORDER BY book ASC, unitNumber ASC, id ASC")
    fun getAllWordsForGrade(grade: Int): Flow<List<VocabWordEntity>>

    @Query("SELECT * FROM vocab_words ORDER BY grade ASC, unitNumber ASC, id ASC")
    fun getAllWords(): Flow<List<VocabWordEntity>>

    @Query("""
        SELECT * FROM vocab_words 
        WHERE english LIKE '%' || :query || '%' 
           OR turkish LIKE '%' || :query || '%'
        ORDER BY grade ASC, unitNumber ASC
    """)
    fun searchWords(query: String): Flow<List<VocabWordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: VocabWordEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWords(words: List<VocabWordEntity>)

    @Update
    suspend fun updateWord(word: VocabWordEntity)

    @Delete
    suspend fun deleteWord(word: VocabWordEntity)

    @Query("DELETE FROM vocab_words WHERE grade = :grade AND unitNumber = :unitNumber AND book = :book")
    suspend fun deleteWordsByUnit(grade: Int, unitNumber: Int, book: Int = 1)

    @Query("DELETE FROM vocab_words WHERE grade = :grade")
    suspend fun deleteWordsByGrade(grade: Int)

    @Query("SELECT COUNT(*) FROM vocab_words")
    suspend fun getTotalWordCount(): Int

    @Query("SELECT COUNT(*) FROM vocab_words WHERE grade = :grade")
    suspend fun getWordCountForGrade(grade: Int): Int

    @Query("SELECT COUNT(*) FROM vocab_words WHERE grade = :grade AND unitNumber = :unitNumber AND book = :book")
    suspend fun getWordCountForUnit(grade: Int, unitNumber: Int, book: Int = 1): Int
}
