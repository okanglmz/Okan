package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entity representing a student's learning and quiz progress for a specific vocabulary item.
 *
 * @param id Unique auto-generated identifier.
 * @param word Target vocabulary word or phrase in English (e.g., "drawback", "trade-off").
 * @param translation Turkish translation or definition (e.g., "sakınca / dezavantaj").
 * @param quizMasteryLevel Mastery level achieved in quizzes (e.g., 0 = Unstarted, 1 = Familiar, 2 = Practicing, 3 = Proficient, 4+ = Mastered).
 * @param unitId Optional identifier for the unit/topic (e.g., "cefr_c1_t11", "grade_8_unit_1").
 * @param correctCount Number of times this word was answered correctly in quizzes or activities.
 * @param incorrectCount Number of times this word was answered incorrectly.
 * @param lastPracticedTimestamp Epoch timestamp (ms) of the last study or quiz attempt.
 * @param isBookmarked Flag indicating if student starred this word for focused revision.
 * @param notes Optional personal student notes or mnemonic cues.
 */
@Entity(
    tableName = "student_vocab_progress",
    indices = [
        Index(value = ["word"], unique = true),
        Index(value = ["quizMasteryLevel"]),
        Index(value = ["unitId"]),
        Index(value = ["lastPracticedTimestamp"])
    ]
)
data class StudentVocabProgressEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val word: String,
    val translation: String,
    val quizMasteryLevel: Int = 0,
    val unitId: String = "",
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val lastPracticedTimestamp: Long = System.currentTimeMillis(),
    val isBookmarked: Boolean = false,
    val notes: String = ""
)
