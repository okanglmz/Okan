package com.example.data.local.repository

import com.example.data.local.AppDatabase
import com.example.data.local.dao.EnglishUnitDao
import com.example.data.local.dao.VocabWordDao
import com.example.data.local.entity.EnglishUnitEntity
import com.example.data.local.entity.VocabWordEntity
import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord
import com.example.data.repository.CurriculumRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

/**
 * Repository providing access to the local Room database for English vocabulary and curriculum units (Grades 2-8).
 */
class RoomVocabRepository(
    private val vocabWordDao: VocabWordDao,
    private val englishUnitDao: EnglishUnitDao
) {

    constructor(database: AppDatabase) : this(
        vocabWordDao = database.vocabWordDao(),
        englishUnitDao = database.englishUnitDao()
    )

    /**
     * Flow of words for a specific grade, unit number and book.
     */
    fun getWordsForUnit(grade: Int, unitNumber: Int, book: Int = 1): Flow<List<VocabWordEntity>> {
        return vocabWordDao.getWordsForUnit(grade, unitNumber, book)
    }

    /**
     * Flow of words mapped to Domain model [VocabWord] for the activity screens.
     */
    fun getDomainWordsForUnit(grade: Int, unitNumber: Int, book: Int = 1): Flow<List<VocabWord>> {
        return vocabWordDao.getWordsForUnit(grade, unitNumber, book).map { entities ->
            entities.map { it.toVocabWord() }
        }
    }

    /**
     * Flow of words for an entire grade and book.
     */
    fun getWordsForGrade(grade: Int, book: Int = 1): Flow<List<VocabWordEntity>> {
        return vocabWordDao.getWordsForGrade(grade, book)
    }

    /**
     * Flow of units for a given grade and book.
     */
    fun getUnitsForGrade(grade: Int, book: Int = 1): Flow<List<EnglishUnitEntity>> {
        return englishUnitDao.getUnitsForGrade(grade, book)
    }

    /**
     * Flow of all vocabulary words in the system.
     */
    fun getAllWords(): Flow<List<VocabWordEntity>> {
        return vocabWordDao.getAllWords()
    }

    /**
     * Search words by English or Turkish term.
     */
    fun searchWords(query: String): Flow<List<VocabWordEntity>> {
        return vocabWordDao.searchWords(query.trim())
    }

    /**
     * Insert a single custom or revised word.
     */
    suspend fun insertWord(word: VocabWordEntity): Long = withContext(Dispatchers.IO) {
        vocabWordDao.insertWord(word)
    }

    /**
     * Insert a batch of words.
     */
    suspend fun insertWords(words: List<VocabWordEntity>) = withContext(Dispatchers.IO) {
        vocabWordDao.insertWords(words)
    }

    /**
     * Delete a word.
     */
    suspend fun deleteWord(word: VocabWordEntity) = withContext(Dispatchers.IO) {
        vocabWordDao.deleteWord(word)
    }

    /**
     * Total number of words stored in the Room database.
     */
    suspend fun getTotalWordCount(): Int = withContext(Dispatchers.IO) {
        vocabWordDao.getTotalWordCount()
    }

    /**
     * Word count for a specific grade.
     */
    suspend fun getWordCountForGrade(grade: Int): Int = withContext(Dispatchers.IO) {
        vocabWordDao.getWordCountForGrade(grade)
    }

    /**
     * Seeds the Room database with curriculum (Grades 2-8) for any grade that has not yet been populated.
     */
    suspend fun seedDatabaseIfEmpty() = withContext(Dispatchers.IO) {
        val allCurriculumUnits = CurriculumRepository.getAllCurriculumUnits()
        val gradesToSeed = (2..8).filter { grade ->
            vocabWordDao.getWordCountForGrade(grade) == 0
        }
        if (gradesToSeed.isEmpty()) return@withContext

        val unitsToSeed = allCurriculumUnits.filter { it.grade in gradesToSeed }
        val unitEntities = mutableListOf<EnglishUnitEntity>()
        val wordEntities = mutableListOf<VocabWordEntity>()

        for (unit in unitsToSeed) {
            unitEntities.add(
                EnglishUnitEntity(
                    id = unit.id,
                    grade = unit.grade,
                    unitNumber = unit.unitNumber,
                    book = unit.book,
                    title = unit.title,
                    turkishTitle = unit.turkishTitle,
                    emoji = unit.emoji,
                    description = unit.description,
                    totalWords = unit.words.size
                )
            )

            for (word in unit.words) {
                wordEntities.add(
                    VocabWordEntity(
                        grade = unit.grade,
                        unitNumber = unit.unitNumber,
                        book = unit.book,
                        english = word.english,
                        turkish = word.turkish,
                        partOfSpeech = word.partOfSpeech,
                        exampleSentence = word.exampleSentence,
                        emoji = word.emoji,
                        unitTitle = unit.title
                    )
                )
            }
        }

        if (unitEntities.isNotEmpty()) {
            englishUnitDao.insertUnits(unitEntities)
        }
        if (wordEntities.isNotEmpty()) {
            vocabWordDao.insertWords(wordEntities)
        }
    }

    companion object {
        fun VocabWordEntity.toVocabWord(): VocabWord {
            return VocabWord(
                english = english,
                turkish = turkish,
                partOfSpeech = partOfSpeech,
                exampleSentence = exampleSentence,
                emoji = emoji
            )
        }

        fun VocabWord.toEntity(
            grade: Int,
            unitNumber: Int,
            book: Int = 1,
            unitTitle: String = ""
        ): VocabWordEntity {
            return VocabWordEntity(
                grade = grade,
                unitNumber = unitNumber,
                book = book,
                english = english,
                turkish = turkish,
                partOfSpeech = partOfSpeech,
                exampleSentence = exampleSentence,
                emoji = emoji,
                unitTitle = unitTitle
            )
        }
    }
}
