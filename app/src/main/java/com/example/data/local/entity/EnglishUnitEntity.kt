package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "english_units",
    indices = [
        Index(value = ["grade", "unitNumber", "book"], unique = true)
    ]
)
data class EnglishUnitEntity(
    @PrimaryKey
    val id: String, // e.g. "g5_u1", "g2_b1_u1"
    val grade: Int,
    val unitNumber: Int,
    val book: Int = 1,
    val title: String,
    val turkishTitle: String,
    val emoji: String,
    val description: String,
    val totalWords: Int = 0
)
