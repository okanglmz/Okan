package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.EnglishUnitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EnglishUnitDao {

    @Query("SELECT * FROM english_units WHERE grade = :grade AND book = :book ORDER BY unitNumber ASC")
    fun getUnitsForGrade(grade: Int, book: Int = 1): Flow<List<EnglishUnitEntity>>

    @Query("SELECT * FROM english_units WHERE grade = :grade ORDER BY book ASC, unitNumber ASC")
    fun getAllUnitsForGrade(grade: Int): Flow<List<EnglishUnitEntity>>

    @Query("SELECT * FROM english_units WHERE grade = :grade AND unitNumber = :unitNumber AND book = :book LIMIT 1")
    fun getUnit(grade: Int, unitNumber: Int, book: Int = 1): Flow<EnglishUnitEntity?>

    @Query("SELECT * FROM english_units ORDER BY grade ASC, book ASC, unitNumber ASC")
    fun getAllUnits(): Flow<List<EnglishUnitEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnit(unit: EnglishUnitEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnits(units: List<EnglishUnitEntity>)

    @Update
    suspend fun updateUnit(unit: EnglishUnitEntity)

    @Delete
    suspend fun deleteUnit(unit: EnglishUnitEntity)

    @Query("SELECT COUNT(*) FROM english_units")
    suspend fun getTotalUnitCount(): Int

    @Query("SELECT COUNT(*) FROM english_units WHERE grade = :grade")
    suspend fun getUnitCountForGrade(grade: Int): Int
}
