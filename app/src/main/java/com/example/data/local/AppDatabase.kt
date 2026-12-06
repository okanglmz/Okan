package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.EnglishUnitDao
import com.example.data.local.dao.StudentVocabProgressDao
import com.example.data.local.dao.VocabWordDao
import com.example.data.local.entity.EnglishUnitEntity
import com.example.data.local.entity.StudentVocabProgressEntity
import com.example.data.local.entity.VocabWordEntity

@Database(
    entities = [
        VocabWordEntity::class,
        EnglishUnitEntity::class,
        StudentVocabProgressEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun vocabWordDao(): VocabWordDao
    abstract fun englishUnitDao(): EnglishUnitDao
    abstract fun studentVocabProgressDao(): StudentVocabProgressDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "english_quest_curriculum.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
