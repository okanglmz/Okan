package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * ExtracurricularTestsRepository holds comprehensive, curriculum-aligned tests
 * for Extracurricular Levels 1, 2, and 3 (30 questions each = 3 tests of 10 questions).
 *
 * Level 1: Sentence completion (3 tests x 10 questions)
 * Level 2: Word definitions (3 tests x 10 questions)
 * Level 3: Antonyms / Opposites (3 tests x 10 questions)
 */
object ExtracurricularTestsRepository {

    // =========================================================================
    // LEVEL 1: SENTENCE COMPLETION (3 Tests x 10 Questions = 30 Questions)
    // =========================================================================

    private val level1Test1Questions = listOf(
        Grade8TestQuestion(
            id = "lvl1_t1_q1",
            unitTitle = "Sentence Completion",
            questionText = "1. Blue is a ______.",
            optionA = "food",
            optionB = "number",
            optionC = "color",
            optionD = "car",
            correctOption = "C",
            explanation = "Blue (mavi) bir renktir (color).",
            illustrationEmoji = "🔵"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q2",
            unitTitle = "Sentence Completion",
            questionText = "2. Russia is a ______.",
            optionA = "country",
            optionB = "city",
            optionC = "street",
            optionD = "number",
            correctOption = "A",
            explanation = "Russia (Rusya) bir ülkedir (country).",
            illustrationEmoji = "🗺️"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q3",
            unitTitle = "Sentence Completion",
            questionText = "3. Tennis is a ______.",
            optionA = "country",
            optionB = "sport",
            optionC = "fruit",
            optionD = "color",
            correctOption = "B",
            explanation = "Tennis (tenis) bir spordur (sport).",
            illustrationEmoji = "🎾"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q4",
            unitTitle = "Sentence Completion",
            questionText = "4. An apple is a ______.",
            optionA = "fruit",
            optionB = "number",
            optionC = "language",
            optionD = "color",
            correctOption = "A",
            explanation = "An apple (elma) bir meyvedir (fruit).",
            illustrationEmoji = "🍎"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q5",
            unitTitle = "Sentence Completion",
            questionText = "5. A rose is a ______.",
            optionA = "food",
            optionB = "number",
            optionC = "plant",
            optionD = "car",
            correctOption = "C",
            explanation = "A rose (gül) bir bitkidir / çiçektir (plant).",
            illustrationEmoji = "🌹"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q6",
            unitTitle = "Sentence Completion",
            questionText = "6. English is a ______.",
            optionA = "city",
            optionB = "sport",
            optionC = "number",
            optionD = "language",
            correctOption = "D",
            explanation = "English (İngilizce) bir dildir (language).",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q7",
            unitTitle = "Sentence Completion",
            questionText = "7. Five is a ______.",
            optionA = "color",
            optionB = "number",
            optionC = "city",
            optionD = "language",
            correctOption = "B",
            explanation = "Five (beş) bir sayıdır (number).",
            illustrationEmoji = "5️⃣"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q8",
            unitTitle = "Sentence Completion",
            questionText = "8. A dog is ______.",
            optionA = "a color",
            optionB = "a country",
            optionC = "a city",
            optionD = "an animal",
            correctOption = "D",
            explanation = "A dog (köpek) bir hayvandır (an animal).",
            illustrationEmoji = "🐶"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q9",
            unitTitle = "Sentence Completion",
            questionText = "9. Los Angeles is a ______.",
            optionA = "number",
            optionB = "city",
            optionC = "color",
            optionD = "language",
            correctOption = "B",
            explanation = "Los Angeles bir şehirdir (city).",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "lvl1_t1_q10",
            unitTitle = "Sentence Completion",
            questionText = "10. Mr. Jones is a ______.",
            optionA = "number",
            optionB = "city",
            optionC = "language",
            optionD = "man",
            correctOption = "D",
            explanation = "Mr. Jones bir erkektir (man).",
            illustrationEmoji = "👨"
        )
    )

