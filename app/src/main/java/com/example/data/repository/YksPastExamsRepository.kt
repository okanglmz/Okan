package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.VocabWord

/**
 * YksPastExamsRepository manages the official "YKS Past Exam Questions" (YKS Çıkmış Sorular) section.
 * Architecture:
 * - 70 unique tests
 * - Exactly 10 questions per test (700 questions total)
 * - Incremental batch ingestion support (3 tests / 30 questions per batch)
 * - Unified scoring and progress tracking synced across Grade 12 (12. Sınıf) and Level 10 (Seviye 10)
 */
object YksPastExamsRepository {

    const val TOTAL_TESTS = 70
    const val QUESTIONS_PER_TEST = 10

    /**
     * Checks if a test has full official questions ingested or is awaiting upcoming dataset batches.
     */
    fun isBatchIngested(testNumber: Int): Boolean {
        return testNumber in 1..62
    }

    /**
     * Creates a structured placeholder test with exactly 10 questions for upcoming batches.
     */
    private fun createPlaceholderTest(testNumber: Int): Grade8Test {
        val questions = (1..QUESTIONS_PER_TEST).map { qIndex ->
            val globalNum = (testNumber - 1) * 10 + qIndex
            Grade8TestQuestion(
                id = "yks_p_t${testNumber}_q${qIndex}",
                unitTitle = "YKS Çıkmış Sorular • Test $testNumber",
                promptText = "Cümlede boş bırakılan yerlere uygun düşen sözcük veya ifadeyi bulunuz.",
                questionText = "$globalNum. Soru • YKS / YDT Çıkmış Sınav Sorusu (Sıradaki veri paketiyle güncellenecektir)",
                optionA = "Seçenek A",
                optionB = "Seçenek B",
                optionC = "Seçenek C",
                optionD = "Seçenek D",
                optionE = "Seçenek E",
                correctOption = "A",
                explanation = "Bu soru sıradaki veri paketiyle (Batch ${((testNumber - 1) / 3) + 1}) resmî ÖSYM çıkmış soru metni ve detaylı çözümüyle güncellenecektir.",
                illustrationEmoji = "📝"
            )
        }

        val batchNum = ((testNumber - 1) / 3) + 1
        return Grade8Test(
            testNumber = testNumber,
            title = "Test $testNumber: YKS Çıkmış Sorular",
            description = "10 Soru • Veri Paketi $batchNum (Yüklenmeye Hazır)",
            questions = questions
        )
    }

