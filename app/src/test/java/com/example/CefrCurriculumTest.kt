package com.example

import com.example.data.cefr.CefrLevelCode
import com.example.data.cefr.CefrModuleType
import com.example.data.cefr.CefrRepository
import com.example.data.repository.CurriculumRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CefrCurriculumTest {

    @Test
    fun testCefrLevelsCountAndCodes() {
        val levels = CefrRepository.allLevels
        assertEquals(6, levels.size)

        val codes = levels.map { it.info.code }
        assertEquals(listOf("A1", "A2", "B1", "B1+", "B2", "C1"), codes)
    }

    @Test
    fun testExactTopicCountsPerLevel() {
        val a1 = CefrRepository.getLevel(CefrLevelCode.A1)
        val a2 = CefrRepository.getLevel(CefrLevelCode.A2)
        val b1 = CefrRepository.getLevel(CefrLevelCode.B1)
        val b1Plus = CefrRepository.getLevel(CefrLevelCode.B1_PLUS)
        val b2 = CefrRepository.getLevel(CefrLevelCode.B2)
        val c1 = CefrRepository.getLevel(CefrLevelCode.C1)

        assertEquals(18, a1.topics.size)
        assertEquals(18, a2.topics.size)
        assertEquals(18, b1.topics.size)
        assertEquals(18, b1Plus.topics.size)
        assertEquals(19, b2.topics.size)
        assertEquals(11, c1.topics.size)

        // Grand total must be exactly 102 topics
        assertEquals(102, CefrRepository.getAllTopics().size)
    }

    @Test
    fun testA1ExactTopicTitles() {
        val a1Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.A1).map { it.title }
        val expectedA1 = listOf(
            "Common things",
            "Common verbs and verb phrases",
            "Family and relatives",
            "Opposite adjectives for describing people and things",
            "Daily routines",
            "Days, months and seasons",
            "Food and meals",
            "Countries and nationalities",
            "Shops and shopping",
            "Parts of the body",
            "Clothes",
            "The house: rooms, parts, and things",
            "Places in a town",
            "At the restaurant",
            "Eating and drinking utensils",
            "Movement verbs",
            "Time words",
            "Basic phrasal verbs"
        )
        assertEquals(expectedA1, a1Topics)
    }

    @Test
    fun testA2ExactTopicTitles() {
        val a2Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.A2).map { it.title }
        val expectedA2 = listOf(
            "Words with prepositions",
            "Describing people's appearance",
            "Describing people's personality",
            "Shops and shopping",
            "Clothes",
            "Housework",
            "Towns and cities",
            "Common phrasal verbs",
            "The weather",
            "In a hotel",
            "Hobbies and free time",
            "Say, tell, speak, talk, etc.",
            "Giving directions",
            "Holidays",
            "The countryside",
            "Containers and quantities",
            "Technology",
            "Everyday problems and solutions"
        )
        assertEquals(expectedA2, a2Topics)
    }

    @Test
    fun testB1ExactTopicTitles() {
        val b1Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.B1).map { it.title }
        val expectedB1 = listOf(
            "More daily routines",
            "Relationships",
            "Education",
            "Money",
            "Work",
            "Food and cooking",
            "Hotels and accommodation",
            "Transport",
            "Houses",
            "Free time activities",
            "Sport",
            "The body: parts and actions",
            "News and media",
            "Animals and their bodies and sounds",
            "Types of movies and TV shows",
            "Phone Talk",
            "Age and life stages",
            "Pollution and how to stop it"
        )
        assertEquals(expectedB1, b1Topics)
    }

    @Test
    fun testB1PlusExactTopicTitles() {
        val b1PlusTopics = CefrRepository.getTopicsForLevel(CefrLevelCode.B1_PLUS).map { it.title }
        val expectedB1Plus = listOf(
            "The weather and natural disasters",
            "Health problems and injuries",
            "Air travel",
            "Crime and punishment",
            "Types of crime and offenders",
            "Clothes",
            "Technology",
            "Personality",
            "Business",
            "Houses and home words",
            "Fears and phobias",
            "The animal world",
            "Describing books",
            "Word pairs",
            "Travel",
            "Everyday problems",
            "Social media actions",
            "B1+ Phrasal verbs I"
        )
        assertEquals(expectedB1Plus, b1PlusTopics)
    }

    @Test
    fun testB2ExactTopicTitles() {
        val b2Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.B2).map { it.title }
        val expectedB2 = listOf(
            "Relationships",
            "Feelings and emotions",
            "News and media",
            "War and peace",
            "Tourism",
            "Pollution and the environment",
            "Money and finance",
            "Cars, roads and traffic",
            "Health and sickness",
            "Work and jobs",
            "Education",
            "Challenges and achievements",
            "Food and food products",
            "The human voice and other sounds",
            "Socializing and social events",
            "Talking about movies",
            "Technology: Managing your devices",
            "Phrasal verbs I",
            "Phrasal verbs II"
        )
        assertEquals(expectedB2, b2Topics)
    }

    @Test
    fun testC1ExactTopicTitles() {
        val c1Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.C1).map { it.title }
        val expectedC1 = listOf(
            "Feelings and reactions",
            "Ways of walking",
            "Vague language: imprecision",
            "Idiomatic infinitive phrases",
            "Adverb-adjective collocations",
            "Eating and drinking",
            "Time and place idioms",
            "Government and politics",
            "Cause and effect",
            "Numbers, statistics and trends",
            "Advantages, disadvantages and trade-offs"
        )
        assertEquals(expectedC1, c1Topics)
    }

    @Test
    fun testModulesExtensibility() {
        CefrRepository.allLevels.forEach { level ->
            assertEquals(4, level.modules.size)

            val vocabModule = level.modules.find { it.type == CefrModuleType.VOCABULARY }
            assertNotNull(vocabModule)
            assertTrue(vocabModule!!.isAvailable)
            assertEquals("Ready", vocabModule.badgeText)

            val grammarModule = level.modules.find { it.type == CefrModuleType.GRAMMAR }
            assertNotNull(grammarModule)
            assertFalse(grammarModule!!.isAvailable)
            assertEquals("Coming Soon", grammarModule.badgeText)

            val readingModule = level.modules.find { it.type == CefrModuleType.READING }
            assertNotNull(readingModule)
            assertFalse(readingModule!!.isAvailable)
            assertEquals("Coming Soon", readingModule.badgeText)

            val listeningModule = level.modules.find { it.type == CefrModuleType.LISTENING }
            assertNotNull(listeningModule)
            assertFalse(listeningModule!!.isAvailable)
            assertEquals("Coming Soon", listeningModule.badgeText)
        }
    }

    @Test
    fun testJsonExportCompleteness() {
        val json = CefrRepository.getCurriculumJson()
        assertTrue(json.contains("\"framework\": \"CEFR English Curriculum\""))
        assertTrue(json.contains("\"totalLevels\": 6"))
        assertTrue(json.contains("\"totalTopics\": 102"))
        assertTrue(json.contains("\"code\": \"A1\""))
        assertTrue(json.contains("\"code\": \"C1\""))
        assertTrue(json.contains("\"title\": \"Common things\""))
        assertTrue(json.contains("\"title\": \"Advantages, disadvantages and trade-offs\""))
    }

    @Test
    fun testEnglishUnitConversionAndCurriculumIntegration() {
        val topic = CefrRepository.getTopic("cefr_a1_t01")!!
        val unit = topic.toEnglishUnit()
        assertEquals(201, unit.grade)
        assertEquals(1, unit.unitNumber)
        assertEquals("1. Common things", unit.title)
        assertTrue(unit.words.isNotEmpty())

        val lookupUnit = CurriculumRepository.getUnit(201, 1)
        assertNotNull(lookupUnit)
        assertEquals(unit.title, lookupUnit!!.title)
    }

    @Test
    fun testB1Topic1CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t01")
        assertNotNull(topic)
        assertEquals("More daily routines", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(1, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic2CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t02")
        assertNotNull(topic)
        assertEquals("Relationships", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(2, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic3CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t03")
        assertNotNull(topic)
        assertEquals("Education", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(3, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic4CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t04")
        assertNotNull(topic)
        assertEquals("Money", topic!!.title)
        assertEquals(28, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(4, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic5CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t05")
        assertNotNull(topic)
        assertEquals("Work", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(5, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic6CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t06")
        assertNotNull(topic)
        assertEquals("Food and cooking", topic!!.title)
        assertEquals(38, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(6, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic7CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t07")
        assertNotNull(topic)
        assertEquals("Hotels and accommodation", topic!!.title)
        assertEquals(41, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(7, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic8CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t08")
        assertNotNull(topic)
        assertEquals("Transport", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(8, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic9CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t09")
        assertNotNull(topic)
        assertEquals("Houses", topic!!.title)
        assertEquals(30, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(9, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic10CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t10")
        assertNotNull(topic)
        assertEquals("Free time activities", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(10, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic11CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t11")
        assertNotNull(topic)
        assertEquals("Sport", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(11, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic12CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t12")
        assertNotNull(topic)
        assertEquals("The body: parts and actions", topic!!.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(12, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic13CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t13")
        assertNotNull(topic)
        assertEquals("News and media", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(13, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic14CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t14")
        assertNotNull(topic)
        assertEquals("Animals and their bodies and sounds", topic!!.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(14, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic15CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t15")
        assertNotNull(topic)
        assertEquals("Types of movies and TV shows", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(15, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic16CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t16")
        assertNotNull(topic)
        assertEquals("Phone Talk", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(16, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic17CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t17")
        assertNotNull(topic)
        assertEquals("Age and life stages", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(17, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1Topic18CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1_t18")
        assertNotNull(topic)
        assertEquals("Pollution and how to stop it", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(203, unit.grade)
        assertEquals(18, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1LevelAll18TopicsFullyWired() {
        val b1Topics = CefrRepository.getTopicsForLevel(CefrLevelCode.B1)
        assertEquals(18, b1Topics.size)

        b1Topics.forEach { topic ->
            val unit = topic.toEnglishUnit()
            assertEquals(203, unit.grade)
            assertTrue(unit.words.isNotEmpty())

            val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
            assertEquals("Topic ${topic.topicNumber} blank fill exercises count", 2, blankFillExercises.size)
            assertEquals("Topic ${topic.topicNumber} blank fill 1 sentences", 10, blankFillExercises[0].sentences.size)
            assertEquals("Topic ${topic.topicNumber} blank fill 2 sentences", 10, blankFillExercises[1].sentences.size)

            val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
            val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
            assertEquals("Topic ${topic.topicNumber} inline step 1", 10, inlineStep1.size)
            assertEquals("Topic ${topic.topicNumber} inline step 2", 10, inlineStep2.size)

            val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
            assertEquals("Topic ${topic.topicNumber} tests count", 3, tests.size)
            assertEquals("Topic ${topic.topicNumber} test 1 questions", 10, tests[0].questions.size)
            assertEquals("Topic ${topic.topicNumber} test 2 questions", 10, tests[1].questions.size)
            assertEquals("Topic ${topic.topicNumber} test 3 questions", 10, tests[2].questions.size)
        }
    }

    @Test
    fun testB1PlusTopic1CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t01")
        assertNotNull(topic)
        assertEquals("The weather and natural disasters", topic!!.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(1, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic2CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t02")
        assertNotNull(topic)
        assertEquals("Health problems and injuries", topic!!.title)
        assertEquals(34, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(2, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic3CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t03")
        assertNotNull(topic)
        assertEquals("Air travel", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(3, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic4CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t04")
        assertNotNull(topic)
        assertEquals("Crime and punishment", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(4, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic5CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t05")
        assertNotNull(topic)
        assertEquals("Types of crime and offenders", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(5, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic6CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t06")
        assertNotNull(topic)
        assertEquals("Clothes", topic!!.title)
        assertEquals(44, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(6, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic7CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t07")
        assertNotNull(topic)
        assertEquals("Technology", topic!!.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(7, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic8CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t08")
        assertNotNull(topic)
        assertEquals("Personality", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(8, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic9CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t09")
        assertNotNull(topic)
        assertEquals("Business", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(9, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic10CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t10")
        assertNotNull(topic)
        assertEquals("Houses and home words", topic!!.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(10, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic11CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t11")
        assertNotNull(topic)
        assertEquals("Fears and phobias", topic!!.title)
        assertEquals(28, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(11, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic12CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t12")
        assertNotNull(topic)
        assertEquals("The animal world", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(12, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic13CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t13")
        assertNotNull(topic)
        assertEquals("Describing books", topic!!.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(13, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic14CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t14")
        assertNotNull(topic)
        assertEquals("Word pairs", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(14, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic15CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t15")
        assertNotNull(topic)
        assertEquals("Travel", topic!!.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(15, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic16CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t16")
        assertNotNull(topic)
        assertEquals("B1+", topic!!.levelCode)
        assertEquals(16, topic.topicNumber)
        assertEquals("Everyday problems", topic.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(16, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic17CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t17")
        assertNotNull(topic)
        assertEquals("B1+", topic!!.levelCode)
        assertEquals(17, topic.topicNumber)
        assertEquals("Social media actions", topic.title)
        assertEquals(16, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(17, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB1PlusTopic18CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b1p_t18")
        assertNotNull(topic)
        assertEquals("B1+", topic!!.levelCode)
        assertEquals(18, topic.topicNumber)
        assertEquals("Phrasal Verbs", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(204, unit.grade)
        assertEquals(18, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic1CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t01")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(1, topic.topicNumber)
        assertEquals("Relationships", topic.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(1, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic2CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t02")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(2, topic.topicNumber)
        assertEquals("Feelings and emotions", topic.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(2, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic3CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t03")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(3, topic.topicNumber)
        assertEquals("News and media", topic.title)
        assertEquals(28, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(3, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic4CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t04")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(4, topic.topicNumber)
        assertEquals("War and peace", topic.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(4, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic5CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t05")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(5, topic.topicNumber)
        assertEquals("Tourism", topic.title)
        assertEquals(26, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(5, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic6CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t06")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(6, topic.topicNumber)
        assertEquals("Pollution and the environment", topic.title)
        assertEquals(33, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(6, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic7CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t07")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(7, topic.topicNumber)
        assertEquals("Money and finance", topic.title)
        assertEquals(39, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(7, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic8CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t08")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(8, topic.topicNumber)
        assertEquals("Cars, roads and traffic", topic.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(8, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic9CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t09")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(9, topic.topicNumber)
        assertEquals("Health and sickness", topic.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(9, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic10CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t10")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(10, topic.topicNumber)
        assertEquals("Work and jobs", topic.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(10, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic11CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t11")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(11, topic.topicNumber)
        assertEquals("Education", topic.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(11, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic12CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t12")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(12, topic.topicNumber)
        assertEquals("Challenges and achievements", topic.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(12, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic13CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t13")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(13, topic.topicNumber)
        assertEquals("Food and food products", topic.title)
        assertEquals(36, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(13, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic14CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t14")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(14, topic.topicNumber)
        assertEquals("The human voice and other sounds", topic.title)
        assertEquals(28, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(14, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic15CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t15")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(15, topic.topicNumber)
        assertEquals("Socializing and social events", topic.title)
        assertEquals(28, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(15, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic16CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t16")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(16, topic.topicNumber)
        assertEquals("Talking about movies", topic.title)
        assertEquals(32, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(16, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic17CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t17")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(17, topic.topicNumber)
        assertEquals("Technology: Managing your devices", topic.title)
        assertEquals(16, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(17, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic18CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t18")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(18, topic.topicNumber)
        assertEquals("Phrasal verbs I", topic.title)
        assertEquals(30, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(18, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(3, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[2].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)
        assertEquals(10, blankFillExercises[2].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        val inlineStep3 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 3)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)
        assertEquals(10, inlineStep3.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testB2Topic19CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_b2_t19")
        assertNotNull(topic)
        assertEquals("B2", topic!!.levelCode)
        assertEquals(19, topic.topicNumber)
        assertEquals("Phrasal verbs II", topic.title)
        assertEquals(30, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(205, unit.grade)
        assertEquals(19, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(3, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[2].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)
        assertEquals(10, blankFillExercises[2].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        val inlineStep3 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 3)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)
        assertEquals(10, inlineStep3.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic1CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t01")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(1, topic.topicNumber)
        assertEquals("Feelings and reactions", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(1, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic2CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t02")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(2, topic.topicNumber)
        assertEquals("Ways of walking", topic.title)
        assertEquals(24, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(2, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        val inlineStep3 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 3)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)
        assertEquals(10, inlineStep3.size)

        val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.INLINE_CHOOSER, unit = unit)
        assertEquals(3, maxSteps)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic3CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t03")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(3, topic.topicNumber)
        assertEquals("Vague language", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(3, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic4CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t04")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(4, topic.topicNumber)
        assertEquals("Idiomatic infinitive phrases", topic.title)
        assertEquals(18, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(4, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic5CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t05")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(5, topic.topicNumber)
        assertEquals("Adverb-adjective collocations", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(5, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)
    }

    @Test
    fun testC1Topic6CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t06")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(6, topic.topicNumber)
        assertEquals("Eating and drinking", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(6, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("D", "B", "D", "B", "C", "A", "C", "A", "C", "C"), quiz3Answers)
    }

    @Test
    fun testC1Topic7CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t07")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(7, topic.topicNumber)
        assertEquals("Time and place idioms", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(7, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("B", "B", "A", "B", "C", "D", "D", "A", "C", "B"), quiz3Answers)
    }

    @Test
    fun testC1Topic8CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t08")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(8, topic.topicNumber)
        assertEquals("Government and politics", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(8, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("C", "B", "A", "B", "D", "C", "B", "C", "A", "D"), quiz3Answers)
    }

    @Test
    fun testC1Topic9CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t09")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(9, topic.topicNumber)
        assertEquals("Cause and effect", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(9, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("A", "B", "C", "D", "A", "C", "B", "B", "B", "D"), quiz3Answers)
    }

    @Test
    fun testC1Topic10CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t10")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(10, topic.topicNumber)
        assertEquals("Numbers, statistics and trends", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(10, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("B", "A", "D", "C", "B", "A", "C", "D", "B", "C"), quiz3Answers)
    }

    @Test
    fun testC1Topic11CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t11")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(11, topic.topicNumber)
        assertEquals("Advantages, disadvantages and trade-offs", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(11, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("C", "D", "B", "A", "C", "B", "B", "D", "A", "C"), quiz3Answers)
    }

    @Test
    fun testC1Topic12CompletenessAndActivities() {
        val topic = CefrRepository.getTopic("cefr_c1_t12")
        assertNotNull(topic)
        assertEquals("C1", topic!!.levelCode)
        assertEquals(12, topic.topicNumber)
        assertEquals("Argument and debate", topic.title)
        assertEquals(20, topic.words.size)

        val unit = topic.toEnglishUnit()
        assertEquals(206, unit.grade)
        assertEquals(12, unit.unitNumber)

        val blankFillExercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        assertEquals(2, blankFillExercises.size)
        assertEquals(10, blankFillExercises[0].sentences.size)
        assertEquals(10, blankFillExercises[1].sentences.size)
        assertEquals(10, blankFillExercises[0].wordBank.size)
        assertEquals(10, blankFillExercises[1].wordBank.size)

        val inlineStep1 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 1)
        val inlineStep2 = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step = 2)
        assertEquals(10, inlineStep1.size)
        assertEquals(10, inlineStep2.size)

        val tests = com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        assertEquals(3, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)
        assertEquals(10, tests[2].questions.size)

        val quiz3Answers = tests[2].questions.map { it.correctOption }
        assertEquals(listOf("B", "D", "A", "C", "B", "C", "A", "D", "B", "C"), quiz3Answers)
    }
}