    private val level1Test2Questions = listOf(
        Grade8TestQuestion(
            id = "lvl1_t2_q1",
            unitTitle = "Sentence Completion",
            questionText = "1. Twenty-two is a ______.",
            optionA = "food",
            optionB = "number",
            optionC = "color",
            optionD = "car",
            correctOption = "B",
            explanation = "Twenty-two (22) bir sayıdır (number).",
            illustrationEmoji = "🔢"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q2",
            unitTitle = "Sentence Completion",
            questionText = "2. Baseball is a ______.",
            optionA = "country",
            optionB = "city",
            optionC = "sport",
            optionD = "vegetable",
            correctOption = "C",
            explanation = "Baseball (beyzbol) bir spordur (sport).",
            illustrationEmoji = "⚾"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q3",
            unitTitle = "Sentence Completion",
            questionText = "3. Italy is a ______.",
            optionA = "country",
            optionB = "sport",
            optionC = "city",
            optionD = "color",
            correctOption = "A",
            explanation = "Italy (İtalya) bir ülkedir (country).",
            illustrationEmoji = "🇮🇹"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q4",
            unitTitle = "Sentence Completion",
            questionText = "4. Green is a ______.",
            optionA = "fruit",
            optionB = "language",
            optionC = "number",
            optionD = "color",
            correctOption = "D",
            explanation = "Green (yeşil) bir renktir (color).",
            illustrationEmoji = "🟢"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q5",
            unitTitle = "Sentence Completion",
            questionText = "5. A banana is a ______.",
            optionA = "man",
            optionB = "fruit",
            optionC = "number",
            optionD = "language",
            correctOption = "B",
            explanation = "A banana (muz) bir meyvedir (fruit).",
            illustrationEmoji = "🍌"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q6",
            unitTitle = "Sentence Completion",
            questionText = "6. Spanish is a ______.",
            optionA = "country",
            optionB = "number",
            optionC = "woman",
            optionD = "language",
            correctOption = "D",
            explanation = "Spanish (İspanyolca) bir dildir (language).",
            illustrationEmoji = "🇪🇸"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q7",
            unitTitle = "Sentence Completion",
            questionText = "7. A lion is ______.",
            optionA = "a city",
            optionB = "an animal",
            optionC = "a vegetable",
            optionD = "a child",
            correctOption = "B",
            explanation = "A lion (aslan) bir hayvandır (an animal).",
            illustrationEmoji = "🦁"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q8",
            unitTitle = "Sentence Completion",
            questionText = "8. Paris is a ______.",
            optionA = "food",
            optionB = "language",
            optionC = "number",
            optionD = "city",
            correctOption = "D",
            explanation = "Paris bir şehirdir (city).",
            illustrationEmoji = "🗼"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q9",
            unitTitle = "Sentence Completion",
            questionText = "9. Gold is a ______.",
            optionA = "metal",
            optionB = "number",
            optionC = "language",
            optionD = "country",
            correctOption = "A",
            explanation = "Gold (altın) değerli bir metaldir (metal).",
            illustrationEmoji = "🪙"
        ),
        Grade8TestQuestion(
            id = "lvl1_t2_q10",
            unitTitle = "Sentence Completion",
            questionText = "10. Mrs. Lily is a ______.",
            optionA = "street",
            optionB = "child",
            optionC = "language",
            optionD = "woman",
            correctOption = "D",
            explanation = "Mrs. Lily bir kadındır (woman).",
            illustrationEmoji = "👩"
        )
    )

