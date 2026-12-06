package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.local.entity.StudentVocabProgressEntity
import com.example.data.local.entity.VocabWordEntity
import com.example.data.local.repository.RoomVocabRepository
import com.example.data.local.repository.StudentVocabProgressRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RoomDatabaseTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: RoomVocabRepository
    private lateinit var progressRepository: StudentVocabProgressRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = RoomVocabRepository(database)
        progressRepository = StudentVocabProgressRepository(database)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun testInsertAndRetrieveWord() = runBlocking {
        val entity = VocabWordEntity(
            grade = 5,
            unitNumber = 1,
            book = 1,
            english = "dictionary",
            turkish = "sözlük",
            partOfSpeech = "n",
            exampleSentence = "I have an English class today.",
            emoji = "📖",
            unitTitle = "Hello!"
        )
        val id = repository.insertWord(entity)
        assertTrue(id > 0)

        val words = repository.getWordsForUnit(grade = 5, unitNumber = 1, book = 1).first()
        assertEquals(1, words.size)
        assertEquals("dictionary", words[0].english)
        assertEquals("sözlük", words[0].turkish)
    }

    @Test
    fun testSearchWords() = runBlocking {
        repository.insertWord(
            VocabWordEntity(
                grade = 6,
                unitNumber = 2,
                english = "pancake",
                turkish = "krep / pankek",
                partOfSpeech = "n"
            )
        )
        repository.insertWord(
            VocabWordEntity(
                grade = 6,
                unitNumber = 2,
                english = "cheese",
                turkish = "peynir",
                partOfSpeech = "n"
            )
        )

        val results = repository.searchWords("panc").first()
        assertEquals(1, results.size)
        assertEquals("pancake", results[0].english)
    }

    @Test
    fun testSeedDatabaseIfEmptyIncludesGrade5And6() = runBlocking {
        repository.seedDatabaseIfEmpty()
        val totalWords = repository.getTotalWordCount()
        assertTrue("Total words should be populated across grades", totalWords > 100)

        // Check Grade 5 Unit 1
        val g5u1Words = repository.getWordsForUnit(grade = 5, unitNumber = 1).first()
        assertTrue("Grade 5 Unit 1 should have vocabulary words", g5u1Words.isNotEmpty())
        val mathWord = g5u1Words.find { it.english == "maths" }
        assertNotNull("Should contain 'maths' in Grade 5 Unit 1", mathWord)

        // Check Grade 6 Unit 2
        val g6u2Words = repository.getWordsForUnit(grade = 6, unitNumber = 2).first()
        assertTrue("Grade 6 Unit 2 should have vocabulary words", g6u2Words.isNotEmpty())
        val breadWord = g6u2Words.find { it.english == "bread" }
        assertNotNull("Should contain 'bread' in Grade 6 Unit 2", breadWord)
    }

    @Test
    fun testStudentVocabProgressInsertAndRetrieve() = runBlocking {
        val progress = StudentVocabProgressEntity(
            word = "drawback",
            translation = "sakınca / dezavantaj",
            quizMasteryLevel = 3,
            unitId = "cefr_c1_t11"
        )
        val id = progressRepository.upsertProgress(progress)
        assertTrue(id > 0)

        val retrieved = progressRepository.getProgressForWord("drawback").first()
        assertNotNull(retrieved)
        assertEquals("drawback", retrieved?.word)
        assertEquals("sakınca / dezavantaj", retrieved?.translation)
        assertEquals(3, retrieved?.quizMasteryLevel)
        assertEquals("cefr_c1_t11", retrieved?.unitId)
    }

    @Test
    fun testStudentVocabProgressMasteryFiltering() = runBlocking {
        progressRepository.upsertProgressList(
            listOf(
                StudentVocabProgressEntity(word = "trade-off", translation = "ödünleşim", quizMasteryLevel = 4),
                StudentVocabProgressEntity(word = "outweigh", translation = "ağır basmak", quizMasteryLevel = 3),
                StudentVocabProgressEntity(word = "offset", translation = "dengelemek", quizMasteryLevel = 1),
                StudentVocabProgressEntity(word = "shortcoming", translation = "eksiklik", quizMasteryLevel = 0)
            )
        )

        val mastered = progressRepository.getMasteredWords(minMastery = 3).first()
        assertEquals(2, mastered.size)
        assertTrue(mastered.any { it.word == "trade-off" })
        assertTrue(mastered.any { it.word == "outweigh" })

        val needingReview = progressRepository.getWordsNeedingReview(maxMastery = 2).first()
        assertEquals(2, needingReview.size)
        assertTrue(needingReview.any { it.word == "offset" })
        assertTrue(needingReview.any { it.word == "shortcoming" })
    }

    @Test
    fun testStudentVocabProgressQuizResultProgression() = runBlocking {
        // First correct attempt creates entry at mastery level 1
        progressRepository.recordQuizResult("merit", "değer / erdem", "cefr_c1_t11", isCorrect = true)
        var item = progressRepository.getProgressForWordDirect("merit")
        assertNotNull(item)
        assertEquals(1, item?.quizMasteryLevel)
        assertEquals(1, item?.correctCount)
        assertEquals(0, item?.incorrectCount)

        // Second correct attempt increases mastery to 2
        progressRepository.recordQuizResult("merit", "değer / erdem", "cefr_c1_t11", isCorrect = true)
        item = progressRepository.getProgressForWordDirect("merit")
        assertEquals(2, item?.quizMasteryLevel)
        assertEquals(2, item?.correctCount)

        // Incorrect attempt drops mastery level by 1
        progressRepository.recordQuizResult("merit", "değer / erdem", "cefr_c1_t11", isCorrect = false)
        item = progressRepository.getProgressForWordDirect("merit")
        assertEquals(1, item?.quizMasteryLevel)
        assertEquals(2, item?.correctCount)
        assertEquals(1, item?.incorrectCount)
    }
}