    val allTests: List<Grade8Test> = buildList {
        // Batch 1 (Tests 1 - 3, 30 Questions)
        add(
            Grade8Test(
                testNumber = 1,
                title = "Test 1: 2018-2019 YDT Sözcük Bilgisi",
                description = "United Nations, Gunpowder, Rope, Continents... (10 Soru)",
                questions = YksPastExamsBatch1.test1Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 2,
                title = "Test 2: 2020-2021 YDT Sözcük Bilgisi",
                description = "Assumptions, Independent, Mobile Learning, Sherlock... (10 Soru)",
                questions = YksPastExamsBatch1.test2Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 3,
                title = "Test 3: 2022-2023 YDT Sözcük Bilgisi",
                description = "Meteorological, Abundant, Literature, Extinction... (10 Soru)",
                questions = YksPastExamsBatch1.test3Questions
            )
        )

        // Batch 2 (Tests 4 - 6, 30 Questions)
        add(
            Grade8Test(
                testNumber = 4,
                title = "Test 4: 2024-2025 YDT Sözcük Bilgisi",
                description = "Efficacy, Crucial, Animation, Minerals, Whale sharks... (10 Soru)",
                questions = YksPastExamsBatch2.test4Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 5,
                title = "Test 5: 2026 & 2018 YDT Sözcük & Zamanlar",
                description = "Wind farms, Aesop, Graham Bell, Mainframe, Arctic... (10 Soru)",
                questions = YksPastExamsBatch2.test5Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 6,
                title = "Test 6: 2018-2019 YDT Dilbilgisi & Bağlaçlar",
                description = "Whereas, Since, As much as, Panda, Dualism, Barrier Reef... (10 Soru)",
                questions = YksPastExamsBatch2.test6Questions
            )
        )

        // Batch 3 (Tests 7 - 9, 30 Questions)
        add(
            Grade8Test(
                testNumber = 7,
                title = "Test 7: 2019-2020 YDT Bağlaç & Dilbilgisi",
                description = "Culture shock, Brain death, Bird nests, Ushuaia, Chernobyl... (10 Soru)",
                questions = YksPastExamsBatch3.test7Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 8,
                title = "Test 8: 2020-2021 YDT Dilbilgisi & Kısaltmalar",
                description = "Computers, Wheel, Dine with, First stars, Dinosaurs... (10 Soru)",
                questions = YksPastExamsBatch3.test8Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 9,
                title = "Test 9: 2021-2022 YDT Zamanlar & Edatlar",
                description = "Music, Bacteria, Texas, Louvre, Atmosphere, Evolution... (10 Soru)",
                questions = YksPastExamsBatch3.test9Questions
            )
        )

        // Batch 4 (Tests 10 - 12, 30 Questions)
        add(
            Grade8Test(
                testNumber = 10,
                title = "Test 10: 2022-2023 YDT Bağlaç, Zaman & Edatlar",
                description = "Vitamin C, Fluid, Sleep, Supernova, Diesel banned, Drones... (10 Soru)",
                questions = YksPastExamsBatch4.test10Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 11,
                title = "Test 11: 2023-2024 YDT Cümle Tamamlama & Koşul",
                description = "Water, Nigeria, Orcas, Spine, Climate, Çatalhöyük, Photosynthesis... (10 Soru)",
                questions = YksPastExamsBatch4.test11Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 12,
                title = "Test 12: 2024-2025 YDT Dilbilgisi & Type 3",
                description = "Atmosphere, Naples pizza, Foragers, Technology, Nile, Antibiotics... (10 Soru)",
                questions = YksPastExamsBatch4.test12Questions
            )
        )

        // Batch 5 (Tests 13 - 15, 30 Questions)
        add(
            Grade8Test(
                testNumber = 13,
                title = "Test 13: 2025-2026 YDT Dilbilgisi, Zaman & Modallar",
                description = "Monarchs, Agriculture rituals, Functional foods, Harry Potter, Iliad, Alexander... (10 Soru)",
                questions = YksPastExamsBatch5.test13Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 14,
                title = "Test 14: 2026 YDT & Cloze Test: Sinir Sistemi",
                description = "Alzheimer, Adolescents, Paris, GM crops & The Nervous System (2018 Cloze) (10 Soru)",
                questions = YksPastExamsBatch5.test14Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 15,
                title = "Test 15: 2019 & 2020 YDT Cloze Testler",
                description = "Global Warming (2019 Cloze) & The Incas & Machu Picchu (2020 Cloze) (10 Soru)",
                questions = YksPastExamsBatch5.test15Questions
            )
        )

        // Batch 6 (Tests 16 - 18, 30 Questions)
        add(
            Grade8Test(
                testNumber = 16,
                title = "Test 16: 2021 & 2022 YDT Cloze Testler",
                description = "The Brooklyn Bridge (2021 Cloze) & Amelia Earhart (2022 Cloze) (10 Soru)",
                questions = YksPastExamsBatch6.test16Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 17,
                title = "Test 17: 2023 & 2024 YDT Cloze Testler",
                description = "Energy & Fossil Fuels (2023 Cloze) & Great White Butterfly (2024 Cloze) (10 Soru)",
                questions = YksPastExamsBatch6.test17Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 18,
                title = "Test 18: 2025 & 2026 YDT Cloze Testler",
                description = "Brain's Semantic System (2025 Cloze) & Perception of Colours (2026 Cloze) (10 Soru)",
                questions = YksPastExamsBatch6.test18Questions
            )
        )

        // Batch 7 (Tests 19 - 21, 30 Questions)
        add(
            Grade8Test(
                testNumber = 19,
                title = "Test 19: 2018-2019 YDT Cümle Tamamlama",
                description = "Immune body defence, Whales, Sherlock Holmes, France agriculture, Roman Empire... (10 Soru)",
                questions = YksPastExamsBatch7.test19Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 20,
                title = "Test 20: 2019-2020 YDT Cümle Tamamlama",
                description = "IQ scores, Gramophone, Antidepressants, Food safety, Box jellyfish, Settlements... (10 Soru)",
                questions = YksPastExamsBatch7.test20Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 21,
                title = "Test 21: 2020-2021 YDT Cümle Tamamlama",
                description = "Uruguay livestock, Obese diet belief, Dyslexia, Petroleum, Ancient Greece, Watches... (10 Soru)",
                questions = YksPastExamsBatch7.test21Questions
            )
        )

        // Batch 8 (Tests 22 - 24, 30 Questions)
        add(
            Grade8Test(
                testNumber = 22,
                title = "Test 22: 2021-2022 YDT Cümle Tamamlama",
                description = "Lakes evaporation, Gravity in space, Insomnia, Great Lakes, Infants, Marble statues... (10 Soru)",
                questions = YksPastExamsBatch8.test22Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 23,
                title = "Test 23: 2023-2024 YDT Cümle Tamamlama",
                description = "Freeways traffic, Low-carb diets, Colour blindness, Schizophrenia, Hares & rabbits... (10 Soru)",
                questions = YksPastExamsBatch8.test23Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 24,
                title = "Test 24: 2024-2025 YDT Cümle Tamamlama",
                description = "Herbal medicines, Oceans pollution, Caffeine intake, Curiosity, Vaccines, Wisdom & ageing... (10 Soru)",
                questions = YksPastExamsBatch8.test24Questions
            )
        )

        // Batch 9 (Tests 25 - 27, 30 Questions)
        add(
            Grade8Test(
                testNumber = 25,
                title = "Test 25: 2025-2026 YDT Cümle Tamamlama",
                description = "Daydreaming, Negative emotions, Marine world, Pedestrian zones, High heat, Personality... (10 Soru)",
                questions = YksPastExamsBatch9.test25Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 26,
                title = "Test 26: 2026 YDT & Paragraf: Tüketici & Senfoni",
                description = "Consumer behaviour, Head-up display, The Symphony Orchestra & Music (2018 Reading) (10 Soru)",
                questions = YksPastExamsBatch9.test26Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 27,
                title = "Test 27: 2018-2019 YDT Paragraf Soruları",
                description = "Timeship & Cryonics, Amazon Forest & Deforestation, Jesse Jackson Civil Rights (10 Soru)",
                questions = YksPastExamsBatch9.test27Questions
            )
        )

        // Batch 10 (Tests 28 - 30, 30 Questions)
        add(
            Grade8Test(
                testNumber = 28,
                title = "Test 28: 2019 YDT Paragraf I",
                description = "Mini Human Brains & Parkinson's, Alvin & Pisces Submersibles, Qualities of Good Teachers, Occupational Therapy (10 Soru)",
                questions = YksPastExamsBatch10.test28Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 29,
                title = "Test 29: 2019-2020 YDT Paragraf II",
                description = "Occupational Therapy, History of the Bicycle, Language Evolution & Meaning, Black Holes (10 Soru)",
                questions = YksPastExamsBatch10.test29Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 30,
                title = "Test 30: 2020-2022 YDT Paragraf III",
                description = "Black Holes, Modern Astronomy & Computer Simulations, Bee Hummingbird, Letter Writing & Dear Stranger (10 Soru)",
                questions = YksPastExamsBatch10.test30Questions
            )
        )

        // Batch 11 (Tests 31 - 33, 30 Questions)
        add(
            Grade8Test(
                testNumber = 31,
                title = "Test 31: 2020-2021 YDT Paragraf IV",
                description = "Social Media & Loneliness, The Hittites, Roman Brickmaking, Wildlife Observation (10 Soru)",
                questions = YksPastExamsBatch11.test31Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 32,
                title = "Test 32: 2021-2022 YDT Paragraf V",
                description = "Animal Tracking Sensors, Rosetta Stone & Hieroglyphs, Mammalian Hibernation, Neuroplasticity (10 Soru)",
                questions = YksPastExamsBatch11.test32Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 33,
                title = "Test 33: 2022 YDT Paragraf VI",
                description = "Cognitive Reserve, Earth Optimism, Prediabetes & Prevention, Radar Wildlife Tracking (10 Soru)",
                questions = YksPastExamsBatch11.test33Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 34,
                title = "Test 34: 2024 YDT Paragraf VII",
                description = "Creativity Types, Camelot & King Arthur, Ancient Viruses & Bacteria, Peru Female Hunter (10 Soru)",
                questions = YksPastExamsBatch12.test34Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 35,
                title = "Test 35: 2024-2025 YDT Paragraf VIII",
                description = "Andean Female Hunter, 19th-C. Paediatrics, Black Death & CCR5 Gene, Kieran Egan Cognitive Layers (10 Soru)",
                questions = YksPastExamsBatch12.test35Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 36,
                title = "Test 36: 2025 YDT Paragraf IX",
                description = "Kieran Egan Mythic Layer, Willpower & Self-Talk, Natural vs Processed Foods, Yamaguchi Gôgen (10 Soru)",
                questions = YksPastExamsBatch12.test36Questions
            )
        )

        // Batch 13 (Tests 37 - 39)
        add(
            Grade8Test(
                testNumber = 37,
                title = "Test 37: 2025-2026 YDT Paragraf X",
                description = "Yamaguchi Gôgen, Digital Tech Pace & Routine Science, LA 2028 Olympics, Children's Literature (10 Soru)",
                questions = YksPastExamsBatch13.test37Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 38,
                title = "Test 38: 2026 YDT Paragraf & Diyalog I",
                description = "Children's Literature Evolution, AI in Schools, The Flight Data Recorder, James & Vince Dialogue (10 Soru)",
                questions = YksPastExamsBatch13.test38Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 39,
                title = "Test 39: 2018-2019 YDT Diyalog Tamamlama I",
                description = "Galileo, Antibiotics in Food, Social Media, Running Pain, Beckham, Wifi Data, Planet, Sherlock, Meditation, Nature (10 Soru)",
                questions = YksPastExamsBatch13.test39Questions
            )
        )

        // Batch 14 (Tests 40 - 42)
        add(
            Grade8Test(
                testNumber = 40,
                title = "Test 40: 2020-2022 YDT Diyalog Tamamlama II",
                description = "Roman Architecture, Book Habit, Dietician, Drone Delivery, Animals Predict Disasters, Living on Budget, AR Detective, Travel, Ocean, Babysitter (10 Soru)",
                questions = YksPastExamsBatch14.test40Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 41,
                title = "Test 41: 2022-2024 YDT Diyalog Tamamlama III",
                description = "Circadian Rhythm, Electric Cars, Egyptian Pyramids Life, Congo Child Miners, Self-Confidence, MIT Lies, RAM vs ROM, Salt Lake, Empty Stomach, Sister Health (10 Soru)",
                questions = YksPastExamsBatch14.test41Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 42,
                title = "Test 42: 2024-2026 YDT Diyalog Tamamlama IV",
                description = "Night Light, Bat Sounds, Ant Pheromones, Microscopy Frontiers, Carbon Footprint, Egyptian Inventions, Motives For Lying, Classic Novels, Geometry, Scary Hour (10 Soru)",
                questions = YksPastExamsBatch14.test42Questions
            )
        )

        // Tests 43 to 70 (Placeholders for upcoming batches)
        // Batch 15 (Tests 43 - 45)
        add(
            Grade8Test(
                testNumber = 43,
                title = "Test 43: 2026 YDT Diyalog V & 2018-2019 Restatement I",
                description = "Red Foxes, Online Courses, Bulls & Colours, Positive Thinking, Healthy Diet, Salvador Carnival, Fossil, Tourists, Growth, Sleep Music (10 Soru)",
                questions = YksPastExamsBatch15.test43Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 44,
                title = "Test 44: 2019-2021 YDT Restatement II",
                description = "Chinese Dynasties, Underwater Archaeology, Mutual Understanding, Reusing Car Parts, Costa Rica, Body Language, Railroads, Language & Culture, Greenhouse Gases, Mammal Temp (10 Soru)",
                questions = YksPastExamsBatch15.test44Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 45,
                title = "Test 45: 2021-2023 YDT Restatement III",
                description = "Factory Farming, 17th-C. Gases, Farm Productivity, Endangered Species, Great Pyramid, Diets, Health Care, NASA Moon, CBT, Sahara Fish (10 Soru)",
                questions = YksPastExamsBatch15.test45Questions
            )
        )

        // Batch 16 (Tests 46 - 48)
        add(
            Grade8Test(
                testNumber = 46,
                title = "Test 46: 2023-2025 YDT Restatement IV",
                description = "Newton & Plague, Machines & Environment, Cloud Types, Rome Fall, Chemistry, Floods, Elephants Mud, Education Assessment, Hallucinations, Language Grammar (10 Soru)",
                questions = YksPastExamsBatch16.test46Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 47,
                title = "Test 47: 2025-2026 YDT Restatement V & 2018 Durum I",
                description = "Dry Climates, Assyrians, Dietary Fat, Antarctica Oceans, Methane Levels, Dinosaurs Asteroid, Adolescent Sleep, Copyright Law, Dazzle Patterns, Friend Late (10 Soru)",
                questions = YksPastExamsBatch16.test47Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 48,
                title = "Test 48: 2018-2020 YDT Durum / Situation II",
                description = "Dinner Disappointment, Hospital Surgery, Best Friend Birthday, Assignment Lie, Concert Offer, Marathon Run, Project Help, Dropped Groceries, Overcharge, Camping Trip (10 Soru)",
                questions = YksPastExamsBatch16.test48Questions
            )
        )

        // Batch 17 (Tests 49 - 51)
        add(
            Grade8Test(
                testNumber = 49,
                title = "Test 49: 2020-2022 YDT Durum / Situation III",
                description = "Noisy Party, Art Exhibition, Interview Ride, Borrowed Money, Parking Space, School Nervousness, Sick Extension, Brother Mobile, Painting Joke, Wildlife Warning (10 Soru)",
                questions = YksPastExamsBatch17.test49Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 50,
                title = "Test 50: 2022-2023 YDT Durum / Situation IV",
                description = "Prom Dress, Attic Book, Fired Employee, Laptop Refund, Reunion Heels, Forgot Birthday, Lazy Teammate, Vlog Ambition, Spanish Name, Colleague Assignment (10 Soru)",
                questions = YksPastExamsBatch17.test50Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 51,
                title = "Test 51: 2024-2026 YDT Durum / Situation V",
                description = "Costume Party, Strict Diet, Yoga Invitation, Print Books, Risky Venture, Group Project, Scholarship, Reading Club, Art Class, Traffic Jam (10 Soru)",
                questions = YksPastExamsBatch17.test51Questions
            )
        )

        // Batch 18 (Tests 52 - 54)
        add(
            Grade8Test(
                testNumber = 52,
                title = "Test 52: 2026 Durum VI & 2018-2019 Paragraf Tamamlama I",
                description = "E-sports, Promotion, Recruitment Skills, Birthday Party, Stress in Women, Africa Borders, Coffee Cherries, Zika Virus, Farming Irrigation, Osaka Robot (10 Soru)",
                questions = YksPastExamsBatch18.test52Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 53,
                title = "Test 53: 2019-2021 YDT Paragraf Tamamlama II",
                description = "Forests & Deforestation, Children's Furniture, Ice Age Food, Caffeine Effects, Sociology Scope, Microwave Ovens, Soil Bacteria Map, Carbon Cycle, Renaissance Inventions, Aral Sea (10 Soru)",
                questions = YksPastExamsBatch18.test53Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 54,
                title = "Test 54: 2021-2022 YDT Paragraf Tamamlama III",
                description = "Dance Styles, Everyday Technology, National Borders, Dogs for Autistic Children, Thunderstorm Conditions, Korea Technology, History Viewpoints, Humans & Environment, Bronze Alloy, Film Merchandising (10 Soru)",
                questions = YksPastExamsBatch18.test54Questions
            )
        )

        // Batch 19 (Tests 55 - 57)
        add(
            Grade8Test(
                testNumber = 55,
                title = "Test 55: 2023-2025 YDT Paragraf Tamamlama IV",
                description = "Adolescence, Acne, African Music, Psychology Predicting, Television, Water in Cells, Tribe Languages, Computer Intelligence, Parental Firmness, Media Role Models (10 Soru)",
                questions = YksPastExamsBatch19.test55Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 56,
                title = "Test 56: 2025-2026 Paragraf V & 2018 Çeviri I",
                description = "Globalisation, Writers' Fears, Mental Health Programs, Age Grades, Dreams Resurgence, Lapware, Melting Arctic, Diverse Workforce, Antibiotics Misuse, Tomato Gene (10 Soru)",
                questions = YksPastExamsBatch19.test56Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 57,
                title = "Test 57: 2018-2019 YDT İngilizce - Türkçe Çeviri II",
                description = "Spruce tree microgravity, US school languages, Scientific experiments, Water myths, Psychologists, Social media, Internet speed, Mayas astronomy, Digestive diseases, Leopardus guigna (10 Soru)",
                questions = YksPastExamsBatch19.test57Questions
            )
        )

        // Batch 20 (Tests 58 - 60)
        add(
            Grade8Test(
                testNumber = 58,
                title = "Test 58: 2019-2021 YDT İngilizce - Türkçe Çeviri III",
                description = "Aegean & Crete civilisation, Circle of friends, Television health risk, Nervous system control, Indian Ocean formation, Isolation & loneliness, Industrial waste, Water vs air, China workforce, Istanbul bridge (10 Soru)",
                questions = YksPastExamsBatch20.test58Questions
            )
        )

        add(
            Grade8Test(
                testNumber = 59,
                title = "Test 59: 2021-2023 YDT İngilizce - Türkçe Çeviri IV",
                description = "Africa global warming, Humanism Renaissance, Nitrogen in air, Tattooing origin, African wildlife decline, Amsterdam canals, Bows & arrows, Inanimate objects, Egyptian gods, Honesty & humility (10 Soru)",
                questions = YksPastExamsBatch20.test59Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 60,
                title = "Test 60: 2023-2024 YDT İngilizce - Türkçe Çeviri V",
                description = "Music surgery anxiety, Greeks dome notion, 2050 world population food, Animal rights movement, Digital camera quality, Social media strangers, Humanism dignity, Behaviourist theory Chomsky, Cyber crime, Great Barrier Reef (10 Soru)",
                questions = YksPastExamsBatch20.test60Questions
            )
        )

        // Batch 21 (Tests 61 - 63)
        add(
            Grade8Test(
                testNumber = 61,
                title = "Test 61: 2024-2026 YDT İngilizce - Türkçe Çeviri VI",
                description = "Dictionaries alphabetical order, Tower of Pisa tilt, Occupational choice, Advertising goal, Infections in hospitals, Assumptions proof, Chemical fertilisers, Language differentiation, Mars proximity, Computers algorithm (10 Soru)",
                questions = YksPastExamsBatch21.test61Questions
            )
        )
        add(
            Grade8Test(
                testNumber = 62,
                title = "Test 62: 2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I",
                description = "Yeomen farmers Scandinavia, Viking sagas, Neolithic Anatolia settlements, Hava kirliliği ev ürünleri, Dinozorlar ve kuşlar, Avrasya ilk şehirler, Jane Austen, Para değiş tokuş, Klonlanan hayvanlar, Böbrekler su tüketimi (10 Soru)",
                questions = YksPastExamsBatch21.test62Questions
            )
        )

        // Tests 63 to 70 (Placeholders for upcoming batches)
        for (t in 63..TOTAL_TESTS) {
            add(createPlaceholderTest(t))
        }
    }