    private val level1Test3Questions = listOf(
        Grade8TestQuestion(
            id = "lvl1_t3_q1",
            unitTitle = "Sentence Completion",
            questionText = "1. Purple and red are ______.",
            optionA = "numbers",
            optionB = "colors",
            optionC = "streets",
            optionD = "men",
            correctOption = "B",
            explanation = "Purple (mor) ve red (kırmızı) renklerdir (colors).",
            illustrationEmoji = "🟣"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q2",
            unitTitle = "Sentence Completion",
            questionText = "2. Five and seventy are ______.",
            optionA = "numbers",
            optionB = "songs",
            optionC = "signs",
            optionD = "letters",
            correctOption = "A",
            explanation = "Five (5) ve seventy (70) sayılardır (numbers).",
            illustrationEmoji = "🔢"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q3",
            unitTitle = "Sentence Completion",
            questionText = "3. Apples and bananas are ______.",
            optionA = "countries",
            optionB = "sports",
            optionC = "languages",
            optionD = "fruits",
            correctOption = "D",
            explanation = "Apples (elmalar) ve bananas (muzlar) meyvelerdir (fruits).",
            illustrationEmoji = "🍎"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q4",
            unitTitle = "Sentence Completion",
            questionText = "4. Carrots and peas are ______.",
            optionA = "sports",
            optionB = "vegetables",
            optionC = "meats",
            optionD = "colors",
            correctOption = "B",
            explanation = "Carrots (havuçlar) ve peas (bezelyeler) sebzelerdir (vegetables).",
            illustrationEmoji = "🥕"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q5",
            unitTitle = "Sentence Completion",
            questionText = "5. Milk and water are ______.",
            optionA = "foods",
            optionB = "drinks",
            optionC = "languages",
            optionD = "cities",
            correctOption = "B",
            explanation = "Milk (süt) ve water (su) içeceklerdir (drinks).",
            illustrationEmoji = "🥛"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q6",
            unitTitle = "Sentence Completion",
            questionText = "6. Men and women are ______.",
            optionA = "children",
            optionB = "adults",
            optionC = "languages",
            optionD = "foods",
            correctOption = "B",
            explanation = "Men (erkekler) ve women (kadınlar) yetişkinlerdir (adults).",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q7",
            unitTitle = "Sentence Completion",
            questionText = "7. Boys and girls are ______.",
            optionA = "children",
            optionB = "vegetables",
            optionC = "numbers",
            optionD = "women",
            correctOption = "A",
            explanation = "Boys (erkek çocuklar) ve girls (kız çocuklar) çocuklardır (children).",
            illustrationEmoji = "👧"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q8",
            unitTitle = "Sentence Completion",
            questionText = "8. English and Japanese are ______.",
            optionA = "cities",
            optionB = "streets",
            optionC = "languages",
            optionD = "places",
            correctOption = "C",
            explanation = "English (İngilizce) ve Japanese (Japonca) dillerdir (languages).",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q9",
            unitTitle = "Sentence Completion",
            questionText = "9. Berlin and Havana are ______.",
            optionA = "numbers",
            optionB = "cities",
            optionC = "languages",
            optionD = "colors",
            correctOption = "B",
            explanation = "Berlin ve Havana dünya şehirleridir (cities).",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "lvl1_t3_q10",
            unitTitle = "Sentence Completion",
            questionText = "10. Dogs and cats are ______.",
            optionA = "streets",
            optionB = "children",
            optionC = "numbers",
            optionD = "pets",
            correctOption = "D",
            explanation = "Dogs (köpekler) ve cats (kediler) evcil hayvanlardır (pets).",
            illustrationEmoji = "🐾"
        )
    )

    // =========================================================================
    // LEVEL 2: WORD DEFINITIONS (3 Tests x 10 Questions = 30 Questions)
    // =========================================================================

