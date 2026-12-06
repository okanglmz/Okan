package com.example

import com.example.data.repository.ActivityDataRepository
import com.example.data.repository.CurriculumRepository
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun testCurriculumGrade3UnitsCount() {
        val grade3Units = CurriculumRepository.getUnitsForGrade(3)
        assertEquals(10, grade3Units.size)
        
        // Verify key units
        val unit1 = CurriculumRepository.getUnit(3, 1)
        assertNotNull(unit1)
        assertTrue(unit1!!.words.any { it.english == "eighteen" })
        assertTrue(unit1.words.any { it.english == "good morning" })

        val unit3 = CurriculumRepository.getUnit(3, 3)
        assertNotNull(unit3)
        assertTrue(unit3!!.words.any { it.english == "old" && it.turkish.contains("yaşlı") })
        assertTrue(unit3.words.any { it.english == "strong" })

        val unit10 = CurriculumRepository.getUnit(3, 10)
        assertNotNull(unit10)
        assertTrue(unit10!!.words.any { it.english == "ladybird" })
    }

    @Test
    fun testCurriculumGrade4UnitsCount() {
        val grade4Units = CurriculumRepository.getUnitsForGrade(4)
        assertEquals(10, grade4Units.size)

        // Verify key 4th Grade units
        val u1 = CurriculumRepository.getUnit(4, 1)
        assertNotNull(u1)
        assertTrue(u1!!.words.any { it.english == "pencil case" })
        assertTrue(u1.words.any { it.english == "raise hand" })

        val u2 = CurriculumRepository.getUnit(4, 2)
        assertNotNull(u2)
        assertTrue(u2!!.words.any { it.english == "compass" })
        assertTrue(u2.words.any { it.english == "Turkish" })

        val u7 = CurriculumRepository.getUnit(4, 7)
        assertNotNull(u7)
        assertTrue(u7!!.words.any { it.english == "doctor" })
        assertTrue(u7.words.any { it.english == "fireman" })

        val u10 = CurriculumRepository.getUnit(4, 10)
        assertNotNull(u10)
        assertTrue(u10!!.words.any { it.english == "Yummy!" })
        assertTrue(u10.words.any { it.english == "pizza" })
    }

    @Test
    fun testActivityGeneratorsForGrade3And4() {
        val unit4 = CurriculumRepository.getUnit(4, 1)!!
        
        // 1. Vocab Quiz: exactly 20 questions
        val quiz = ActivityDataRepository.getQuizQuestions(unit4)
        assertEquals(20, quiz.size)
        assertEquals(4, quiz.first().options.size)

        // 2. Match Pairs (Split 6 pairs per round)
        val roundData = ActivityDataRepository.getSplitMatchPairs(unit4, count = 6, round = 1)
        assertEquals(6, roundData.turkishItems.size)
        assertEquals(6, roundData.englishItems.size)

        // 3. Picture Word Matching (2 rounds, 6 items each = 12 items)
        val pwRounds = ActivityDataRepository.getPictureWordRounds(unit4)
        assertEquals(2, pwRounds.size)
        pwRounds.forEach { r ->
            assertEquals(6, r.pictureItems.size)
            assertEquals(6, r.wordOptions.size)
        }

        // 4. Odd One Out: 10 questions with valid outlier
        val oddExercises = ActivityDataRepository.getOddOneOutExercises(unit4)
        assertEquals(10, oddExercises.size)
        oddExercises.forEach {
            assertTrue(it.oddWordIndex in 0 until it.words.size)
        }

        // 5. Inline Chooser: 10 items, natural sentences
        val inlineItems = ActivityDataRepository.getInlineChoiceItems(unit4)
        assertEquals(10, inlineItems.size)
        inlineItems.forEach { item ->
            assertFalse(item.prefix.contains("in our English lesson"))
            assertFalse(item.suffix.contains("in our English lesson"))
        }

        // 6. Blank Fill: 6 items, valid sentences
        val (wordBank, sentences) = ActivityDataRepository.getBlankFillExercise(unit4)
        assertEquals(6, wordBank.size)
        assertEquals(6, sentences.size)
        sentences.forEach { s ->
            assertFalse(s.beforeBlank.contains("in our English lesson"))
            assertFalse(s.afterBlank.contains("in our English lesson"))
            // Ensure no absurd desktop animal/vehicle frames
            assertFalse(s.afterBlank.contains("on your desk") && s.correctAnswer in listOf("kangaroo", "train", "ambulance", "hospital", "Friday"))
        }
    }

    @Test
    fun testLogicalSentenceGenerationForDiverseWords() {
        val testWords = listOf(
            com.example.data.model.VocabWord("kangaroo", "kanguru", "n"),
            com.example.data.model.VocabWord("Friday", "Cuma", "n"),
            com.example.data.model.VocabWord("ambulance", "ambulans", "n"),
            com.example.data.model.VocabWord("Maths", "Matematik", "n"),
            com.example.data.model.VocabWord("pizza", "pizza", "n"),
            com.example.data.model.VocabWord("honest", "dürüst", "adj"),
            com.example.data.model.VocabWord("tell the truth", "doğruyu söylemek", "phr")
        )

        testWords.forEach { word ->
            val sentence = ActivityDataRepository.getPedagogicalSentence(word)
            val full = "${sentence.first} ${word.english} ${sentence.second}".trim()
            assertTrue(full.isNotBlank())
            assertFalse(full.contains("on your desk") && word.english in listOf("kangaroo", "ambulance", "Friday"))
        }
    }

    @Test
    fun testOddOneOutUsesUnitWords() {
        val grade8Unit1 = CurriculumRepository.getUnit(8, 1, 1)!!
        val oddExercises = ActivityDataRepository.getOddOneOutExercises(grade8Unit1)
        assertEquals(10, oddExercises.size)

        // Verify that questions feature unit words and have non-empty educational explanations
        oddExercises.forEach { ex ->
            assertEquals(4, ex.words.size)
            assertTrue(ex.oddWordIndex in 0..3)
            assertTrue(ex.explanation.isNotBlank())
        }
    }

    @Test
    fun testGrade8Unit2OddOneOutSemanticIntegrity() {
        val grade8Unit2 = CurriculumRepository.getUnit(8, 2, 1)!!
        assertEquals("Teen Life", grade8Unit2.title)

        val oddExercises = ActivityDataRepository.getOddOneOutExercises(grade8Unit2)
        assertEquals(10, oddExercises.size)

        oddExercises.forEach { ex ->
            assertEquals(4, ex.words.size)
            val oddWord = ex.words[ex.oddWordIndex]
            val trioWords = ex.words.filterIndexed { index, _ -> index != ex.oddWordIndex }

            // Ensure no duplicate words in any question
            assertEquals(4, ex.words.distinct().size)

            // Verify explanation placeholders
            assertTrue(ex.explanation.contains(oddWord))
            trioWords.forEach { w ->
                assertTrue(ex.explanation.contains(w))
            }

            // Ensure NO semantic misattribution errors
            assertFalse(ex.explanation.contains("can't stand") && ex.explanation.contains("evcil veya çiftlik hayvanı"))
            assertFalse(ex.explanation.contains("be fond of") && ex.explanation.contains("evcil veya çiftlik hayvanı"))
            assertFalse(ex.explanation.contains("unbearable") && ex.explanation.contains("evcil veya çiftlik hayvanı"))
            assertFalse(ex.explanation.contains("casual") && ex.explanation.contains("evcil veya çiftlik hayvanı"))
            assertFalse((ex.explanation.contains("tree") || ex.explanation.contains("equipment")) && ex.explanation.contains("duygu / ruh hali"))
        }
    }

    @Test
    fun testExtracurricularCurriculumLevelsAndTopics() {
        val levels = com.example.data.repository.ExtracurricularCurriculum.levels
        assertEquals(7, levels.size)
        assertEquals(8, levels[0].topicsCount)  // Level 1: 1-8
        assertEquals(10, levels[1].topicsCount) // Level 2: 9-18
        assertEquals(9, levels[2].topicsCount)  // Level 3: 19-27
        assertEquals(8, levels[3].topicsCount)  // Level 4: 28-35
        assertEquals(8, levels[4].topicsCount)  // Level 5: 36-43
        assertEquals(8, levels[5].topicsCount)  // Level 9: 1-8
        assertEquals(2, levels[6].topicsCount) // Level 10: 2 units (YKS Çıkmış Sorular & Özgün Denemeler)

        val allUnits = com.example.data.repository.ExtracurricularCurriculum.allUnits
        assertEquals(53, allUnits.size)

        // Verify Level 1 topics (1-8)
        assertEquals("1. Colours & Numbers (1-20)", allUnits[0].title)
        assertEquals("8. Feelings & Emotions (Basic: happy, sad, angry...)", allUnits[7].title)

        // Verify Level 2 topics (9-18)
        assertEquals("9. Days, Months, Seasons & The Dates", allUnits[8].title)
        assertEquals("18. Hobbies & Free Time Activities", allUnits[17].title)

        // Verify Level 3 topics (19-27)
        assertEquals("19. Daily Routines", allUnits[18].title)
        assertEquals("27. Parties & Celebrations", allUnits[26].title)

        // Verify Level 4 topics (28-35)
        assertEquals("28. Countries, Nationalities & Languages", allUnits[27].title)
        assertEquals("35. Science, Space & Inventions", allUnits[34].title)

        // Verify Level 5 topics (36-43)
        assertEquals("36. Daily Actions & Continuous Verbs", allUnits[35].title)
        assertEquals("43. Capstone Mastery & Level 5 Tests", allUnits[42].title)

        // Verify Level 9 topics (44-51 in allUnits)
        assertEquals("Theme 1: Recreation and Fun", allUnits[43].title)
        assertEquals("Theme 8: Science and Innovation", allUnits[50].title)

        // Verify Level 10 units
        assertEquals("YKS Çıkmış Sorular", allUnits[51].title)
        assertEquals("Özgün Sınav Denemeleri", allUnits[52].title)
    }

    @Test
    fun testOddOneOutLowerGradesNeverContainUpperGradeWords() {
        val upperGradeBannedWords = setOf(
            "snob", "unbearable", "heavy metal", "reggae", "pitch a tent", "sleeping bag",
            "avalanche", "landslide", "magnitude", "casualty", "obligation", "responsibility",
            "satellite", "orbit", "telescope", "search engine", "tactful", "arrogant",
            "can't stand", "be fond of", "paragliding", "skydiving", "caving"
        )

        // Check Grade 2 Units 1, 2, 5
        val g2u1 = CurriculumRepository.getUnit(2, 1)!!
        val g2u2 = CurriculumRepository.getUnit(2, 2)!!
        val g3u1 = CurriculumRepository.getUnit(3, 1)!!
        val g4u1 = CurriculumRepository.getUnit(4, 1)!!

        listOf(g2u1, g2u2, g3u1, g4u1).forEach { unit ->
            val exercises = ActivityDataRepository.getOddOneOutExercises(unit)
            assertTrue("Unit ${unit.id} should generate odd one out exercises", exercises.isNotEmpty())
            exercises.forEach { ex ->
                ex.words.forEach { word ->
                    assertFalse(
                        "Lower grade ${unit.grade} unit ${unit.id} must NEVER contain advanced word '$word'",
                        upperGradeBannedWords.contains(word.lowercase().trim())
                    )
                }
            }
        }
    }

    @Test
    fun testExtracurricularTestsRepositoryLevels123() {
        val l1Tests = com.example.data.repository.ExtracurricularTestsRepository.level1Tests
        val l2Tests = com.example.data.repository.ExtracurricularTestsRepository.level2Tests
        val l3Tests = com.example.data.repository.ExtracurricularTestsRepository.level3Tests

        assertEquals(3, l1Tests.size)
        assertEquals(3, l2Tests.size)
        assertEquals(3, l3Tests.size)

        // 30 questions per level (3 x 10)
        assertEquals(30, l1Tests.sumOf { it.questions.size })
        assertEquals(30, l2Tests.sumOf { it.questions.size })
        assertEquals(30, l3Tests.sumOf { it.questions.size })

        // Check Level 1 (Sentence completion)
        val l1Q1 = l1Tests[0].questions[0]
        assertTrue(l1Q1.questionText.contains("Blue is a"))
        assertEquals("C", l1Q1.correctOption)

        // Check Level 2 (Word definitions)
        val l2Q1 = l2Tests[0].questions[0]
        assertEquals("1) APPLE", l2Q1.questionText)
        assertEquals("A", l2Q1.correctOption)
        assertEquals("a type of fruit", l2Q1.optionA)

        // Check Level 3 (Antonyms)
        val l3Q1 = l3Tests[0].questions[0]
        assertEquals("1. UP", l3Q1.questionText)
        assertEquals("A", l3Q1.correctOption)
        assertEquals("down", l3Q1.optionA)

        // Check Level 5 (12 Tests, 120 Questions)
        val l5Tests = com.example.data.repository.ExtracurricularTestsRepository.level5Tests
        assertEquals(12, l5Tests.size)
        assertEquals(120, l5Tests.sumOf { it.questions.size })

        // Check Test 1 (HAPPY)
        val t1q1 = l5Tests[0].questions[0]
        assertEquals("1. HAPPY", t1q1.questionText)
        assertEquals("B", t1q1.correctOption)
        assertEquals("sad", t1q1.optionB)

        // Check Test 6 (James cooking dinner)
        val t6q1 = l5Tests[5].questions[0]
        assertTrue(t6q1.questionText.contains("James"))
        assertEquals("B", t6q1.correctOption)
        assertEquals("is cooking", t6q1.optionB)

        // Check Test 9 (Esteban went)
        val t9q1 = l5Tests[8].questions[0]
        assertTrue(t9q1.questionText.contains("Esteban"))
        assertEquals("A", t9q1.correctOption)
        assertEquals("went", t9q1.optionA)
    }

    @Test
    fun testYksPastExamQuestionsArchitectureAndBatch1() {
        // 1. Total tests must be strictly 70
        val allTests = com.example.data.repository.YksPastExamsRepository.allTests
        assertEquals(70, allTests.size)

        // 2. Each test must strictly contain exactly 10 questions (70 x 10 = 700 questions total)
        allTests.forEach { test ->
            assertEquals("Test ${test.testNumber} must strictly contain 10 questions", 10, test.questions.size)
        }
        assertEquals(700, allTests.sumOf { it.questions.size })

        // 3. Verify Batch 1: Test 1 (Questions 1 - 10)
        val test1 = allTests[0]
        assertEquals("Test 1: 2018-2019 YDT Sözcük Bilgisi", test1.title)
        assertEquals("E", test1.questions[0].correctOption) // Q1: conditions
        assertEquals("conditions", test1.questions[0].optionE)
        assertTrue(test1.questions[0].questionText.contains("United Nations Peacekeeping"))

        assertEquals("A", test1.questions[1].correctOption) // Q2: crucial
        assertEquals("crucial", test1.questions[1].optionA)

        assertEquals("C", test1.questions[2].correctOption) // Q3: exactly
        assertEquals("exactly", test1.questions[2].optionC)

        assertEquals("B", test1.questions[3].correctOption) // Q4: occupy
        assertEquals("occupy", test1.questions[3].optionB)

        assertEquals("A", test1.questions[4].correctOption) // Q5: set up
        assertEquals("set up", test1.questions[4].optionA)

        assertEquals("D", test1.questions[5].correctOption) // Q6: demand
        assertEquals("demand", test1.questions[5].optionD)

        assertEquals("C", test1.questions[6].correctOption) // Q7: damaging
        assertEquals("damaging", test1.questions[6].optionC)

        assertEquals("B", test1.questions[7].correctOption) // Q8: significantly
        assertEquals("significantly", test1.questions[7].optionB)

        assertEquals("E", test1.questions[8].correctOption) // Q9: provides
        assertEquals("provides", test1.questions[8].optionE)

        assertEquals("B", test1.questions[9].correctOption) // Q10: derives from
        assertEquals("derives from", test1.questions[9].optionB)

        // 4. Verify Batch 1: Test 2 (Questions 11 - 20)
        val test2 = allTests[1]
        assertEquals("Test 2: 2020-2021 YDT Sözcük Bilgisi", test2.title)
        assertEquals("B", test2.questions[0].correctOption) // Q11: assumptions
        assertEquals("D", test2.questions[1].correctOption) // Q12: independent
        assertEquals("A", test2.questions[2].correctOption) // Q13: Initially
        assertEquals("A", test2.questions[3].correctOption) // Q14: enhance
        assertEquals("C", test2.questions[4].correctOption) // Q15: account for
        assertEquals("A", test2.questions[5].correctOption) // Q16: capability
        assertEquals("D", test2.questions[6].correctOption) // Q17: disastrous
        assertEquals("B", test2.questions[7].correctOption) // Q18: decisively
        assertEquals("E", test2.questions[8].correctOption) // Q19: encompasses
        assertEquals("A", test2.questions[9].correctOption) // Q20: brings about

        // 5. Verify Batch 1: Test 3 (Questions 21 - 30)
        val test3 = allTests[2]
        assertEquals("Test 3: 2022-2023 YDT Sözcük Bilgisi", test3.title)
        assertEquals("B", test3.questions[0].correctOption) // Q21: predictions
        assertEquals("B", test3.questions[1].correctOption) // Q22: abundant
        assertEquals("B", test3.questions[2].correctOption) // Q23: primarily
        assertEquals("B", test3.questions[3].correctOption) // Q24: progresses
        assertEquals("A", test3.questions[4].correctOption) // Q25: resulted in
        assertEquals("A", test3.questions[5].correctOption) // Q26: extinction
        assertEquals("D", test3.questions[6].correctOption) // Q27: visible
        assertEquals("C", test3.questions[7].correctOption) // Q28: widely
        assertEquals("A", test3.questions[8].correctOption) // Q29: overlooked
        assertEquals("A", test3.questions[9].correctOption) // Q30: break down

        // 6. Verify Units placement under Grade 12 & Level 10
        val g12Book1Units = CurriculumRepository.getUnitsForGrade(12, book = 1)
        assertEquals(10, g12Book1Units.size)
        val g12Units = CurriculumRepository.getUnitsForGrade(12, book = 2)
        assertEquals(2, g12Units.size)
        val yksUnit = g12Units.find { it.id == "g12_yks_past" }
        assertNotNull(yksUnit)
        assertEquals("YKS Çıkmış Sorular", yksUnit?.title)
        assertEquals(70, com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(yksUnit!!).size)

        val l10Units = CurriculumRepository.getUnitsForGrade(110)
        assertEquals(2, l10Units.size)
        assertEquals("YKS Çıkmış Sorular", l10Units[0].title)
        assertEquals("lvl10_yks_past", l10Units[0].id)
        assertEquals(70, com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(l10Units[0]).size)

        // 7. Verify Batch 12: Test 36 (Questions 110 - 119)
        val test36 = allTests[35]
        assertEquals(36, test36.testNumber)
        assertEquals("Test 36: 2025 YDT Paragraf IX", test36.title)
        assertEquals(10, test36.questions.size)
        assertEquals("B", test36.questions[0].correctOption) // Q110: fundamental to learning process
        assertEquals("E", test36.questions[1].correctOption) // Q111: contrasting concepts
        assertEquals("D", test36.questions[2].correctOption) // Q112: overcome temptation
        assertEquals("E", test36.questions[3].correctOption) // Q113: more effective than "I can't"
        assertEquals("B", test36.questions[4].correctOption) // Q114: evokes feeling of incapability
        assertEquals("B", test36.questions[5].correctOption) // Q115: healthier due to supposed purity
        assertEquals("C", test36.questions[6].correctOption) // Q116: safer than natural foods thanks to biotechnology
        assertEquals("E", test36.questions[7].correctOption) // Q117: main idea of natural vs processed
        assertEquals("B", test36.questions[8].correctOption) // Q118: Yamaguchi captivity emphasis
        assertEquals("C", test36.questions[9].correctOption) // Q119: conventional methods failed
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(36))

        // Verify Test 37 (2025-2026 YDT Paragraf X)
        val test37 = allTests.find { it.testNumber == 37 }!!
        assertEquals(10, test37.questions.size)
        assertEquals("B", test37.questions[0].correctOption) // Q118: places special emphasis on captivity
        assertEquals("A", test37.questions[1].correctOption) // Q119: pay tribute to masters disputed credibility
        assertEquals("C", test37.questions[2].correctOption) // Q120: factors contributing to reputation
        assertEquals("C", test37.questions[3].correctOption) // Q121: untested interventions potential for harm
        assertEquals("B", test37.questions[4].correctOption) // Q122: routine science slow and cautious
        assertEquals("D", test37.questions[5].correctOption) // Q123: pace beyond speed of knowledge gained
        assertEquals("A", test37.questions[6].correctOption) // Q124: all necessary preparations being made
        assertEquals("A", test37.questions[7].correctOption) // Q125: better ways like housing reconstruction
        assertEquals("A", test37.questions[8].correctOption) // Q126: both concerns and optimism
        assertEquals("C", test37.questions[9].correctOption) // Q127: amuses and informs rather than purely didactic
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(37))

        // Verify Test 38 (2026-YDT Paragraf & Diyalog I)
        val test38 = allTests.find { it.testNumber == 38 }!!
        assertEquals(10, test38.questions.size)
        assertEquals("C", test38.questions[0].correctOption) // Q127: amuses and informs
        assertEquals("C", test38.questions[1].correctOption) // Q128: supposing children have intelligence
        assertEquals("B", test38.questions[2].correctOption) // Q129: historical development
        assertEquals("B", test38.questions[3].correctOption) // Q130: academic integrity and limits
        assertEquals("A", test38.questions[4].correctOption) // Q131: cannot substitute performance
        assertEquals("C", test38.questions[5].correctOption) // Q132: easy way to complete tasks
        assertEquals("B", test38.questions[6].correctOption) // Q133: unable to identify underlying causes
        assertEquals("C", test38.questions[7].correctOption) // Q134: opposition due to privacy concerns
        assertEquals("C", test38.questions[8].correctOption) // Q135: Advent of Flight Data Recorder
        assertEquals("D", test38.questions[9].correctOption) // Q136: can't we cite every source online
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(38))

        // Verify Test 39 (2018-2019 YDT Diyalog Tamamlama I)
        val test39 = allTests.find { it.testNumber == 39 }!!
        assertEquals(10, test39.questions.size)
        assertEquals("D", test39.questions[0].correctOption) // Q2: Galileo why writers still mention him
        assertEquals("C", test39.questions[1].correctOption) // Q3: how antimicrobial resistance affects food
        assertEquals("E", test39.questions[2].correctOption) // Q4: closed account more important stuff
        assertEquals("D", test39.questions[3].correctOption) // Q5: first time running for a while
        assertEquals("A", test39.questions[4].correctOption) // Q6: Beckham career clubs guess
        assertEquals("B", test39.questions[5].correctOption) // Q7: what kind of info through Wifi
        assertEquals("B", test39.questions[6].correctOption) // Q8: will scientists find another planet
        assertEquals("B", test39.questions[7].correctOption) // Q9: why book is called so (Return of Sherlock)
        assertEquals("C", test39.questions[8].correctOption) // Q10: meditation no equipment needed
        assertEquals("C", test39.questions[9].correctOption) // Q11: outdoors where to start suggestion
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(39))

        // Verify Test 40 (2020-2022 YDT Diyalog Tamamlama II)
        val test40 = allTests.find { it.testNumber == 40 }!!
        assertEquals(10, test40.questions.size)
        assertEquals("E", test40.questions[0].correctOption) // Q12: Roman & Greek architecture
        assertEquals("E", test40.questions[1].correctOption) // Q13: book habit whenever I start I quit
        assertEquals("A", test40.questions[2].correctOption) // Q14: consulted professional before
        assertEquals("D", test40.questions[3].correctOption) // Q15: technical improvements for drone delivery
        assertEquals("D", test40.questions[4].correctOption) // Q16: animals predict disasters Etna evidence
        assertEquals("B", test40.questions[5].correctOption) // Q17: free activities in student paper
        assertEquals("B", test40.questions[6].correctOption) // Q18: AR detective movie
        assertEquals("D", test40.questions[7].correctOption) // Q19: travel planning mood boost
        assertEquals("B", test40.questions[8].correctOption) // Q20: ocean floor microbes study intention
        assertEquals("C", test40.questions[9].correctOption) // Q21: babysitter trial sit
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(40))

        // Verify Test 41 (2022-2024 YDT Diyalog Tamamlama III)
        val test41 = allTests.find { it.testNumber == 41 }!!
        assertEquals(10, test41.questions.size)
        assertEquals("D", test41.questions[0].correctOption) // Q22: circadian rhythm meaning
        assertEquals("C", test41.questions[1].correctOption) // Q23: electric cars benefits and downsides
        assertEquals("A", test41.questions[2].correctOption) // Q24: Egyptian tombs daily life scenes
        assertEquals("E", test41.questions[3].correctOption) // Q25: effective solution to child miners
        assertEquals("C", test41.questions[4].correctOption) // Q26: blame myself not outside factors
        assertEquals("D", test41.questions[5].correctOption) // Q27: MIT lies spread by popular users
        assertEquals("B", test41.questions[6].correctOption) // Q28: RAM vs ROM difference
        assertEquals("A", test41.questions[7].correctOption) // Q29: Yuncheng salt lake bright colors
        assertEquals("D", test41.questions[8].correctOption) // Q30: empty stomachs grocery shopping
        assertEquals("C", test41.questions[9].correctOption) // Q31: sister health psychological burdens
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(41))

        // Verify Test 42 (2024-2026 YDT Diyalog Tamamlama IV)
        val test42 = allTests.find { it.testNumber == 42 }!!
        assertEquals(10, test42.questions.size)
        assertEquals("E", test42.questions[0].correctOption) // Q32: bedroom light not as innocent
        assertEquals("C", test42.questions[1].correctOption) // Q33: bats communication striking findings
        assertEquals("C", test42.questions[2].correctOption) // Q34: ants scent trails
        assertEquals("B", test42.questions[3].correctOption) // Q35: microscopy challenges facing now
        assertEquals("C", test42.questions[4].correctOption) // Q36: UK carbon footprint labelling address concerns
        assertEquals("E", test42.questions[5].correctOption) // Q37: pyramids not only achievement of Egyptians
        assertEquals("A", test42.questions[6].correctOption) // Q38: lies when truth obstacles personal ambitions
        assertEquals("C", test42.questions[7].correctOption) // Q39: classic novels sharp class distinctions
        assertEquals("C", test42.questions[8].correctOption) // Q40: geometry in primary beyond simple 2D shapes
        assertEquals("A", test42.questions[9].correctOption) // Q41: scary hour energy planning
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(42))

        // Verify Test 43 (2026 Diyalog V & 2018-2019 Restatement I)
        val test43 = allTests.find { it.testNumber == 43 }!!
        assertEquals(10, test43.questions.size)
        assertEquals("A", test43.questions[0].correctOption) // Q42: foxes diet adaptability
        assertEquals("E", test43.questions[1].correctOption) // Q43: online courses self-discipline
        assertEquals("B", test43.questions[2].correctOption) // Q44: bulls attack regardless of colours
        assertEquals("A", test43.questions[3].correctOption) // Q45: overly optimistic balance
        assertEquals("C", test43.questions[4].correctOption) // R1: eating healthily nutrients and trends
        assertEquals("B", test43.questions[5].correctOption) // R2: Salvador carnival largest street party
        assertEquals("A", test43.questions[6].correctOption) // R3: word fossil dug up erosion
        assertEquals("B", test43.questions[7].correctOption) // R4: tourists increasing activities varied
        assertEquals("A", test43.questions[8].correctOption) // R5: childhood growth slower than infancy
        assertEquals("A", test43.questions[9].correctOption) // R6: classical music bedtime sleep better
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(43))

        // Verify Test 44 (2019-2021 YDT Restatement II)
        val test44 = allTests.find { it.testNumber == 44 }!!
        assertEquals(10, test44.questions.size)
        assertEquals("C", test44.questions[0].correctOption) // R7: Chinese dynasties elements preserved
        assertEquals("E", test44.questions[1].correctOption) // R8: underwater archaeology without damage
        assertEquals("A", test44.questions[2].correctOption) // R9: mutual understanding effective communication
        assertEquals("D", test44.questions[3].correctOption) // R10: reusing car parts without wasting
        assertEquals("C", test44.questions[4].correctOption) // R11: Costa Rica diverse geography biodiversity
        assertEquals("B", test44.questions[5].correctOption) // R12: spoken language not only means body language
        assertEquals("A", test44.questions[6].correctOption) // R13: railroad direct permanent impact
        assertEquals("D", test44.questions[7].correctOption) // R14: culture cannot be separated from language
        assertEquals("D", test44.questions[8].correctOption) // R15: industrialised countries greenhouse gases
        assertEquals("E", test44.questions[9].correctOption) // R16: warm-blooded mammals body temperature
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(44))

        // Verify Test 45 (2021-2023 YDT Restatement III)
        val test45 = allTests.find { it.testNumber == 45 }!!
        assertEquals(10, test45.questions.size)
        assertEquals("E", test45.questions[0].correctOption) // Q17: factory farming causes more harm
        assertEquals("D", test45.questions[1].correctOption) // Q18: 17th century gases thought to be just air
        assertEquals("A", test45.questions[2].correctOption) // Q19: industrial productivity vs agricultural
        assertEquals("B", test45.questions[3].correctOption) // Q20: legal protection wild animals in danger
        assertEquals("C", test45.questions[4].correctOption) // Q21: Great Pyramid Giza skilled workers not slaves
        assertEquals("B", test45.questions[5].correctOption) // Q22: diets culture environment and personal experiences
        assertEquals("A", test45.questions[6].correctOption) // Q23: healthcare budget shortages
        assertEquals("B", test45.questions[7].correctOption) // Q24: NASA Moon returns lunar scientists insights
        assertEquals("C", test45.questions[8].correctOption) // Q25: cognitive behavioural therapy research
        assertEquals("B", test45.questions[9].correctOption) // Q26: Sahara fish remains 10,000 years ago
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(45))

        // Verify Test 46 (2023-2025 YDT Restatement IV)
        val test46 = allTests.find { it.testNumber == 46 }!!
        assertEquals(10, test46.questions.size)
        assertEquals("A", test46.questions[0].correctOption) // Q27: Isaac Newton degree and Cambridge plague
        assertEquals("D", test46.questions[1].correctOption) // Q28: population growth and larger machines impact
        assertEquals("E", test46.questions[2].correctOption) // Q29: clouds vary but one of ten basic types
        assertEquals("D", test46.questions[3].correctOption) // Q30: Rome military power collapse to invaders
        assertEquals("B", test46.questions[4].correctOption) // Q31: chemistry technological advances in 19th c.
        assertEquals("B", test46.questions[5].correctOption) // Q32: climate change and floods uncertainty
        assertEquals("B", test46.questions[6].correctOption) // Q33: elephants rolling in mud sun protection
        assertEquals("C", test46.questions[7].correctOption) // Q34: assessing student achievement
        assertEquals("B", test46.questions[8].correctOption) // Q35: hallucinations not triggered by external world
        assertEquals("D", test46.questions[9].correctOption) // Q36: language learners grammar and conveying meaning
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(46))

        // Verify Test 47 (2025-2026 Restatement V & 2018 Durum I)
        val test47 = allTests.find { it.testNumber == 47 }!!
        assertEquals(10, test47.questions.size)
        assertEquals("C", test47.questions[0].correctOption) // Q37: dry climates water scarcity vs early civilisations
        assertEquals("B", test47.questions[1].correctOption) // Q38: Assyrians military supremacy & science
        assertEquals("B", test47.questions[2].correctOption) // Q39: eating fatty foods weight loss opposite effect
        assertEquals("A", test47.questions[3].correctOption) // Q40: Antarctica oceans freezing cold hidden world
        assertEquals("B", test47.questions[4].correctOption) // Q41: satellite data methane emissions underreporting
        assertEquals("B", test47.questions[5].correctOption) // Q42: dinosaurs asteroid strike vs population decline
        assertEquals("B", test47.questions[6].correctOption) // Q43: adolescent insufficient sleep limited research
        assertEquals("B", test47.questions[7].correctOption) // Q44: copyright law revisions falling short
        assertEquals("A", test47.questions[8].correctOption) // Q45: camouflage vs dazzle patterns
        assertEquals("B", test47.questions[9].correctOption) // Q1: friend arrives late traffic criticize
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(47))

        // Verify Test 48 (2018-2020 YDT Durum / Situation II)
        val test48 = allTests.find { it.testNumber == 48 }!!
        assertEquals(10, test48.questions.size)
        assertEquals("C", test48.questions[0].correctOption) // Q2: meal dissatisfied disagree politely
        assertEquals("D", test48.questions[1].correctOption) // Q3: friend's mother surgery empathise console
        assertEquals("B", test48.questions[2].correctOption) // Q4: forgot birthday sincere apology dinner
        assertEquals("C", test48.questions[3].correctOption) // Q5: lied about sick mother apologise played games
        assertEquals("B", test48.questions[4].correctOption) // Q6: concert vs grandma shopping decline tactfully
        assertEquals("C", test48.questions[5].correctOption) // Q7: friend marathon doubts after illness encourage
        assertEquals("C", test48.questions[6].correctOption) // Q8: project check lack time without offending
        assertEquals("E", test48.questions[7].correctOption) // Q9: bump woman groceries feel terrible help
        assertEquals("C", test48.questions[8].correctOption) // Q10: overcharged credit card restaurant call ask politely
        assertEquals("D", test48.questions[9].correctOption) // Q11: son camping with bad influence Jason refuse firmly
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(48))

        // Verify Test 49 (2020-2022 YDT Durum / Situation III)
        val test49 = allTests.find { it.testNumber == 49 }!!
        assertEquals(10, test49.questions.size)
        assertEquals("B", test49.questions[0].correctOption) // Q12: upstairs party loud 1 a.m. exam call cops
        assertEquals("A", test49.questions[1].correctOption) // Q13: painting exhibition best friend disappointment
        assertEquals("C", test49.questions[2].correctOption) // Q14: job interview late friend car ride accept
        assertEquals("D", test49.questions[3].correctOption) // Q15: borrowed money long ago expenses polite reminder
        assertEquals("B", test49.questions[4].correctOption) // Q16: parking space assigned manager furious
        assertEquals("D", test49.questions[5].correctOption) // Q17: daughter first day school encourage socialise
        assertEquals("B", test49.questions[6].correctOption) // Q18: assignment extension ill weekend respond politely
        assertEquals("A", test49.questions[7].correctOption) // Q19: brother new mobile strict budget decline
        assertEquals("A", test49.questions[8].correctOption) // Q20: friend painting confident make fun of her
        assertEquals("D", test49.questions[9].correctOption) // Q21: hike in wild animals area warning
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(49))

        // Verify Test 50 (2022-2023 YDT Durum / Situation IV)
        val test50 = allTests.find { it.testNumber == 50 }!!
        assertEquals(10, test50.questions.size)
        assertEquals("A", test50.questions[0].correctOption) // Q22: prom dress ugly tell truth without offending
        assertEquals("E", test50.questions[1].correctOption) // Q23: attic old book friend apologise
        assertEquals("A", test50.questions[2].correctOption) // Q24: worker continuously late terminate position
        assertEquals("A", test50.questions[3].correctOption) // Q25: laptop battery defect polite refund
        assertEquals("C", test50.questions[4].correctOption) // Q26: reunion shoes heels too high suggest politely
        assertEquals("A", test50.questions[5].correctOption) // Q27: forgot birthday appropriate apology
        assertEquals("E", test50.questions[6].correctOption) // Q28: lazy project mate serious final warning
        assertEquals("B", test50.questions[7].correctOption) // Q29: daughter full-time vlogging balance education
        assertEquals("A", test50.questions[8].correctOption) // Q30: Spanish friend exact pronunciation polite
        assertEquals("B", test50.questions[9].correctOption) // Q31: colleague uncomfortable assignment comfort avoid doing
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(50))

        // Verify Test 51 (2024-2026 YDT Durum / Situation V)
        val test51 = allTests.find { it.testNumber == 51 }!!
        assertEquals(10, test51.questions.size)
        assertEquals("A", test51.questions[0].correctOption) // Q32: costume party suit host tell in advance
        assertEquals("C", test51.questions[1].correctOption) // Q33: strict diet fruit veg balanced diet warning
        assertEquals("C", test51.questions[2].correctOption) // Q34: yoga invitation class solution
        assertEquals("A", test51.questions[3].correctOption) // Q35: print books imagination creativity
        assertEquals("B", test51.questions[4].correctOption) // Q36: risky venture stable job caution warning
        assertEquals("B", test51.questions[5].correctOption) // Q37: teammate late timeline frustration without offending
        assertEquals("D", test51.questions[6].correctOption) // Q38: scholarship abroad support and encourage
        assertEquals("B", test51.questions[7].correctOption) // Q39: reading club member break suggestion
        assertEquals("C", test51.questions[8].correctOption) // Q40: art class leave work early boss sarcastic
        assertEquals("C", test51.questions[9].correctOption) // Q41: sightseeing taxi traffic sarcastic record
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(51))

        // Verify Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)
        val test52 = allTests.find { it.testNumber == 52 }!!
        assertEquals(10, test52.questions.size)
        assertEquals("D", test52.questions[0].correctOption) // Q42: e-sports dropout mechanical engineering hobby
        assertEquals("D", test52.questions[1].correctOption) // Q43: promotion extra responsibilities reassurance
        assertEquals("B", test52.questions[2].correctOption) // Q44: hiring emotional intelligence productivity
        assertEquals("A", test52.questions[3].correctOption) // Q45: group project birthday party balance tactful
        assertEquals("A", test52.questions[4].correctOption) // P1: stress disorders women vs men biology role
        assertEquals("D", test52.questions[5].correctOption) // P2: Africa borders straight lines splitting tribes
        assertEquals("B", test52.questions[6].correctOption) // P3: coffee cherries fruit cultivation
        assertEquals("B", test52.questions[7].correctOption) // P4: Zika virus US soil Hawaii brain damage
        assertEquals("E", test52.questions[8].correctOption) // P5: farming irrigation creating best conditions
        assertEquals("A", test52.questions[9].correctOption) // P6: Osaka robot pretending to listen pointless but subtle
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(52))

        // Verify Test 53 (2019-2021 YDT Paragraf Tamamlama II)
        val test53 = allTests.find { it.testNumber == 53 }!!
        assertEquals(10, test53.questions.size)
        assertEquals("B", test53.questions[0].correctOption) // P7: forests cut down deforestation emissions
        assertEquals("B", test53.questions[1].correctOption) // P8: children furniture status in society
        assertEquals("D", test53.questions[2].correctOption) // P9: ice age hunter-gatherers seasonal foods
        assertEquals("D", test53.questions[3].correctOption) // P10: caffeine addictive substance characteristics
        assertEquals("A", test53.questions[4].correctOption) // P11: sociology vast range of topics
        assertEquals("B", test53.questions[5].correctOption) // P12: microwave ovens heating water in food
        assertEquals("C", test53.questions[6].correctOption) // P13: soil bacteria map expected diversity
        assertEquals("C", test53.questions[7].correctOption) // P14: carbon cycle in balance pump vs suck out
        assertEquals("C", test53.questions[8].correctOption) // P15: Renaissance inventions fruitful periods
        assertEquals("E", test53.questions[9].correctOption) // P16: Aral Sea shrinkage lack of rainfall
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(53))

        // Verify Test 54 (2021-2022 YDT Paragraf Tamamlama III)
        val test54 = allTests.find { it.testNumber == 54 }!!
        assertEquals(10, test54.questions.size)
        assertEquals("A", test54.questions[0].correctOption) // P17: dancing styles different effects
        assertEquals("D", test54.questions[1].correctOption) // P18: technology everyday life assistance
        assertEquals("C", test54.questions[2].correctOption) // P19: borders on friendly terms lines on map
        assertEquals("A", test54.questions[3].correctOption) // P20: dogs autistic children child old enough
        assertEquals("B", test54.questions[4].correctOption) // P21: thunderstorm unstable atmosphere
        assertEquals("E", test54.questions[5].correctOption) // P22: Korea new player global economy
        assertEquals("A", test54.questions[6].correctOption) // P23: history different ideas same events
        assertEquals("D", test54.questions[7].correctOption) // P24: human environment pluses and minuses
        assertEquals("C", test54.questions[8].correctOption) // P25: bronze alloy does not wear away easily
        assertEquals("B", test54.questions[9].correctOption) // P26: merchandising film and media types
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(54))

        // Verify Test 55 (2023-2025 YDT Paragraf Tamamlama IV)
        val test55 = allTests.find { it.testNumber == 55 }!!
        assertEquals(10, test55.questions.size)
        assertEquals("B", test55.questions[0].correctOption) // P27: adolescence appearance embarrassment
        assertEquals("C", test55.questions[1].correctOption) // P28: acne extra oil dead skin cells clog pores
        assertEquals("A", test55.questions[2].correctOption) // P29: African music invaders introduced instruments
        assertEquals("A", test55.questions[3].correctOption) // P30: psychology predicting behaviour depression varies
        assertEquals("D", test55.questions[4].correctOption) // P31: television reading skills antisocial worries
        assertEquals("C", test55.questions[5].correctOption) // P32: water transporting molecules inside cells
        assertEquals("A", test55.questions[6].correctOption) // P33: tribes language vs geography as determinant
        assertEquals("D", test55.questions[7].correctOption) // P34: computers mimic humans intelligence threat
        assertEquals("A", test55.questions[8].correctOption) // P35: parental firmness clear rules consequences
        assertEquals("C", test55.questions[9].correctOption) // P36: media characters role models wishful identification
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(55))

        // Verify Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)
        val test56 = allTests.find { it.testNumber == 56 }!!
        assertEquals(10, test56.questions.size)
        assertEquals("D", test56.questions[0].correctOption) // P37: globalisation controversial concept optimists vs pessimists
        assertEquals("D", test56.questions[1].correctOption) // P38: writers deep feelings elicit reaction in readers
        assertEquals("E", test56.questions[2].correctOption) // P39: school mental health programs prevent worsening
        assertEquals("C", test56.questions[3].correctOption) // P40: age distinction immature, mature, elderly
        assertEquals("B", test56.questions[4].correctOption) // P41: dreaming 21st century surge in scientific interest
        assertEquals("E", test56.questions[5].correctOption) // P42: electronic play lapware value unclear
        assertEquals("B", test56.questions[6].correctOption) // P43: Arctic melting permafrost oil problems
        assertEquals("B", test56.questions[7].correctOption) // P44: diverse workforce cultivates creativity
        assertEquals("C", test56.questions[8].correctOption) // P45: antibiotics misuse and overuse resistance threat
        assertEquals("E", test56.questions[9].correctOption) // TR1: tomato shelf life gene removal translation
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(56))

        // Verify Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)
        val test57 = allTests.find { it.testNumber == 57 }!!
        assertEquals(10, test57.questions.size)
        assertEquals("C", test57.questions[0].correctOption) // TR2: spruce tree microgravity
        assertEquals("C", test57.questions[1].correctOption) // TR3: language other than English in US
        assertEquals("D", test57.questions[2].correctOption) // TR4: scientific experiments role
        assertEquals("C", test57.questions[3].correctOption) // TR5: water body brain percentages
        assertEquals("A", test57.questions[4].correctOption) // TR6: psychologists unconscious thought
        assertEquals("B", test57.questions[5].correctOption) // TR7: social media advert targeting
        assertEquals("C", test57.questions[6].correctOption) // TR8: internet development speed
        assertEquals("A", test57.questions[7].correctOption) // TR9: Mayas astronomers zero concept
        assertEquals("C", test57.questions[8].correctOption) // TR10: digestive system diseases
        assertEquals("B", test57.questions[9].correctOption) // TR11: Leopardus guigna wild cat extinction
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(57))

        // Verify Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)
        val test58 = allTests.find { it.testNumber == 58 }!!
        assertEquals(10, test58.questions.size)
        assertEquals("C", test58.questions[0].correctOption) // TR12: Aegean civilisation Crete island
        assertEquals("A", test58.questions[1].correctOption) // TR13: circle of friends greatest joys
        assertEquals("A", test58.questions[2].correctOption) // TR14: TV watching four hours major health
        assertEquals("B", test58.questions[3].correctOption) // TR15: nervous system controls activities
        assertEquals("B", test58.questions[4].correctOption) // TR16: Indian ocean formed 120M years
        assertEquals("D", test58.questions[5].correctOption) // TR17: isolation and loneliness emotional disorders
        assertEquals("A", test58.questions[6].correctOption) // TR18: industrialised countries 1 ton garbage
        assertEquals("C", test58.questions[7].correctOption) // TR19: water transmits sound fish senses
        assertEquals("B", test58.questions[8].correctOption) // TR20: globalisation China women jobs
        assertEquals("A", test58.questions[9].correctOption) // TR21: Istanbul bridge Europe Asia
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(58))

        // Verify Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)
        val test59 = allTests.find { it.testNumber == 59 }!!
        assertEquals(10, test59.questions.size)
        assertEquals("B", test59.questions[0].correctOption) // TR22: Africa global warming effects
        assertEquals("C", test59.questions[1].correctOption) // TR23: Humanism Renaissance programme
        assertEquals("A", test59.questions[2].correctOption) // TR24: Nitrogen in air volcanic eruptions
        assertEquals("A", test59.questions[3].correctOption) // TR25: Tattooing origin 45000 years
        assertEquals("C", test59.questions[4].correctOption) // TR26: Africa wildlife decline farming
        assertEquals("E", test59.questions[5].correctOption) // TR27: Amsterdam canals walks
        assertEquals("B", test59.questions[6].correctOption) // TR28: Bows and arrows cave paintings
        assertEquals("C", test59.questions[7].correctOption) // TR29: Scientists inanimate objects
        assertEquals("B", test59.questions[8].correctOption) // TR30: Ancient Egyptians gods powers
        assertEquals("E", test59.questions[9].correctOption) // TR31: Honesty humility ego weakness
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(59))

        // Verify Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)
        val test60 = allTests.find { it.testNumber == 60 }!!
        assertEquals(10, test60.questions.size)
        assertEquals("D", test60.questions[0].correctOption) // TR32: France relaxing music surgery anxiety
        assertEquals("D", test60.questions[1].correctOption) // TR33: Greeks Earth sphere sky dome
        assertEquals("A", test60.questions[2].correctOption) // TR34: 2050 world population food concern
        assertEquals("C", test60.questions[3].correctOption) // TR35: Animal rights movement 1970s
        assertEquals("D", test60.questions[4].correctOption) // TR36: Digital camera quality pixels
        assertEquals("C", test60.questions[5].correctOption) // TR37: Social media strangers feel others live better
        assertEquals("D", test60.questions[6].correctOption) // TR38: Humanism Italy 14th century dignity
        assertEquals("D", test60.questions[7].correctOption) // TR39: Behaviourist theory decline Chomsky
        assertEquals("C", test60.questions[8].correctOption) // TR40: Cyber crime scene physically present
        assertEquals("C", test60.questions[9].correctOption) // TR41: Great Barrier Reef coral bleaching El Nino
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(60))

        // Verify Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)
        val test61 = allTests.find { it.testNumber == 61 }!!
        assertEquals(10, test61.questions.size)
        assertEquals("C", test61.questions[0].correctOption) // TR42: Dictionaries alphabetical order
        assertEquals("A", test61.questions[1].correctOption) // TR43: Tower of Pisa tilt
        assertEquals("C", test61.questions[2].correctOption) // TR44: Occupational choice family expectations
        assertEquals("C", test61.questions[3].correctOption) // TR45: Advertising goal positive attitude profits
        assertEquals("B", test61.questions[4].correctOption) // TR46: Infections in hospitals personnel patients
        assertEquals("C", test61.questions[5].correctOption) // TR47: Assumptions without proof misunderstandings
        assertEquals("E", test61.questions[6].correctOption) // TR48: Chemical fertilisers pesticides soil impervious
        assertEquals("B", test61.questions[7].correctOption) // TR49: Large number speakers language differentiation
        assertEquals("C", test61.questions[8].correctOption) // TR50: Mars proximity Earth Space Age mythology
        assertEquals("A", test61.questions[9].correctOption) // TR51: Computers technological advances algorithm answer
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(61))

        // Verify Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)
        val test62 = allTests.find { it.testNumber == 62 }!!
        assertEquals(10, test62.questions.size)
        assertEquals("B", test62.questions[0].correctOption) // TR52: Yeomen farmers Scandinavian society
        assertEquals("B", test62.questions[1].correctOption) // TR53: Sagas Viking warriors oral transmission 1200s
        assertEquals("C", test62.questions[2].correctOption) // TR54: Archaeologists Neolithic Anatolia settlements
        assertEquals("C", test62.questions[3].correctOption) // TR-EN1: Hava kirliliği ev ürünleri
        assertEquals("E", test62.questions[4].correctOption) // TR-EN2: Dinozorlar ve kuşlar keşifler
        assertEquals("B", test62.questions[5].correctOption) // TR-EN3: Avrasya Nil ilk şehirler insan hayatı
        assertEquals("B", test62.questions[6].correctOption) // TR-EN4: Jane Austen romana modern karakter
        assertEquals("A", test62.questions[7].correctOption) // TR-EN5: Para ödeme biçimi değiş tokuş yöntemi
        assertEquals("E", test62.questions[8].correctOption) // TR-EN6: Gıda güvenliği kuruluşları klonlanan hayvanlar
        assertEquals("D", test62.questions[9].correctOption) // TR-EN7: Böbrekler su tüketimi hücreler
        assertTrue(com.example.data.repository.YksPastExamsRepository.isBatchIngested(62))
    }

    @Test
    fun testLevel10AndGrade12CurriculumAndSteps() {
        // 1. Verify Level 9 (Extracurricular Track, gradeId = 109)
        val level9Units = CurriculumRepository.getUnitsForGrade(109)
        assertEquals(8, level9Units.size)
        assertEquals(400, level9Units.sumOf { it.words.size })
        assertEquals("Theme 1: Recreation and Fun", level9Units[0].title)
        assertEquals("Theme 8: Science and Innovation", level9Units[7].title)

        // 2. Verify 11. Grade + YDS (School Track, gradeId = 11)
        val grade11Units = CurriculumRepository.getUnitsForGrade(11)
        assertEquals(8, grade11Units.size)
        assertEquals(400, grade11Units.sumOf { it.words.size })
        assertEquals("Theme 1: School Life & Education", grade11Units[0].title)
        assertEquals("Theme 8: Life in the Universe & Future", grade11Units[7].title)

        // 2b. Verify Theme 1 Tests for Level 9 & Grade 11 (11 Tests, 110 Questions total)
        val l9t1Tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(level9Units[0])
        assertEquals(11, l9t1Tests.size)
        assertEquals(110, l9t1Tests.sumOf { it.questions.size })
        val g11t1Tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(grade11Units[0])
        assertEquals(11, g11t1Tests.size)
        assertEquals(110, g11t1Tests.sumOf { it.questions.size })
        assertEquals("B", l9t1Tests[2].questions[0].correctOption)
        assertEquals("created", l9t1Tests[2].questions[0].optionB)
        assertEquals("E", l9t1Tests[10].questions[9].correctOption)
        assertEquals("by / between", l9t1Tests[10].questions[9].optionE)

        // 3. Verify Practice Mock Tests (Unit 2: 60 Tests, 906 Questions total)
        val level10Units = CurriculumRepository.getUnitsForGrade(110)
        assertEquals(2, level10Units.size)
        val l10Tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(level10Units[1])
        assertEquals(60, l10Tests.size)
        assertEquals(906, l10Tests.sumOf { it.questions.size })

        val grade12Book1Units = CurriculumRepository.getUnitsForGrade(12, book = 1)
        assertEquals(10, grade12Book1Units.size)
        val grade12Units = CurriculumRepository.getUnitsForGrade(12, book = 2)
        assertEquals(2, grade12Units.size)
        val mockExamUnit = grade12Units.find { it.id == "g12_tests_unit" }!!
        val g12Tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(mockExamUnit)
        assertEquals(60, g12Tests.size)
        assertEquals(906, g12Tests.sumOf { it.questions.size })

        // Verify Test 1 Q1 (Aikido)
        assertEquals("B", g12Tests[0].questions[0].correctOption)
        assertEquals("created", g12Tests[0].questions[0].optionB)

        // Verify Test 2 Q11 (Origami)
        assertEquals("E", g12Tests[1].questions[0].correctOption)
        assertEquals("as", g12Tests[1].questions[0].optionE)

        // Verify Test 3 Q21 (Sentence completion)
        assertEquals("A", g12Tests[2].questions[0].correctOption)

        // Verify Test 4 Q31 (Crafting purpose)
        assertEquals("D", g12Tests[3].questions[0].correctOption)

        // Verify Test 5 Q41 (Dialogue)
        assertEquals("B", g12Tests[4].questions[0].correctOption)

        // Verify Test 6 Q51 (Restatement)
        assertEquals("D", g12Tests[5].questions[0].correctOption)

        // Verify Test 7 Q61 (Situation)
        assertEquals("D", g12Tests[6].questions[0].correctOption)

        // Verify Test 8 Q73 (Translation Eng-Tr)
        assertEquals("A", g12Tests[7].questions[2].correctOption)

        // Verify Test 9 Q81 (Irrelevant sentence)
        assertEquals("C", g12Tests[8].questions[0].correctOption)

        // Verify Test 10 Q1 (examination) & 16 questions
        assertEquals(16, g12Tests[9].questions.size)
        assertEquals("B", g12Tests[9].questions[0].correctOption)
        assertEquals("examination", g12Tests[9].questions[0].optionB)

        // Verify Test 11 Q1 (addiction) & 16 questions
        assertEquals(16, g12Tests[10].questions.size)
        assertEquals("C", g12Tests[10].questions[0].correctOption)
        assertEquals("addiction", g12Tests[10].questions[0].optionC)

        // Verify Test 12 Q1 (measurements) & 16 questions
        assertEquals(16, g12Tests[11].questions.size)
        assertEquals("C", g12Tests[11].questions[0].correctOption)
        assertEquals("measurements", g12Tests[11].questions[0].optionC)

        // Verify Test 13 Q1 (Uluburun expedition) & 16 questions
        assertEquals(16, g12Tests[12].questions.size)
        assertEquals("B", g12Tests[12].questions[0].correctOption)
        assertEquals("expedition", g12Tests[12].questions[0].optionB)

        // Verify Test 14 Q1 (temperature) & 16 questions
        assertEquals(16, g12Tests[13].questions.size)
        assertEquals("A", g12Tests[13].questions[0].correctOption)
        assertEquals("temperature", g12Tests[13].questions[0].optionA)

        // Verify Test 15 Q1 (Hillary attempt) & 16 questions
        assertEquals(16, g12Tests[14].questions.size)
        assertEquals("C", g12Tests[14].questions[0].correctOption)
        assertEquals("attempt", g12Tests[14].questions[0].optionC)

        // Verify Test 16 Q1 & 16 questions
        assertEquals(16, g12Tests[15].questions.size)

        // Verify Test 17 Q1 (ambition) & 16 questions
        assertEquals(16, g12Tests[16].questions.size)
        assertEquals("C", g12Tests[16].questions[0].correctOption)
        assertEquals("ambition", g12Tests[16].questions[0].optionC)

        // Verify Test 18 Q1 (insurance) & 16 questions
        assertEquals(16, g12Tests[17].questions.size)
        assertEquals("C", g12Tests[17].questions[0].correctOption)
        assertEquals("insurance", g12Tests[17].questions[0].optionC)

        // Verify Test 19 Q1 (capacity) & 16 questions
        assertEquals(16, g12Tests[18].questions.size)
        assertEquals("D", g12Tests[18].questions[0].correctOption)
        assertEquals("capacity", g12Tests[18].questions[0].optionD)

        // Verify Test 20 Q1 (Newton breakthrough) & 16 questions
        assertEquals(16, g12Tests[19].questions.size)
        assertEquals("D", g12Tests[19].questions[0].correctOption)
        assertEquals("breakthrough", g12Tests[19].questions[0].optionD)

        // Verify Test 21 Q1 (Mongol consequence) & 16 questions
        assertEquals(16, g12Tests[20].questions.size)
        assertEquals("C", g12Tests[20].questions[0].correctOption)
        assertEquals("consequence", g12Tests[20].questions[0].optionC)

        // Verify Test 22 Q1 (maintenance) & 16 questions
        assertEquals(16, g12Tests[21].questions.size)
        assertEquals("B", g12Tests[21].questions[0].correctOption)
        assertEquals("maintenance", g12Tests[21].questions[0].optionB)

        // Verify Test 23 Q1 (efficiency) & 16 questions
        assertEquals(16, g12Tests[22].questions.size)
        assertEquals("D", g12Tests[22].questions[0].correctOption)
        assertEquals("efficiency", g12Tests[22].questions[0].optionD)

        // Verify Test 24 Q1 (supply) & 16 questions
        assertEquals(16, g12Tests[23].questions.size)
        assertEquals("B", g12Tests[23].questions[0].correctOption)
        assertEquals("supply", g12Tests[23].questions[0].optionB)

        // Verify Test 25 Q1 (shield) & 16 questions
        assertEquals(16, g12Tests[24].questions.size)
        assertEquals("D", g12Tests[24].questions[0].correctOption)
        assertEquals("shield", g12Tests[24].questions[0].optionD)

        // Verify Test 26 Q1 (value) & 16 questions
        assertEquals(16, g12Tests[25].questions.size)
        assertEquals("A", g12Tests[25].questions[0].correctOption)
        assertEquals("value", g12Tests[25].questions[0].optionA)

        // Verify Test 27 Q1 (workplace priority) & 16 questions
        assertEquals(16, g12Tests[26].questions.size)
        assertEquals("C", g12Tests[26].questions[0].correctOption)
        assertEquals("priority", g12Tests[26].questions[0].optionC)

        // Verify Test 28 Q1 (Inca invasion) & 16 questions
        assertEquals(16, g12Tests[27].questions.size)
        assertEquals("A", g12Tests[27].questions[0].correctOption)
        assertEquals("invasion", g12Tests[27].questions[0].optionA)

        // Verify Test 29 Q1 (advances) & 16 questions
        assertEquals(16, g12Tests[28].questions.size)
        assertEquals("D", g12Tests[28].questions[0].correctOption)
        assertEquals("advances", g12Tests[28].questions[0].optionD)

        // Verify Test 30 Q1 (Prejudice) & 16 questions
        assertEquals(16, g12Tests[29].questions.size)
        assertEquals("B", g12Tests[29].questions[0].correctOption)
        assertEquals("Prejudice", g12Tests[29].questions[0].optionB)

        // Verify Test 31 Q1 (adjustment) & 16 questions
        assertEquals(16, g12Tests[30].questions.size)
        assertEquals("B", g12Tests[30].questions[0].correctOption)
        assertEquals("adjustment", g12Tests[30].questions[0].optionB)

        // Verify Test 32 Q1 (approval) & 16 questions
        assertEquals(16, g12Tests[31].questions.size)
        assertEquals("B", g12Tests[31].questions[0].correctOption)
        assertEquals("approval", g12Tests[31].questions[0].optionB)

        // Verify Test 33 Q1 (observations) & 16 questions
        assertEquals(16, g12Tests[32].questions.size)
        assertEquals("D", g12Tests[32].questions[0].correctOption)
        assertEquals("observations", g12Tests[32].questions[0].optionD)

        // Verify Test 34 Q1 (associations) & 16 questions
        assertEquals(16, g12Tests[33].questions.size)
        assertEquals("D", g12Tests[33].questions[0].correctOption)
        assertEquals("associations", g12Tests[33].questions[0].optionD)

        // Verify Test 35 Q1 (calculations) & 16 questions
        assertEquals(16, g12Tests[34].questions.size)
        assertEquals("D", g12Tests[34].questions[0].correctOption)
        assertEquals("calculations", g12Tests[34].questions[0].optionD)

        // Verify Test 36 Q1 (conflicts) & 16 questions
        assertEquals(16, g12Tests[35].questions.size)
        assertEquals("D", g12Tests[35].questions[0].correctOption)
        assertEquals("conflicts", g12Tests[35].questions[0].optionD)

        // Verify Test 37 Q1 (degradation) & 16 questions
        assertEquals(16, g12Tests[36].questions.size)
        assertEquals("C", g12Tests[36].questions[0].correctOption)
        assertEquals("degradation", g12Tests[36].questions[0].optionC)

        // Verify Test 38 Q1 (competencies) & 16 questions
        assertEquals(16, g12Tests[37].questions.size)
        assertEquals("D", g12Tests[37].questions[0].correctOption)
        assertEquals("competencies", g12Tests[37].questions[0].optionD)

        // Verify Test 39 Q1 (diagnosis) & 16 questions
        assertEquals(16, g12Tests[38].questions.size)
        assertEquals("B", g12Tests[38].questions[0].correctOption)
        assertEquals("diagnosis", g12Tests[38].questions[0].optionB)

        // Verify Test 40 Q1 (collaboration) & 16 questions
        assertEquals(16, g12Tests[39].questions.size)
        assertEquals("B", g12Tests[39].questions[0].correctOption)
        assertEquals("collaboration", g12Tests[39].questions[0].optionB)

        // Verify Test 41 Q1 (restrictions) & 16 questions
        assertEquals(16, g12Tests[40].questions.size)
        assertEquals("A", g12Tests[40].questions[0].correctOption)
        assertEquals("restrictions", g12Tests[40].questions[0].optionA)

        // Verify Test 42 Q1 (ambiguity) & 16 questions
        assertEquals(16, g12Tests[41].questions.size)
        assertEquals("B", g12Tests[41].questions[0].correctOption)
        assertEquals("ambiguity", g12Tests[41].questions[0].optionB)

        // Verify Test 43 Q1 (settlements) & 16 questions
        assertEquals(16, g12Tests[42].questions.size)
        assertEquals("D", g12Tests[42].questions[0].correctOption)
        assertEquals("settlements", g12Tests[42].questions[0].optionD)

        // Verify Test 44 Q1 (deficit) & 16 questions
        assertEquals(16, g12Tests[43].questions.size)
        assertEquals("B", g12Tests[43].questions[0].correctOption)
        assertEquals("deficit", g12Tests[43].questions[0].optionB)

        // Verify Test 45 Q1 (severity) & 16 questions
        assertEquals(16, g12Tests[44].questions.size)
        assertEquals("E", g12Tests[44].questions[0].correctOption)
        assertEquals("severity", g12Tests[44].questions[0].optionE)

        // Verify Test 46 Q1 (refinement) & 16 questions
        assertEquals(16, g12Tests[45].questions.size)
        assertEquals("B", g12Tests[45].questions[0].correctOption)
        assertEquals("refinement", g12Tests[45].questions[0].optionB)

        // Verify Test 47 Q1 (clarification) & 16 questions
        assertEquals(16, g12Tests[46].questions.size)
        assertEquals("B", g12Tests[46].questions[0].correctOption)
        assertEquals("clarification", g12Tests[46].questions[0].optionB)

        // Verify Test 48 Q1 (resilience) & 16 questions
        assertEquals(16, g12Tests[47].questions.size)
        assertEquals("E", g12Tests[47].questions[0].correctOption)
        assertEquals("resilience", g12Tests[47].questions[0].optionE)

        // Verify Test 49 Q1 (competence) & 16 questions
        assertEquals(16, g12Tests[48].questions.size)
        assertEquals("C", g12Tests[48].questions[0].correctOption)
        assertEquals("competence", g12Tests[48].questions[0].optionC)

        // Verify Test 50 Q1 (mediation) & 16 questions
        assertEquals(16, g12Tests[49].questions.size)
        assertEquals("C", g12Tests[49].questions[0].correctOption)
        assertEquals("mediation", g12Tests[49].questions[0].optionC)

        // Verify Test 51 Q1 (degradation) & 16 questions
        assertEquals(16, g12Tests[50].questions.size)
        assertEquals("E", g12Tests[50].questions[0].correctOption)
        assertEquals("degradation", g12Tests[50].questions[0].optionE)

        // Verify Test 52 Q1 (anticipation) & 16 questions
        assertEquals(16, g12Tests[51].questions.size)
        assertEquals("B", g12Tests[51].questions[0].correctOption)
        assertEquals("anticipation", g12Tests[51].questions[0].optionB)

        // Verify Test 53 Q1 (necessity) & 16 questions
        assertEquals(16, g12Tests[52].questions.size)
        assertEquals("C", g12Tests[52].questions[0].correctOption)
        assertEquals("necessity", g12Tests[52].questions[0].optionC)

        // Verify Test 54 Q1 (proximity) & 16 questions
        assertEquals(16, g12Tests[53].questions.size)
        assertEquals("D", g12Tests[53].questions[0].correctOption)
        assertEquals("proximity", g12Tests[53].questions[0].optionD)

        // Verify Test 55 Q1 (resilience) & 16 questions
        assertEquals(16, g12Tests[54].questions.size)
        assertEquals("B", g12Tests[54].questions[0].correctOption)
        assertEquals("resilience", g12Tests[54].questions[0].optionB)

        // Verify Test 56 Q1 (deprivation) & 16 questions
        assertEquals(16, g12Tests[55].questions.size)
        assertEquals("C", g12Tests[55].questions[0].correctOption)
        assertEquals("deprivation", g12Tests[55].questions[0].optionC)

        // Verify Test 57 Q1 (conversion) & 16 questions
        assertEquals(16, g12Tests[56].questions.size)
        assertEquals("D", g12Tests[56].questions[0].correctOption)
        assertEquals("conversion", g12Tests[56].questions[0].optionD)

        // Verify Test 58 Q1 (conditions) & 16 questions
        assertEquals(16, g12Tests[57].questions.size)
        assertEquals("E", g12Tests[57].questions[0].correctOption)
        assertEquals("conditions", g12Tests[57].questions[0].optionE)

        // Verify Test 59 Q1 (disastrous) & 16 questions
        assertEquals(16, g12Tests[58].questions.size)
        assertEquals("D", g12Tests[58].questions[0].correctOption)
        assertEquals("disastrous", g12Tests[58].questions[0].optionD)

        // Verify Test 60 Q1 (slightly) & 16 questions
        assertEquals(16, g12Tests[59].questions.size)
        assertEquals("B", g12Tests[59].questions[0].correctOption)
        assertEquals("slightly", g12Tests[59].questions[0].optionB)

        // 4. Verify Max Steps is exactly 10 for Vocab Quiz and Match Pairs for Level 9 & Grade 11
        val l9Unit1 = level9Units[0]
        val g11Unit1 = grade11Units[0]
        assertEquals(10, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.VOCAB_QUIZ, l9Unit1))
        assertEquals(10, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.MATCH_PAIRS, l9Unit1))
        assertEquals(10, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.VOCAB_QUIZ, g11Unit1))
        assertEquals(10, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.MATCH_PAIRS, g11Unit1))

        // Non-Level 9/11 unit should have default 5 steps
        val g4Unit1 = CurriculumRepository.getUnit(4, 1)!!
        assertEquals(5, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.VOCAB_QUIZ, g4Unit1))
        assertEquals(5, com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.MATCH_PAIRS, g4Unit1))

        // 5. Verify Quiz and Match Pairs generation for Theme 1
        val quiz = ActivityDataRepository.getQuizQuestions(l9Unit1)
        assertEquals(50, quiz.size)
        val matchData = ActivityDataRepository.getSplitMatchPairs(l9Unit1, count = 6, round = 1)
        assertEquals(6, matchData.englishItems.size)
        assertEquals(6, matchData.turkishItems.size)
    }

    @Test
    fun testStrictLiteralVisualMatchingRules() {
        val allUnits = CurriculumRepository.getAllCurriculumUnits().filter { it.grade in 2..8 }
        assertTrue(allUnits.isNotEmpty())

        // 1. Verify Curriculum Integrity: Words must come from current unit and NOT default to generic words
        allUnits.forEach { unit ->
            val rounds = ActivityDataRepository.getPictureWordRounds(unit)
            assertTrue("Unit ${unit.id} must have at least 1 round", rounds.isNotEmpty())

            val roundWords = rounds.flatMap { it.pictureItems.map { item -> item.word.lowercase().trim() } }.toSet()
            val unitWordSet = unit.words.map { it.english.lowercase().trim() }.toSet()

            // Verify that picture words are strictly drawn from this unit's own vocabulary
            roundWords.forEach { word ->
                assertTrue(
                    "Word '$word' in Unit ${unit.id} PictureWordRound must be from this unit's vocabulary",
                    unitWordSet.contains(word)
                )
            }

            // Verify strict literal depictions on every round item
            rounds.forEach { round ->
                round.pictureItems.forEach { picItem ->
                    val lower = picItem.word.lowercase().trim()

                    // Rule 2: STRICT LITERAL REPRESENTATION (NO METAPHORS, NO RAW MATERIALS, NO ASSOCIATIONS)
                    when (lower) {
                        "wardrobe" -> {
                            assertEquals("wardrobe must use dedicated wardrobe vector", R.drawable.ic_word_wardrobe, picItem.drawableRes)
                            assertNotEquals("wardrobe must NEVER use a standard door emoji", "🚪", picItem.emoji)
                        }
                        "carpet" -> {
                            assertEquals("carpet must use dedicated carpet vector", R.drawable.ic_word_carpet, picItem.drawableRes)
                            assertNotEquals("carpet must NEVER use a yarn ball emoji", "🧶", picItem.emoji)
                        }
                        "bookshelf", "bookcase" -> {
                            assertEquals("bookshelf must use dedicated bookshelf vector", R.drawable.ic_word_bookshelf, picItem.drawableRes)
                        }
                        "fat" -> {
                            assertEquals("fat must use dedicated fat/chubby character illustration", R.drawable.ic_word_fat, picItem.drawableRes)
                            assertNotEquals("fat must NEVER use a hamburger emoji", "🍔", picItem.emoji)
                        }
                        "desert" -> {
                            assertEquals("desert must use dedicated desert landscape vector", R.drawable.ic_word_desert, picItem.drawableRes)
                            assertNotEquals("desert must NEVER use a camel emoji", "🐪", picItem.emoji)
                        }
                        "lake" -> {
                            assertEquals("lake must use dedicated lake landscape vector", R.drawable.ic_word_lake, picItem.drawableRes)
                            assertNotEquals("lake must NEVER use a sea wave emoji", "🌊", picItem.emoji)
                        }
                        "table" -> {
                            assertEquals("table must use dedicated table vector", R.drawable.ic_word_table, picItem.drawableRes)
                            assertNotEquals("table must NEVER use a wood log emoji", "🪵", picItem.emoji)
                        }
                        "desk" -> {
                            assertEquals("desk must use dedicated desk vector", R.drawable.ic_word_desk, picItem.drawableRes)
                            assertNotEquals("desk must NEVER use a wood log emoji", "🪵", picItem.emoji)
                        }
                    }

                    // Direct 1-to-1 matching: if camel or door or hamburger are used, their word must literally be camel, door, hamburger
                    if (picItem.emoji == "🚪") assertEquals("door", lower)
                    if (picItem.emoji == "🐪") assertEquals("camel", lower)
                    if (picItem.emoji == "🍔") assertTrue(lower == "hamburger" || lower == "burger")
                }
            }
        }

        // 2. Explicit Verification on Key Target Units:
        // Grade 3 Unit 6 (My House) contains wardrobe, carpet, table, sofa, bed
        val g3u6 = CurriculumRepository.getUnit(3, 6)!!
        val g3u6Rounds = ActivityDataRepository.getPictureWordRounds(g3u6)
        val g3u6Words = g3u6Rounds.flatMap { it.pictureItems.map { it.word } }
        assertTrue(g3u6Words.contains("wardrobe"))
        assertTrue(g3u6Words.contains("carpet"))
        assertTrue(g3u6Words.contains("table"))

        val wardrobeItem = g3u6Rounds.flatMap { it.pictureItems }.find { it.word.equals("wardrobe", ignoreCase = true) }!!
        assertEquals(R.drawable.ic_word_wardrobe, wardrobeItem.drawableRes)

        val carpetItem = g3u6Rounds.flatMap { it.pictureItems }.find { it.word.equals("carpet", ignoreCase = true) }!!
        assertEquals(R.drawable.ic_word_carpet, carpetItem.drawableRes)

        // Grade 7 Unit 1 contains fat
        val g7u1 = CurriculumRepository.getUnit(7, 1)!!
        val g7u1Rounds = ActivityDataRepository.getPictureWordRounds(g7u1)
        val g7u1Words = g7u1Rounds.flatMap { it.pictureItems.map { it.word } }
        assertTrue(g7u1Words.contains("fat"))
        val fatItem = g7u1Rounds.flatMap { it.pictureItems }.find { it.word.equals("fat", ignoreCase = true) }!!
        assertEquals(R.drawable.ic_word_fat, fatItem.drawableRes)
    }
}