    fun getTestByNumber(testNumber: Int): Grade8Test? {
        return allTests.find { it.testNumber == testNumber }
    }

    /**
     * Vocabulary words extracted from the ingested YKS questions for quick card previews.
     */
    val sampleVocabWords: List<VocabWord> = listOf(
        VocabWord("condition", "koşul, şart", "n", "Create the conditions for world peace.", "🕊️"),
        VocabWord("crucial", "hayati, kritik", "adj", "Gunpowder rapidly became a crucial factor.", "⚔️"),
        VocabWord("occupy", "kaplamak, işgal etmek", "v", "Continents occupy 29 percent of the surface.", "🌍"),
        VocabWord("set up", "kurmak, tesis etmek", "phr v", "The league set up special areas across Europe.", "⛵"),
        VocabWord("demand", "talep, istek", "n", "A growing demand for computers evolved.", "💻"),
        VocabWord("damaging", "zararlı, hasar veren", "adj", "Antibiotics may have damaging effects.", "💊"),
        VocabWord("significantly", "belirgin derecede", "adv", "Consume more fatty acids have significantly greater aggression.", "🔬"),
        VocabWord("provide", "sağlamak, temin etmek", "v", "Forensic science provides evidence.", "🔍"),
        VocabWord("derive from", "türemek, kaynaklanmak", "phr v", "Baseball derives from the game called rounders.", "⚾"),
        VocabWord("assumption", "varsayım", "n", "Making assumptions about someone's behaviour.", "🤔"),
        VocabWord("enhance", "artırmak, geliştirmek", "v", "Enhance the learning that takes place inside classrooms.", "📱"),
        VocabWord("account for", "oluşturmak, sorumlu olmak", "phr v", "Heart diseases account for over a quarter of deaths.", "❤️"),
        VocabWord("capability", "yetenek, kabiliyet", "n", "Derive from his capability to balance the evidence.", "🕵️"),
        VocabWord("disastrous", "felaket getiren, yıkıcı", "adj", "The renewed war proved disastrous for England.", "👑"),
        VocabWord("decisively", "kararlı biçimde", "adv", "Act decisively against the tobacco epidemic.", "🏛️"),
        VocabWord("encompass", "kapsamak, içine almak", "v", "A discipline that encompasses the study of the Earth.", "🗺️"),
        VocabWord("bring about", "sebep olmak, yol açmak", "phr v", "A deficit of serotonin brings about depression.", "🧬"),
        VocabWord("abundant", "bol, bereketli", "adj", "A food supply which is abundant and readily available.", "🥗"),
        VocabWord("extinction", "nesli tükenme, yok olma", "n", "Bringing about the extinction of plant species.", "☄️"),
        VocabWord("break down", "parçalara ayırmak, bölmek", "phr v", "Break down goals into small, measurable pieces.", "🎯")
    )

    fun createPastExamUnit(gradeId: Int): EnglishUnit {
        val unitIdPrefix = if (gradeId == 110) "lvl10_yks_past" else "g12_yks_past"
        return EnglishUnit(
            id = unitIdPrefix,
            grade = gradeId,
            unitNumber = 1,
            book = 1,
            title = "YKS Çıkmış Sorular",
            turkishTitle = "YKS Past Exam Questions (Test 1-70)",
            emoji = "📜",
            description = "ÖSYM YKS-DİL / YDT İngilizce sınavlarında çıkmış sorular (70 Test • 700 Soru • 10'ar Soru)",
            words = sampleVocabWords
        )
    }
}