    private val level2Test1Questions = listOf(
        Grade8TestQuestion(
            id = "lvl2_t1_q1",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "1) APPLE",
            optionA = "a type of fruit",
            optionB = "a type of vegetable",
            optionC = "a type of meat",
            optionD = "",
            correctOption = "A",
            explanation = "An apple is a type of fruit (elma bir meyve türüdür).",
            illustrationEmoji = "🍎"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q2",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "2) BOOK",
            optionA = "something you read",
            optionB = "something you watch",
            optionC = "something you cook",
            optionD = "",
            correctOption = "A",
            explanation = "A book is something you read (kitap okunan bir şeydir).",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q3",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "3) CUP",
            optionA = "used to eat",
            optionB = "used to drink",
            optionC = "used to sleep",
            optionD = "",
            correctOption = "B",
            explanation = "A cup is used to drink (fincan/kupa içmek için kullanılır).",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q4",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "4) RED",
            optionA = "a color",
            optionB = "an animal",
            optionC = "a food",
            optionD = "",
            correctOption = "A",
            explanation = "Red is a color (kırmızı bir renktir).",
            illustrationEmoji = "🔴"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q5",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "5) WET",
            optionA = "not strong",
            optionB = "not dry",
            optionC = "not long",
            optionD = "",
            correctOption = "B",
            explanation = "Wet means not dry (ıslak, kuru olmayan demektir).",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q6",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "6) DOG",
            optionA = "a type of food",
            optionB = "a type of pet",
            optionC = "a type of plant",
            optionD = "",
            correctOption = "B",
            explanation = "A dog is a type of pet (köpek bir evcil hayvan türüdür).",
            illustrationEmoji = "🐶"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q7",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "7) BIG",
            optionA = "something small",
            optionB = "something round",
            optionC = "something large",
            optionD = "",
            correctOption = "C",
            explanation = "Big means something large (büyük, iri olan şeydir).",
            illustrationEmoji = "🐘"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q8",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "8) FAST",
            optionA = "moving quick",
            optionB = "moving slow",
            optionC = "moving straight",
            optionD = "",
            correctOption = "A",
            explanation = "Fast means moving quick (hızlı, çabuk hareket eden demektir).",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q9",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "9) LUNCH",
            optionA = "a morning meal",
            optionB = "a midday meal",
            optionC = "an evening meal",
            optionD = "",
            correctOption = "B",
            explanation = "Lunch is a midday meal (öğle yemeği, gün ortasında yenen yemektir).",
            illustrationEmoji = "🥪"
        ),
        Grade8TestQuestion(
            id = "lvl2_t1_q10",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "10) FIVE",
            optionA = "a number",
            optionB = "a color",
            optionC = "a shape",
            optionD = "",
            correctOption = "A",
            explanation = "Five is a number (beş bir sayıdır).",
            illustrationEmoji = "5️⃣"
        )
    )

    private val level2Test2Questions = listOf(
        Grade8TestQuestion(
            id = "lvl2_t2_q1",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "1) FAR",
            optionA = "a short way",
            optionB = "a small way",
            optionC = "a long way",
            optionD = "",
            correctOption = "C",
            explanation = "Far means a long way (uzak, uzun bir mesafe demektir).",
            illustrationEmoji = "🛤️"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q2",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "2) HOT",
            optionA = "something very warm",
            optionB = "something very cool",
            optionC = "something very new",
            optionD = "",
            correctOption = "A",
            explanation = "Hot means something very warm (sıcak demektir).",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q3",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "3) ARM",
            optionA = "a part of the body",
            optionB = "a part of a house",
            optionC = "a type of food",
            optionD = "",
            correctOption = "A",
            explanation = "An arm is a part of the body (kol vücudun bir bölümüdür).",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q4",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "4) CHILD",
            optionA = "an old person",
            optionB = "a young person",
            optionC = "an elderly person",
            optionD = "",
            correctOption = "B",
            explanation = "A child is a young person (çocuk, genç/küçük insandır).",
            illustrationEmoji = "🧒"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q5",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "5) MIX",
            optionA = "to make new",
            optionB = "to bring together",
            optionC = "to cook",
            optionD = "",
            correctOption = "B",
            explanation = "Mix means to bring together (karıştırmak, bir araya getirmektir).",
            illustrationEmoji = "🥣"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q6",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "6) CHAIR",
            optionA = "something you run in",
            optionB = "something you sit in",
            optionC = "something you sleep in",
            optionD = "",
            correctOption = "B",
            explanation = "A chair is something you sit in (sandalye oturulan eşyadır).",
            illustrationEmoji = "🪑"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q7",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "7) SHOES",
            optionA = "something you cook",
            optionB = "something you read",
            optionC = "something you wear",
            optionD = "",
            correctOption = "C",
            explanation = "Shoes are something you wear (ayakkabı giyilen bir giysidir).",
            illustrationEmoji = "👟"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q8",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "8) DINNER",
            optionA = "a morning meal",
            optionB = "an evening meal",
            optionC = "a midday meal",
            optionD = "",
            correctOption = "B",
            explanation = "Dinner is an evening meal (akşam yemeğidir).",
            illustrationEmoji = "🍲"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q9",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "9) SCHOOL",
            optionA = "a place to learn",
            optionB = "a place to swim",
            optionC = "a place to sleep",
            optionD = "",
            correctOption = "A",
            explanation = "School is a place to learn (okul öğrenme mekanıdır).",
            illustrationEmoji = "🏫"
        ),
        Grade8TestQuestion(
            id = "lvl2_t2_q10",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "10) COOK",
            optionA = "to make clothes",
            optionB = "to read books",
            optionC = "to make a meal",
            optionD = "",
            correctOption = "C",
            explanation = "To cook means to make a meal (yemek pişirmektir).",
            illustrationEmoji = "🍳"
        )
    )

    private val level2Test3Questions = listOf(
        Grade8TestQuestion(
            id = "lvl2_t3_q1",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "1) MOVIE",
            optionA = "something you read",
            optionB = "something you watch",
            optionC = "something you play",
            optionD = "",
            correctOption = "B",
            explanation = "A movie is something you watch (film izlenen bir eserdir).",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q2",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "2) MILK",
            optionA = "something you eat",
            optionB = "something you drink",
            optionC = "something you play",
            optionD = "",
            correctOption = "B",
            explanation = "Milk is something you drink (süt içilen bir içecektir).",
            illustrationEmoji = "🥛"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q3",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "3) PEN",
            optionA = "something you write with",
            optionB = "something you cook with",
            optionC = "something you read with",
            optionD = "",
            correctOption = "A",
            explanation = "A pen is something you write with (kalem ile yazı yazılır).",
            illustrationEmoji = "🖊️"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q4",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "4) TALL",
            optionA = "not small",
            optionB = "not big",
            optionC = "not short",
            optionD = "",
            correctOption = "C",
            explanation = "Tall means not short (uzun boylu, kısa olmayan demektir).",
            illustrationEmoji = "🦒"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q5",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "5) LIGHT",
            optionA = "something that helps you sleep",
            optionB = "something that helps you eat",
            optionC = "something that helps you see",
            optionD = "",
            correctOption = "C",
            explanation = "Light helps you see (ışık görmeyi sağlar).",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q6",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "6) YELLOW",
            optionA = "a color",
            optionB = "a shape",
            optionC = "a number",
            optionD = "",
            correctOption = "A",
            explanation = "Yellow is a color (sarı bir renktir).",
            illustrationEmoji = "🟡"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q7",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "7) SQUARE",
            optionA = "a color",
            optionB = "a letter",
            optionC = "a shape",
            optionD = "",
            correctOption = "C",
            explanation = "A square is a shape (kare geometrik bir şekildir).",
            illustrationEmoji = "🟩"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q8",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "8) BANANA",
            optionA = "a vegetable",
            optionB = "a fruit",
            optionC = "a drink",
            optionD = "",
            correctOption = "B",
            explanation = "A banana is a fruit (muz bir meyvedir).",
            illustrationEmoji = "🍌"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q9",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "9) CAR",
            optionA = "something you drive",
            optionB = "something you eat",
            optionC = "something you learn",
            optionD = "",
            correctOption = "A",
            explanation = "A car is something you drive (araba sürülen bir taşıttır).",
            illustrationEmoji = "🚗"
        ),
        Grade8TestQuestion(
            id = "lvl2_t3_q10",
            unitTitle = "Word Definitions",
            promptText = "Choose the correct definition for the word:",
            questionText = "10) MOTHER",
            optionA = "a man who has a child",
            optionB = "a woman who has a child",
            optionC = "a young girl",
            optionD = "",
            correctOption = "B",
            explanation = "A mother is a woman who has a child (anne çocuğu olan kadındır).",
            illustrationEmoji = "👩‍👧"
        )
    )

    // =========================================================================
    // LEVEL 3: ANTONYMS / OPPOSITES (3 Tests x 10 Questions = 30 Questions)
    // =========================================================================

    private val level3Test1Questions = listOf(
        Grade8TestQuestion(
            id = "lvl3_t1_q1",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "1. UP",
            optionA = "down",
            optionB = "above",
            optionC = "inside",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'up' (yukarı) is 'down' (aşağı).",
            illustrationEmoji = "⬆️"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q2",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "2. GIVE",
            optionA = "share",
            optionB = "take",
            optionC = "release",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'give' (vermek) is 'take' (almak).",
            illustrationEmoji = "🎁"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q3",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "3. LARGE",
            optionA = "huge",
            optionB = "big",
            optionC = "small",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'large' (büyük) is 'small' (küçük).",
            illustrationEmoji = "🐘"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q4",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "4. UNHAPPY",
            optionA = "glad",
            optionB = "sad",
            optionC = "calm",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'unhappy' (mutsuz) is 'glad' (mutlu / sevinçli).",
            illustrationEmoji = "😊"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q5",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "5. ANGER",
            optionA = "happiness",
            optionB = "rage",
            optionC = "stupidity",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'anger' (öfke) is 'happiness' (mutluluk / huzur).",
            illustrationEmoji = "🕊️"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q6",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "6. MIDNIGHT",
            optionA = "evening",
            optionB = "noon",
            optionC = "yesterday",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'midnight' (gece yarısı) is 'noon' (öğle vakti).",
            illustrationEmoji = "🕛"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q7",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "7. FAT",
            optionA = "short",
            optionB = "thick",
            optionC = "skinny",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'fat' (şişman) is 'skinny' (zayıf / ince).",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q8",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "8. BUY",
            optionA = "sell",
            optionB = "have",
            optionC = "hold",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'buy' (satın almak) is 'sell' (satmak).",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q9",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "9. QUIT",
            optionA = "stop",
            optionB = "end",
            optionC = "start",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'quit' (bırakmak / vazgeçmek) is 'start' (başlamak).",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "lvl3_t1_q10",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "10. TIGHT",
            optionA = "free",
            optionB = "loose",
            optionC = "firm",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'tight' (sıkı / dar) is 'loose' (gevşek / bol).",
            illustrationEmoji = "👖"
        )
    )

    private val level3Test2Questions = listOf(
        Grade8TestQuestion(
            id = "lvl3_t2_q1",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "1. LIVE",
            optionA = "become",
            optionB = "exist",
            optionC = "die",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'live' (yaşamak) is 'die' (ölmek).",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q2",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "2. ALIKE",
            optionA = "different",
            optionB = "same",
            optionC = "usual",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'alike' (benzer / aynı) is 'different' (farklı).",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q3",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "3. PRETTY",
            optionA = "mean",
            optionB = "lovely",
            optionC = "ugly",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'pretty' (güzel / sevimli) is 'ugly' (çirkin).",
            illustrationEmoji = "🌸"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q4",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "4. NOTHING",
            optionA = "everything",
            optionB = "anybody",
            optionC = "something",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'nothing' (hiçbir şey) is 'everything' (her şey).",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q5",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "5. OLD",
            optionA = "aged",
            optionB = "used",
            optionC = "young",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'old' (yaşlı) is 'young' (genç).",
            illustrationEmoji = "👴"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q6",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "6. HIGHER",
            optionA = "taller",
            optionB = "lower",
            optionC = "smaller",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'higher' (daha yüksek) is 'lower' (daha alçak).",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q7",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "7. SICK",
            optionA = "healthy",
            optionB = "ill",
            optionC = "poor",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'sick' (hasta) is 'healthy' (sağlıklı).",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q8",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "8. WEIRD",
            optionA = "normal",
            optionB = "odd",
            optionC = "strange",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'weird' (tuhaf / garip) is 'normal' (olağan / normal).",
            illustrationEmoji = "🧩"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q9",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "9. GATHER",
            optionA = "combine",
            optionB = "separate",
            optionC = "group",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'gather' (toplamak / biriktirmek) is 'separate' (ayırmak / dağıtmak).",
            illustrationEmoji = "📦"
        ),
        Grade8TestQuestion(
            id = "lvl3_t2_q10",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "10. HORRIBLE",
            optionA = "excellent",
            optionB = "terrible",
            optionC = "scary",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'horrible' (berbat / korkunç) is 'excellent' (harika / mükemmel).",
            illustrationEmoji = "⭐"
        )
    )

    private val level3Test3Questions = listOf(
        Grade8TestQuestion(
            id = "lvl3_t3_q1",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "1. OFTEN",
            optionA = "never",
            optionB = "usually",
            optionC = "regularly",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'often' (sık sık) is 'never' (asla / hiçbir zaman).",
            illustrationEmoji = "⏰"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q2",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "2. TINY",
            optionA = "small",
            optionB = "short",
            optionC = "huge",
            optionD = "",
            correctOption = "C",
            explanation = "The opposite of 'tiny' (minicik) is 'huge' (kocaman / devasa).",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q3",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "3. PART",
            optionA = "slice",
            optionB = "whole",
            optionC = "piece",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'part' (parça / kısım) is 'whole' (bütün / tümü).",
            illustrationEmoji = "🥧"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q4",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "4. SILLY",
            optionA = "wise",
            optionB = "dumb",
            optionC = "sad",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'silly' (aptalca / şapşal) is 'wise' (bilge / akıllı).",
            illustrationEmoji = "🦉"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q5",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "5. DIFFICULTY",
            optionA = "trouble",
            optionB = "ease",
            optionC = "enjoyment",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'difficulty' (zorluk) is 'ease' (kolaylık).",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q6",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "6. RUDE",
            optionA = "polite",
            optionB = "kind",
            optionC = "awful",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'rude' (kaba) is 'polite' (kibar / nazik).",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q7",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "7. SURE",
            optionA = "positive",
            optionB = "uncertain",
            optionC = "definite",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'sure' (emin / kesin) is 'uncertain' (belirsiz / şüpheli).",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q8",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "8. VISIT",
            optionA = "leave",
            optionB = "welcome",
            optionC = "travel",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'visit' (ziyaret etmek / gelmek) is 'leave' (ayrılmak / gitmek).",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q9",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "9. DISLIKE",
            optionA = "hate",
            optionB = "love",
            optionC = "avoid",
            optionD = "",
            correctOption = "B",
            explanation = "The opposite of 'dislike' (hoşlanmamak) is 'love' (sevmek / bayılmak).",
            illustrationEmoji = "❤️"
        ),
        Grade8TestQuestion(
            id = "lvl3_t3_q10",
            unitTitle = "Antonyms (Opposites)",
            promptText = "Choose the correct antonym (opposite):",
            questionText = "10. SEVERAL",
            optionA = "none",
            optionB = "many",
            optionC = "some",
            optionD = "",
            correctOption = "A",
            explanation = "The opposite of 'several' (birkaç tane) is 'none' (hiç / sıfır).",
            illustrationEmoji = "🔢"
        )
    )

    val level1Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Sentence Completion",
            description = "Temel Cümle Tamamlama Denemesi (10 Soru)",
            questions = level1Test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Sentence Completion",
            description = "Temel Cümle Tamamlama Denemesi (10 Soru)",
            questions = level1Test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3: Sentence Completion",
            description = "Çoğul & Grup Cümle Tamamlama Denemesi (10 Soru)",
            questions = level1Test3Questions
        )
    )

    val level2Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Word Definitions",
            description = "Kelime Tanımları ve Anlam Testi (10 Soru)",
            questions = level2Test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Word Definitions",
            description = "Eşyalar, Fiiller & Mekan Tanımları (10 Soru)",
            questions = level2Test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3: Word Definitions",
            description = "Kavramlar, İfadeler ve Sıfat Tanımları (10 Soru)",
            questions = level2Test3Questions
        )
    )

    val level3Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Antonyms (Zıt Anlamlılar)",
            description = "Zıt Anlamlı Sözcükler Denemesi (10 Soru)",
            questions = level3Test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Antonyms (Zıt Anlamlılar)",
            description = "Zıt Anlamlı Sıfatlar ve Fiiller Denemesi (10 Soru)",
            questions = level3Test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3: Antonyms (Zıt Anlamlılar)",
            description = "Zıt Anlamlı Sözcükler İleri Seviye (10 Soru)",
            questions = level3Test3Questions
        )
    )

    val level5Tests: List<Grade8Test> get() = ExtracurricularLevel5Tests.tests

    fun getTestsForUnit(unit: EnglishUnit?): List<Grade8Test> {
        if (unit == null) return Grade8TestsRepository.allTests
        if (unit.id.startsWith("cefr_") || unit.grade in 201..206) {
            return com.example.data.cefr.CefrActivitiesRepository.getTestsForUnit(unit)
        }
        if (unit.id.contains("yks_past") || unit.id.contains("cikmis")) {
            return YksPastExamsRepository.allTests
        }
        val isNewLevel10OrGrade12 = unit.grade == 110 || unit.id == "g12_tests_unit" || unit.id.startsWith("lvl10_tests") || unit.id.startsWith("g12_tests")
        if (isNewLevel10OrGrade12) {
            return Grade12TestsRepository.allTests
        }
        if (unit.grade in 9..10) {
            return com.example.data.highschool.HighSchoolActivitiesRepository.getTestsForUnit(unit)
        }
        val isAcademicThemes = unit.grade == 109 || unit.grade == 11 || unit.id.startsWith("g11_") || unit.id.startsWith("lvl9_") || unit.id.startsWith("g12_theme_") || (unit.grade == 12 && unit.unitNumber in 1..10)
        if (isAcademicThemes) {
            return ThemeTestsRepository.getTestsForTheme(unit.unitNumber.coerceIn(1, 8))
        }
        return when (unit.grade) {
            101 -> level1Tests
            102 -> level2Tests
            103 -> level3Tests
            105 -> level5Tests
            8 -> Grade8TestsRepository.allTests
            else -> emptyList()
        }
    }
}
