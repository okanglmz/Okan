package com.example

import com.example.data.highschool.HighSchoolCefrLevel
import com.example.data.highschool.HighSchoolCurriculumRepository
import com.example.data.highschool.HighSchoolModuleType
import com.example.data.repository.CurriculumRepository
import com.example.data.repository.ExtracurricularTestsRepository
import com.example.data.repository.Grade12TestsRepository
import com.example.data.repository.YksPastExamsRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class HighSchoolCurriculumTest {

    @Test
    fun testCurriculumRepositoryIncludesGrades9To12() {
        val gradeIds = CurriculumRepository.grades.map { it.id }
        assertTrue("Grade 9 must be present", gradeIds.contains(9))
        assertTrue("Grade 10 must be present", gradeIds.contains(10))
        assertTrue("Grade 11 must be present", gradeIds.contains(11))
        assertTrue("Grade 12 must be present", gradeIds.contains(12))

        val g9 = CurriculumRepository.grades.find { it.id == 9 }
        assertNotNull(g9)
        assertEquals("9. Sınıf", g9?.title)
        assertTrue(g9?.subtitle?.contains("B1.1") == true)
        assertEquals(8, g9?.totalUnits)

        val g10 = CurriculumRepository.grades.find { it.id == 10 }
        assertNotNull(g10)
        assertEquals("10. Sınıf", g10?.title)
        assertTrue(g10?.subtitle?.contains("B1.2") == true)
        assertEquals(8, g10?.totalUnits)

        val g11 = CurriculumRepository.grades.find { it.id == 11 }
        assertNotNull(g11)
        assertEquals("11. Sınıf", g11?.title)
        assertTrue(g11?.subtitle?.contains("B1.3") == true)
        assertEquals(8, g11?.totalUnits)

        val g12 = CurriculumRepository.grades.find { it.id == 12 }
        assertNotNull(g12)
        assertEquals("12. Sınıf", g12?.title)
        assertTrue(g12?.subtitle?.contains("B2.1") == true)
        assertEquals(10, g12?.totalUnits)
    }

    @Test
    fun testGrade9ThemesExactTitlesAndCefrLevel() {
        val themes = HighSchoolCurriculumRepository.getThemesForGrade(9)
        assertEquals(8, themes.size)

        val expectedTitles = listOf(
            "School Life",
            "Classroom Life",
            "Personal Life: Physical Appearance & Personality",
            "Family Life",
            "Life in the House & Neighbourhood",
            "Life in the City & Country",
            "Life in the World & Nature",
            "Life in the Universe & Future"
        )
        val expectedTurkishTitles = listOf(
            "Okul Yaşamı",
            "Sınıf Yaşamı",
            "Kişisel Yaşam: Fiziksel Görünüş ve Kişilik",
            "Aile Yaşamı",
            "Ev ve Mahalle Yaşamı",
            "Şehir ve Ülke Yaşamı",
            "Dünya ve Doğa Yaşamı",
            "Evren ve Gelecekte Yaşam"
        )

        themes.forEachIndexed { index, theme ->
            assertEquals(expectedTitles[index], theme.title)
            assertEquals(expectedTurkishTitles[index], theme.turkishTitle)
            assertEquals(HighSchoolCefrLevel.B1_1, theme.cefrLevel)
            assertEquals(9, theme.grade)
            assertEquals(index + 1, theme.themeNumber)
            assertNotNull(theme.words)
        }
    }

    @Test
    fun testGrade10ThemesExactTitlesAndCefrLevel() {
        val themes = HighSchoolCurriculumRepository.getThemesForGrade(10)
        assertEquals(8, themes.size)

        val expectedTitles = listOf(
            "School Life & Education",
            "Classroom Life & Learning",
            "Personal Life & Well-Being",
            "Family Life & Home",
            "Life in the Neighbourhood & City & Social Life",
            "Life in the World and Culture",
            "Life in Nature & Global Problems",
            "Life in the Universe & Future"
        )
        val expectedTurkishTitles = listOf(
            "Okul Yaşamı ve Eğitim",
            "Sınıf Yaşamı ve Öğrenme",
            "Kişisel Yaşam ve İyi Oluş",
            "Aile Yaşamı ve Ev",
            "Mahalle, Şehir ve Sosyal Yaşam",
            "Dünyada Yaşam ve Kültür",
            "Doğada Yaşam ve Küresel Sorunlar",
            "Evren ve Gelecekte Yaşam"
        )

        themes.forEachIndexed { index, theme ->
            assertEquals(expectedTitles[index], theme.title)
            assertEquals(expectedTurkishTitles[index], theme.turkishTitle)
            assertEquals(HighSchoolCefrLevel.B1_2, theme.cefrLevel)
            assertEquals(10, theme.grade)
            assertEquals(index + 1, theme.themeNumber)
            assertNotNull(theme.words)
        }
    }

    @Test
    fun testGrade11ThemesExactTitlesAndCefrLevel() {
        val themes = HighSchoolCurriculumRepository.getThemesForGrade(11)
        assertEquals(8, themes.size)

        val expectedTitles = listOf(
            "School Life & Education",
            "Classroom Life & Learning",
            "Personal Life & Well-Being",
            "Family Life & Home",
            "Life in the Neighbourhood & City & Social Life",
            "Life in the World and Culture",
            "Life in Nature & Global Problems",
            "Life in the Universe & Future"
        )
        val expectedTurkishTitles = listOf(
            "Okul Yaşamı ve Eğitim",
            "Sınıf Yaşamı ve Öğrenme",
            "Kişisel Yaşam ve İyi Oluş",
            "Aile Yaşamı ve Ev",
            "Mahalle, Şehir ve Sosyal Yaşam",
            "Dünyada Yaşam ve Kültür",
            "Doğada Yaşam ve Küresel Sorunlar",
            "Evren ve Gelecekte Yaşam"
        )

        themes.forEachIndexed { index, theme ->
            assertEquals(expectedTitles[index], theme.title)
            assertEquals(expectedTurkishTitles[index], theme.turkishTitle)
            assertEquals(HighSchoolCefrLevel.B1_3, theme.cefrLevel)
            assertEquals(11, theme.grade)
            assertEquals(index + 1, theme.themeNumber)
            // Grade 11 has academic vocabulary preserved
            assertTrue("Theme ${theme.themeNumber} words should be populated", theme.words.isNotEmpty())
        }
    }

    @Test
    fun testGrade12ThemesExactTitlesAndCefrLevel() {
        val themes = HighSchoolCurriculumRepository.getThemesForGrade(12)
        assertEquals(10, themes.size)

        val expectedTitles = listOf(
            "Music",
            "Friendship",
            "Human Rights",
            "Coming Soon",
            "Psychology",
            "Favors",
            "News Stories",
            "Alternative Energy",
            "Technology",
            "Manners"
        )
        val expectedTurkishTitles = listOf(
            "Müzik",
            "Arkadaşlık",
            "İnsan Hakları",
            "Yakında / Gelecek Planları",
            "Psikoloji",
            "İyilikler / Yardımlaşma",
            "Haber Hikayeleri",
            "Alternatif Enerji",
            "Teknoloji",
            "Görgü Kuralları"
        )

        themes.forEachIndexed { index, theme ->
            assertEquals(expectedTitles[index], theme.title)
            assertEquals(expectedTurkishTitles[index], theme.turkishTitle)
            assertEquals(HighSchoolCefrLevel.B2_1, theme.cefrLevel)
            assertEquals(12, theme.grade)
            assertEquals(index + 1, theme.themeNumber)
            assertNotNull(theme.words)
        }
    }

    @Test
    fun testModularFourModulesPerTheme() {
        // Every theme across 9, 10, 11, and 12 must have the 4 modules:
        // VOCABULARY, GRAMMAR, READING, LISTENING
        // Themes in Grade 11 & 12 also include TEST
        listOf(9, 10, 11, 12).forEach { gradeId ->
            val themes = HighSchoolCurriculumRepository.getThemesForGrade(gradeId)
            themes.forEach { theme ->
                val modules = theme.getModules()
                val moduleTypes = modules.map { it.type }

                assertTrue("${theme.title} must have VOCABULARY", moduleTypes.contains(HighSchoolModuleType.VOCABULARY))
                assertTrue("${theme.title} must have GRAMMAR", moduleTypes.contains(HighSchoolModuleType.GRAMMAR))
                assertTrue("${theme.title} must have READING", moduleTypes.contains(HighSchoolModuleType.READING))
                assertTrue("${theme.title} must have LISTENING", moduleTypes.contains(HighSchoolModuleType.LISTENING))

                val vocabMod = modules.find { it.type == HighSchoolModuleType.VOCABULARY }
                assertTrue("Vocabulary module must be available/active", vocabMod?.isAvailable == true)

                val grammarMod = modules.find { it.type == HighSchoolModuleType.GRAMMAR }
                assertFalse("Grammar module must not be available yet", grammarMod?.isAvailable == true)
                assertEquals("Coming Soon", grammarMod?.badgeText)

                val readingMod = modules.find { it.type == HighSchoolModuleType.READING }
                assertFalse("Reading module must not be available yet", readingMod?.isAvailable == true)
                assertEquals("Coming Soon", readingMod?.badgeText)

                val listeningMod = modules.find { it.type == HighSchoolModuleType.LISTENING }
                assertFalse("Listening module must not be available yet", listeningMod?.isAvailable == true)
                assertEquals("Coming Soon", listeningMod?.badgeText)

                if (gradeId in 11..12) {
                    assertTrue("${theme.title} must have TEST", moduleTypes.contains(HighSchoolModuleType.TEST))
                    val testMod = modules.find { it.type == HighSchoolModuleType.TEST }
                    assertTrue("Test module must be available in Grade $gradeId", testMod?.isAvailable == true)
                }
            }
        }
    }

    @Test
    fun testExistingTestsPreservationInGrade11And12() {
        // 1. Grade 12 Tests repository preserved (60 tests)
        val g12Tests = Grade12TestsRepository.allTests
        assertEquals("Grade 12 tests must have exactly 60 tests", 60, g12Tests.size)

        // 2. YKS Past exams repository preserved (70 tests)
        val yksPastTests = YksPastExamsRepository.allTests
        assertEquals("YKS past exams must have 70 tests", 70, yksPastTests.size)

        // 3. Extracurricular test mapping preserved for Grade 11
        val g11Units = HighSchoolCurriculumRepository.getUnitsForGrade(11)
        g11Units.forEach { unit ->
            val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
            assertTrue("Grade 11 ${unit.title} must have tests available", tests.isNotEmpty())
        }

        // 4. Extracurricular test mapping preserved for Grade 12 themes
        val g12Units = HighSchoolCurriculumRepository.getUnitsForGrade(12)
        val g12ThemeUnits = g12Units.filter { it.id.startsWith("g12_theme_") }
        assertEquals(10, g12ThemeUnits.size)
        g12ThemeUnits.forEach { unit ->
            val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
            assertTrue("Grade 12 ${unit.title} must have tests mapped", tests.isNotEmpty())
        }
    }

    @Test
    fun testExtensibleSchemaTemplateFilesExist() {
        val jsonAsset = listOf(
            File("src/main/assets/high_school_curriculum_template.json"),
            File("app/src/main/assets/high_school_curriculum_template.json")
        ).find { it.exists() }
        assertNotNull("high_school_curriculum_template.json must exist in assets", jsonAsset)
        val jsonContent = jsonAsset!!.readText()
        assertTrue(jsonContent.contains("\"grade\": 9"))
        assertTrue(jsonContent.contains("\"grade\": 10"))
        assertTrue(jsonContent.contains("\"grade\": 11"))
        assertTrue(jsonContent.contains("\"grade\": 12"))
        assertTrue(jsonContent.contains("\"words\": []"))

        val tsAsset = listOf(
            File("src/main/assets/high_school_schema.ts"),
            File("app/src/main/assets/high_school_schema.ts")
        ).find { it.exists() }
        assertNotNull("high_school_schema.ts must exist in assets", tsAsset)
        val tsContent = tsAsset!!.readText()
        assertTrue(tsContent.contains("HighSchoolTheme"))
        assertTrue(tsContent.contains("VocabWordItem"))
    }

    @Test
    fun testSampleWordsPreviewEngine() {
        val sampleG9T1 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 1)
        assertEquals(40, sampleG9T1.size)
        assertEquals("ancient", sampleG9T1.first().english)

        val sampleG9T2 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 2)
        assertEquals(47, sampleG9T2.size)
        assertEquals("always", sampleG9T2.first().english)

        val sampleG9T3 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 3)
        assertEquals(42, sampleG9T3.size)
        assertEquals("attractive", sampleG9T3.first().english)

        val sampleG9T4 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 4)
        assertEquals(50, sampleG9T4.size)
        assertEquals("accountant", sampleG9T4.first().english)

        val sampleG9T5 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 5)
        assertEquals(46, sampleG9T5.size)
        assertEquals("basin", sampleG9T5.first().english)

        val sampleG9T6 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 6)
        assertEquals(49, sampleG9T6.size)
        assertEquals("aubergine", sampleG9T6.first().english)

        val sampleG9T7 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 7)
        assertEquals(50, sampleG9T7.size)
        assertEquals("affect", sampleG9T7.first().english)

        val sampleG9T8 = HighSchoolCurriculumRepository.getSampleWordsForTheme(9, 8)
        assertEquals(50, sampleG9T8.size)
        assertEquals("action", sampleG9T8.first().english)

        val sampleG10T1 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 1)
        assertEquals(45, sampleG10T1.size)
        assertEquals("anxiety", sampleG10T1.first().english)

        val sampleG10T2 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 2)
        assertEquals(27, sampleG10T2.size)
        assertEquals("access", sampleG10T2.first().english)

        val sampleG10T3 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 3)
        assertEquals(71, sampleG10T3.size)
        assertEquals("acne", sampleG10T3.first().english)

        val sampleG10T4 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 4)
        assertEquals(34, sampleG10T4.size)
        assertEquals("archery", sampleG10T4.first().english)

        val sampleG10T5 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 5)
        assertEquals(50, sampleG10T5.size)
        assertEquals("advice", sampleG10T5.first().english)

        val sampleG10T6 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 6)
        assertEquals(48, sampleG10T6.size)
        assertEquals("Africa", sampleG10T6.first().english)

        val sampleG10T7 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 7)
        assertEquals(31, sampleG10T7.size)
        assertEquals("be environmentally conscious", sampleG10T7.first().english)

        val sampleG10T8 = HighSchoolCurriculumRepository.getSampleWordsForTheme(10, 8)
        assertEquals(42, sampleG10T8.size)
        assertEquals("asteroid", sampleG10T8.first().english)

        val sampleG12T1 = HighSchoolCurriculumRepository.getSampleWordsForTheme(12, 1)
        assertEquals(8, sampleG12T1.size)
        assertEquals("melody", sampleG12T1.first().english)
    }

    @Test
    fun testGrade10Theme1ActivitiesAndDefinitions() {
        val g10Unit1 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 1 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit1)
        assertEquals("Grade 10 Theme 1 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit1)
        assertEquals("Grade 10 Theme 1 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit1)
        assertEquals("Grade 10 Theme 1 must have 20 inline choices", 20, inlineChoices.size)

        val anxietyDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("anxiety")
        assertNotNull("anxiety definition must exist", anxietyDef)
        assertTrue(anxietyDef!!.contains("worry"))

        val perfectionistDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("perfectionist")
        assertNotNull("perfectionist definition must exist", perfectionistDef)
        assertTrue(perfectionistDef!!.contains("perfection"))
    }

    @Test
    fun testGrade10Theme2ActivitiesAndDefinitions() {
        val g10Unit2 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 2 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit2)
        assertEquals("Grade 10 Theme 2 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit2)
        assertEquals("Grade 10 Theme 2 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit2)
        assertEquals("Grade 10 Theme 2 must have 20 inline choices", 20, inlineChoices.size)

        val accessDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("access")
        assertNotNull("access definition must exist", accessDef)
        assertTrue(accessDef!!.contains("information"))

        val aiDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("artificial intelligence (ai)")
        assertNotNull("ai definition must exist", aiDef)
        assertTrue(aiDef!!.contains("thinking"))
    }

    @Test
    fun testGrade10Theme3ActivitiesAndDefinitions() {
        val g10Unit3 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 3 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit3)
        assertEquals("Grade 10 Theme 3 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit3)
        assertEquals("Grade 10 Theme 3 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit3)
        assertEquals("Grade 10 Theme 3 must have 20 inline choices", 20, inlineChoices.size)

        val acneDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("acne")
        assertNotNull("acne definition must exist", acneDef)
        assertTrue(acneDef!!.contains("spots"))

        val empathyDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("empathy")
        assertNotNull("empathy definition must exist", empathyDef)
        assertTrue(empathyDef!!.contains("feelings"))
    }

    @Test
    fun testGrade10Theme4ActivitiesAndDefinitions() {
        val g10Unit4 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 4 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit4)
        assertEquals("Grade 10 Theme 4 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit4)
        assertEquals("Grade 10 Theme 4 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit4)
        assertEquals("Grade 10 Theme 4 must have 20 inline choices", 20, inlineChoices.size)

        val archeryDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("archery")
        assertNotNull("archery definition must exist", archeryDef)
        assertTrue(archeryDef!!.contains("arrows"))

        val commuteDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("commute")
        assertNotNull("commute definition must exist", commuteDef)
        assertTrue(commuteDef!!.contains("travel"))
    }

    @Test
    fun testGrade10Theme5ActivitiesAndDefinitions() {
        val g10Unit5 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 5 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit5)
        assertEquals("Grade 10 Theme 5 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit5)
        assertEquals("Grade 10 Theme 5 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit5)
        assertEquals("Grade 10 Theme 5 must have 20 inline choices", 20, inlineChoices.size)

        val adviceDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("advice")
        assertNotNull("advice definition must exist", adviceDef)
        assertTrue(adviceDef!!.contains("opinion") || adviceDef.contains("suggestion"))

        val undergroundDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("the underground")
        assertNotNull("the underground definition must exist", undergroundDef)
        assertTrue(undergroundDef!!.contains("railway"))
    }

    @Test
    fun testGrade10Theme6ActivitiesAndDefinitions() {
        val g10Unit6 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 6 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit6)
        assertEquals("Grade 10 Theme 6 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit6)
        assertEquals("Grade 10 Theme 6 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit6)
        assertEquals("Grade 10 Theme 6 must have 20 inline choices", 20, inlineChoices.size)

        val africaDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("africa")
        assertNotNull("africa definition must exist", africaDef)
        assertTrue(africaDef!!.contains("continent"))

        val veganDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("vegan")
        assertNotNull("vegan definition must exist", veganDef)
        assertTrue(veganDef!!.contains("animal"))
    }

    @Test
    fun testGrade10Theme7ActivitiesAndDefinitions() {
        val g10Unit7 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 7 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit7)
        assertEquals("Grade 10 Theme 7 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit7)
        assertEquals("Grade 10 Theme 7 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit7)
        assertEquals("Grade 10 Theme 7 must have 20 inline choices", 20, inlineChoices.size)

        val floodDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("flood")
        assertNotNull("flood definition must exist", floodDef)
        assertTrue(floodDef!!.contains("water"))

        val deforestationDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("deforestation")
        assertNotNull("deforestation definition must exist", deforestationDef)
        assertTrue(deforestationDef!!.contains("trees"))
    }

    @Test
    fun testGrade10Theme8ActivitiesAndDefinitions() {
        val g10Unit8 = HighSchoolCurriculumRepository.getUnitsForGrade(10).first { it.unitNumber == 8 }

        val tests = com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(g10Unit8)
        assertEquals("Grade 10 Theme 8 must have 2 tests", 2, tests.size)
        assertEquals(10, tests[0].questions.size)
        assertEquals(10, tests[1].questions.size)

        val blankFills = com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(g10Unit8)
        assertEquals("Grade 10 Theme 8 must have 2 blank fill exercises", 2, blankFills.size)
        assertEquals(10, blankFills[0].sentences.size)
        assertEquals(10, blankFills[1].sentences.size)

        val inlineChoices = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(g10Unit8)
        assertEquals("Grade 10 Theme 8 must have 20 inline choices", 20, inlineChoices.size)

        val asteroidDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("asteroid")
        assertNotNull("asteroid definition must exist", asteroidDef)
        assertTrue(asteroidDef!!.contains("rocky"))

        val astronautDef = com.example.data.highschool.HighSchoolActivitiesRepository.getDefinition("astronaut")
        assertNotNull("astronaut definition must exist", astronautDef)
        assertTrue(astronautDef!!.contains("spacecraft"))
    }
}
