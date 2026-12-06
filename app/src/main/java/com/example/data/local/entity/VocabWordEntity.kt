package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vocab_words",
    indices = [
        Index(value = ["grade", "unitNumber", "book"]),
        Index(value = ["english"]),
        Index(value = ["turkish"])
    ]
)
data class VocabWordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val grade: Int,
    val unitNumber: Int,
    val book: Int = 1,
    val english: String,
    val turkish: String,
    val partOfSpeech: String = "",
    val exampleSentence: String = "",
    val emoji: String = "✨",
    val unitTitle: String = ""
)
