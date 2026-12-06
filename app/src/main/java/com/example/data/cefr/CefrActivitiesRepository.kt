package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.EnglishUnit
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * Repository providing custom-crafted activities for CEFR topics,
 * including Fill in the Blanks, Test Quiz, and Choose Right Word exercises.
 * Designed to be modular so topics can be configured one by one.
 */
object CefrActivitiesRepository {

    // =========================================================================
    // A1 TOPIC 1: COMMON THINGS ACTIVITIES
    // =========================================================================

    private val a1Topic1BlankFillSentences = listOf(
        BlankFillItem(
            id = "cefr_a1_t1_bf1",
            label = "1.",
            beforeBlank = "A ",
            afterBlank = " is a bag that you carry on your back.",
            correctAnswer = "backpack",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf2",
            label = "2.",
            beforeBlank = "A ",
            afterBlank = " is something that you read.",
            correctAnswer = "book",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf3",
            label = "3.",
            beforeBlank = "A ",
            afterBlank = " is a thing you use to carry money and credit cards.",
            correctAnswer = "wallet",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf4",
            label = "4.",
            beforeBlank = "A ",
            afterBlank = " is something you watch for entertainment.",
            correctAnswer = "TV",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf5",
            label = "5.",
            beforeBlank = "A ",
            afterBlank = " is a place where people live.",
            correctAnswer = "house",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf6",
            label = "6.",
            beforeBlank = "A ",
            afterBlank = " is a vehicle you drive to move from one place to another.",
            correctAnswer = "car",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf7",
            label = "7.",
            beforeBlank = "",
            afterBlank = " are things that you wear on your feet.",
            correctAnswer = "Shoes",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf8",
            label = "8.",
            beforeBlank = "A ",
            afterBlank = " is a machine you use to play games and do work.",
            correctAnswer = "computer",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf9",
            label = "9.",
            beforeBlank = "A ",
            afterBlank = " is something you use to communicate with others.",
            correctAnswer = "mobile phone",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t1_bf10",
            label = "10.",
            beforeBlank = "An ",
            afterBlank = " is an object that protects you from the rain.",
            correctAnswer = "umbrella",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic1TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq1",
            unitTitle = "Common things",
            questionText = "1. A _____ is something you use to open doors.",
            optionA = "notebook",
            optionB = "key",
            optionC = "pen",
            optionD = "bike",
            optionE = "bottle",
            correctOption = "B",
            explanation = "Kapıları açmak için anahtar (key) kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq2",
            unitTitle = "Common things",
            questionText = "2. A _____ of water is a container with water inside.",
            optionA = "notebook",
            optionB = "key",
            optionC = "pen",
            optionD = "bike",
            optionE = "bottle",
            correctOption = "E",
            explanation = "İçinde su olan kap şişedir (bottle).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq3",
            unitTitle = "Common things",
            questionText = "3. A _____ is a book in which we can write or draw things.",
            optionA = "notebook",
            optionB = "key",
            optionC = "pen",
            optionD = "bike",
            optionE = "bottle",
            correctOption = "A",
            explanation = "İçine yazı yazıp çizim yaptığımız şey defterdir (notebook).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq4",
            unitTitle = "Common things",
            questionText = "4. A _____ is a vehicle with two wheels.",
            optionA = "notebook",
            optionB = "key",
            optionC = "pen",
            optionD = "bike",
            optionE = "bottle",
            correctOption = "D",
            explanation = "İki tekerlekli araç bisiklettir (bike).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq5",
            unitTitle = "Common things",
            questionText = "5. A _____ is something that people use to write with.",
            optionA = "notebook",
            optionB = "key",
            optionC = "pen",
            optionD = "bike",
            optionE = "bottle",
            correctOption = "C",
            explanation = "Yazı yazmak için kullanılan gereç kalemdir (pen).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq6",
            unitTitle = "Common things",
            questionText = "6. A _____ is a document you need to travel to different countries.",
            optionA = "watch",
            optionB = "glasses",
            optionC = "passport",
            optionD = "headphones",
            optionE = "hat",
            correctOption = "C",
            explanation = "Farklı ülkelere seyahat ederken gereken resmi belge pasaporttur (passport).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq7",
            unitTitle = "Common things",
            questionText = "7. _____ are things you wear on your eyes to see better.",
            optionA = "watch",
            optionB = "glasses",
            optionC = "passport",
            optionD = "headphones",
            optionE = "hat",
            correctOption = "B",
            explanation = "Daha iyi görebilmek için gözümüze taktığımız araç gözlüktür (glasses).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq8",
            unitTitle = "Common things",
            questionText = "8. _____ are things you wear when you want to listen to music.",
            optionA = "watch",
            optionB = "glasses",
            optionC = "passport",
            optionD = "headphones",
            optionE = "hat",
            correctOption = "D",
            explanation = "Müzik dinlemek için kulağa takılan cihaz kulaklıktır (headphones).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq9",
            unitTitle = "Common things",
            questionText = "9. A _____ is something that you wear on your head.",
            optionA = "watch",
            optionB = "glasses",
            optionC = "passport",
            optionD = "headphones",
            optionE = "hat",
            correctOption = "E",
            explanation = "Kafamıza güneşten veya soğuktan korunmak için taktığımız şey şapkadır (hat).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t1_tq10",
            unitTitle = "Common things",
            questionText = "10. A _____ is something you wear to see the time.",
            optionA = "watch",
            optionB = "glasses",
            optionC = "passport",
            optionD = "headphones",
            optionE = "hat",
            correctOption = "A",
            explanation = "Zamanı öğrenmek için kolumuza taktığımız araç saattir (watch).",
            illustrationEmoji = ""
        )
    )

    private val a1Topic1InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "I live in a big ",
            optionA = "house",
            optionB = "car",
            correctOption = "house",
            suffix = " with my family.",
            emoji = "🏠",
            promptHint = "ev"
        ),
        InlineChoiceItem(
            prefix = "He drives an expensive ",
            optionA = "bike",
            optionB = "car",
            correctOption = "car",
            suffix = " to work every day.",
            emoji = "🚗",
            promptHint = "araba"
        ),
        InlineChoiceItem(
            prefix = "I ride my ",
            optionA = "bike",
            optionB = "book",
            correctOption = "bike",
            suffix = " in the park on weekends.",
            emoji = "🚲",
            promptHint = "bisiklet"
        ),
        InlineChoiceItem(
            prefix = "I like to read an interesting ",
            optionA = "book",
            optionB = "pen",
            correctOption = "book",
            suffix = " before sleeping.",
            emoji = "📖",
            promptHint = "kitap"
        ),
        InlineChoiceItem(
            prefix = "I use a blue ",
            optionA = "notebook",
            optionB = "pen",
            correctOption = "pen",
            suffix = " to write notes at school.",
            emoji = "🖊️",
            promptHint = "tükenmez kalem"
        ),
        InlineChoiceItem(
            prefix = "I write and draw pictures in my ",
            optionA = "notebook",
            optionB = "backpack",
            correctOption = "notebook",
            suffix = ".",
            emoji = "📓",
            promptHint = "defter"
        ),
        InlineChoiceItem(
            prefix = "I carry my heavy school books in a ",
            optionA = "backpack",
            optionB = "watch",
            correctOption = "backpack",
            suffix = ".",
            emoji = "🎒",
            promptHint = "sırt çantası"
        ),
        InlineChoiceItem(
            prefix = "I wear a stylish ",
            optionA = "watch",
            optionB = "shoes",
            correctOption = "watch",
            suffix = " on my wrist.",
            emoji = "⌚",
            promptHint = "kol saati"
        ),
        InlineChoiceItem(
            prefix = "I use a modern ",
            optionA = "computer",
            optionB = "TV",
            correctOption = "computer",
            suffix = " to play games.",
            emoji = "💻",
            promptHint = "bilgisayar"
        ),
        InlineChoiceItem(
            prefix = "I put on my ",
            optionA = "headphones",
            optionB = "glasses",
            correctOption = "headphones",
            suffix = " to listen to music.",
            emoji = "🎧",
            promptHint = "kulaklık"
        )
    )

    // =========================================================================
    // A1 TOPIC 2: COMMON VERBS AND VERB PHRASES ACTIVITIES
    // =========================================================================

    // Blank Fill Exercise 1: Sentences
    private val a1Topic2BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t2_bf1_1",
            label = "1.",
            beforeBlank = "I ",
            afterBlank = " my friends to talk to them.",
            correctAnswer = "call",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_2",
            label = "2.",
            beforeBlank = "My wife and I always ",
            afterBlank = " dinner together.",
            correctAnswer = "cook",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_3",
            label = "3.",
            beforeBlank = "I ",
            afterBlank = " exercise three times a week.",
            correctAnswer = "do",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_4",
            label = "4.",
            beforeBlank = "We ",
            afterBlank = " on vacation in the summer.",
            correctAnswer = "go",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_5",
            label = "5.",
            beforeBlank = "My wife ",
            afterBlank = " to bed very early.",
            correctAnswer = "goes",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_6",
            label = "6.",
            beforeBlank = "I go to ",
            afterBlank = " by bus.",
            correctAnswer = "work",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_7",
            label = "7.",
            beforeBlank = "My wife always ",
            afterBlank = " a cup of coffee before work.",
            correctAnswer = "drinks",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_8",
            label = "8.",
            beforeBlank = "I ",
            afterBlank = " the guitar in a band.",
            correctAnswer = "play",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_9",
            label = "9.",
            beforeBlank = "I always ",
            afterBlank = " to music in my car.",
            correctAnswer = "listen",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf1_10",
            label = "10.",
            beforeBlank = "My son ",
            afterBlank = " football every weekend.",
            correctAnswer = "plays",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic2BlankFill1WordBank = listOf(
        "call", "cook", "do", "go", "goes", "work", "drinks", "play", "listen", "plays"
    ).shuffled()

    // Blank Fill Exercise 2: Story / Connected Passage
    // cook – do – go(x2) – have – listen – play(x2) – read – watch
    private val a1Topic2BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t2_bf2_1",
            label = "1.",
            beforeBlank = "Every morning, I wake up early and ",
            afterBlank = " to work.",
            correctAnswer = "go",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_2",
            label = "2.",
            beforeBlank = "Before leaving, I always ",
            afterBlank = " a cup of coffee to start my day.",
            correctAnswer = "have",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_3",
            label = "3.",
            beforeBlank = "After work, I like to ",
            afterBlank = " some exercise to stay healthy.",
            correctAnswer = "do",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_4",
            label = "4.",
            beforeBlank = "Sometimes, I ",
            afterBlank = " football with my friends in the park",
            correctAnswer = "play",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_5",
            label = "5.",
            beforeBlank = "and other times, I ",
            afterBlank = " the guitar at home to relax.",
            correctAnswer = "play",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_6",
            label = "6.",
            beforeBlank = "In the evenings, I usually ",
            afterBlank = " to bed around 10:30 pm.",
            correctAnswer = "go",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_7",
            label = "7.",
            beforeBlank = "Before sleeping, I often ",
            afterBlank = " a book.",
            correctAnswer = "read",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_8",
            label = "8.",
            beforeBlank = "On weekends, I spend time with my family. We often ",
            afterBlank = " dinner together",
            correctAnswer = "cook",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_9",
            label = "9.",
            beforeBlank = "while we ",
            afterBlank = " to music.",
            correctAnswer = "listen",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t2_bf2_10",
            label = "10.",
            beforeBlank = "Then, we eat and we ",
            afterBlank = " TV.",
            correctAnswer = "watch",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic2BlankFill2WordBank = listOf(
        "cook", "do", "go", "go", "have", "listen", "play", "play", "read", "watch"
    ).shuffled()

    // Test Quiz for Topic 2
    private val a1Topic2TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq1",
            unitTitle = "Common verbs and verb phrases",
            questionText = "1. We _____ dinner at 6 pm.",
            optionA = "plays",
            optionB = "read",
            optionC = "studies",
            optionD = "have",
            optionE = "send",
            correctOption = "D",
            explanation = "Akşam yemeği yemek için 'have dinner' ifadesi kullanılır: 'We have dinner at 6 pm.'",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq2",
            unitTitle = "Common verbs and verb phrases",
            questionText = "2. My son _____ video games at weekends.",
            optionA = "plays",
            optionB = "read",
            optionC = "studies",
            optionD = "have",
            optionE = "send",
            correctOption = "A",
            explanation = "'My son' (he) tekil özne olduğu için geniş zamanda fiil -s takısı alır: 'My son plays video games'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq3",
            unitTitle = "Common verbs and verb phrases",
            questionText = "3. My children often _____ books and comics.",
            optionA = "plays",
            optionB = "read",
            optionC = "studies",
            optionD = "have",
            optionE = "send",
            correctOption = "B",
            explanation = "Çoğul özne (my children) ile 'read' fiili yalın kullanılır: 'My children often read books and comics'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq4",
            unitTitle = "Common verbs and verb phrases",
            questionText = "4. When I _____ a text to my friend, he never replies.",
            optionA = "plays",
            optionB = "read",
            optionC = "studies",
            optionD = "have",
            optionE = "send",
            correctOption = "E",
            explanation = "Mesaj göndermek anlamında 'send a text' kullanılır: 'When I send a text to my friend...'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq5",
            unitTitle = "Common verbs and verb phrases",
            questionText = "5. Our French friend _____ English.",
            optionA = "plays",
            optionB = "read",
            optionC = "studies",
            optionD = "have",
            optionE = "send",
            correctOption = "C",
            explanation = "'Our French friend' 3. tekil şahıs olduğu için 'study' fiili 'studies' olur: 'studies English'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq6",
            unitTitle = "Common verbs and verb phrases",
            questionText = "6. We _____ lots of photos when we go on holiday.",
            optionA = "take",
            optionB = "watch",
            optionC = "visit",
            optionD = "wear",
            optionE = "send",
            correctOption = "A",
            explanation = "Tatillerde fotoğraf çekmek için 'take photos' ifadesi kullanılır: 'We take lots of photos'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq7",
            unitTitle = "Common verbs and verb phrases",
            questionText = "7. When we _____ museums, my son is bored.",
            optionA = "take",
            optionB = "watch",
            optionC = "visit",
            optionD = "wear",
            optionE = "send",
            correctOption = "C",
            explanation = "Müzeleri ziyaret etmek / gezmek için 'visit museums' ifadesi kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq8",
            unitTitle = "Common verbs and verb phrases",
            questionText = "8. We don't _____ TV very often.",
            optionA = "take",
            optionB = "watch",
            optionC = "visit",
            optionD = "wear",
            optionE = "send",
            correctOption = "B",
            explanation = "Televizyon izlemek için 'watch TV' kullanılır: 'We don't watch TV very often'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq9",
            unitTitle = "Common verbs and verb phrases",
            questionText = "9. I _____ glasses.",
            optionA = "take",
            optionB = "watch",
            optionC = "visit",
            optionD = "wear",
            optionE = "send",
            correctOption = "D",
            explanation = "Gözlük takmak/kullanmak için 'wear glasses' fiili kullanılır: 'I wear glasses'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t2_tq10",
            unitTitle = "Common verbs and verb phrases",
            questionText = "10. I hardly ever _____ emails.",
            optionA = "take",
            optionB = "watch",
            optionC = "visit",
            optionD = "wear",
            optionE = "send",
            correctOption = "E",
            explanation = "E-posta göndermek için 'send emails' kullanılır: 'I hardly ever send emails'.",
            illustrationEmoji = ""
        )
    )

    // Choose Right Word for Topic 2
    private val a1Topic2InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "She often ",
            optionA = "calls",
            optionB = "visits",
            correctOption = "calls",
            suffix = " her friends on the phone to chat.",
            emoji = "📞",
            promptHint = "aramak (telefonla)"
        ),
        InlineChoiceItem(
            prefix = "My wife and I always ",
            optionA = "cook",
            optionB = "drink",
            correctOption = "cook",
            suffix = " a delicious dinner together.",
            emoji = "🍳",
            promptHint = "yemek pişirmek"
        ),
        InlineChoiceItem(
            prefix = "She does ",
            optionA = "exercise",
            optionB = "photos",
            correctOption = "exercise",
            suffix = " three times a week to stay fit.",
            emoji = "🏃",
            promptHint = "egzersiz yapmak"
        ),
        InlineChoiceItem(
            prefix = "We go on ",
            optionA = "vacation",
            optionB = "bed",
            correctOption = "vacation",
            suffix = " every summer to enjoy the sea.",
            emoji = "🏖️",
            promptHint = "tatile gitmek"
        ),
        InlineChoiceItem(
            prefix = "He goes to ",
            optionA = "work",
            optionB = "dinner",
            correctOption = "work",
            suffix = " very early by train.",
            emoji = "💼",
            promptHint = "işe gitmek"
        ),
        InlineChoiceItem(
            prefix = "For breakfast, she ",
            optionA = "drinks",
            optionB = "watches",
            correctOption = "drinks",
            suffix = " a cup of fresh coffee.",
            emoji = "☕",
            promptHint = "içmek"
        ),
        InlineChoiceItem(
            prefix = "She puts on headphones and ",
            optionA = "listens",
            optionB = "studies",
            correctOption = "listens",
            suffix = " to music in her room.",
            emoji = "🎧",
            promptHint = "müzik dinlemek"
        ),
        InlineChoiceItem(
            prefix = "He plays the ",
            optionA = "guitar",
            optionB = "museum",
            correctOption = "guitar",
            suffix = " as an enjoyable hobby.",
            emoji = "🎸",
            promptHint = "gitar çalmak"
        ),
        InlineChoiceItem(
            prefix = "Sometimes she calls and sometimes she ",
            optionA = "sends",
            optionB = "wears",
            correctOption = "sends",
            suffix = " a quick text message.",
            emoji = "💬",
            promptHint = "mesaj göndermek"
        ),
        InlineChoiceItem(
            prefix = "He is very happy when he ",
            optionA = "visits",
            optionB = "reads",
            correctOption = "visits",
            suffix = " a famous museum.",
            emoji = "🏛️",
            promptHint = "müze ziyaret etmek"
        )
    )

    // =========================================================================
    // A1 TOPIC 3: FAMILY AND RELATIVES ACTIVITIES
    // =========================================================================

    // Blank Fill Exercise
    private val a1Topic3BlankFillSentences = listOf(
        BlankFillItem(
            id = "cefr_a1_t3_bf1",
            label = "1.",
            beforeBlank = "My mother's sister is my ",
            afterBlank = ".",
            correctAnswer = "aunt",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf2",
            label = "2.",
            beforeBlank = "My mother's brother is my ",
            afterBlank = ".",
            correctAnswer = "uncle",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf3",
            label = "3.",
            beforeBlank = "My father's mother is my ",
            afterBlank = ".",
            correctAnswer = "grandmother",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf4",
            label = "4.",
            beforeBlank = "My uncle's child is my ",
            afterBlank = ".",
            correctAnswer = "cousin",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf5",
            label = "5.",
            beforeBlank = "My sister's husband is my ",
            afterBlank = ".",
            correctAnswer = "brother-in-law",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf6",
            label = "6.",
            beforeBlank = "My sister's daughter is my ",
            afterBlank = ".",
            correctAnswer = "niece",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf7",
            label = "7.",
            beforeBlank = "My brother's son is my ",
            afterBlank = ".",
            correctAnswer = "nephew",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf8",
            label = "8.",
            beforeBlank = "The woman I am married to is my ",
            afterBlank = ".",
            correctAnswer = "wife",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf9",
            label = "9.",
            beforeBlank = "My father is my mother's ",
            afterBlank = ".",
            correctAnswer = "husband",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t3_bf10",
            label = "10.",
            beforeBlank = "My female sibling is my ",
            afterBlank = ".",
            correctAnswer = "sister",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic3BlankFillWordBank = listOf(
        "aunt", "uncle", "grandmother", "cousin", "brother-in-law",
        "niece", "nephew", "wife", "husband", "sister"
    ).shuffled()

    // Test Quiz for Topic 3
    private val a1Topic3TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq1",
            unitTitle = "Family and relatives",
            questionText = "1. Your mother and father are your _____.",
            optionA = "parents",
            optionB = "children",
            optionC = "cousins",
            optionD = "grandparents",
            optionE = "siblings",
            correctOption = "A",
            explanation = "Anne ve babamıza birlikte 'parents' (ebeveyn) denir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq2",
            unitTitle = "Family and relatives",
            questionText = "2. Your father's brother is your _____.",
            optionA = "nephew",
            optionB = "brother-in-law",
            optionC = "uncle",
            optionD = "cousin",
            optionE = "grandfather",
            correctOption = "C",
            explanation = "Babanızın erkek kardeşi amcanızdır (uncle).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq3",
            unitTitle = "Family and relatives",
            questionText = "3. Your sister's son is your _____.",
            optionA = "niece",
            optionB = "nephew",
            optionC = "cousin",
            optionD = "brother",
            optionE = "grandson",
            correctOption = "B",
            explanation = "Kız kardeşinizin erkek çocuğu sizin erkek yeğeninizdir (nephew).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq4",
            unitTitle = "Family and relatives",
            questionText = "4. Your brother's daughter is your _____.",
            optionA = "niece",
            optionB = "nephew",
            optionC = "daughter",
            optionD = "aunt",
            optionE = "sister",
            correctOption = "A",
            explanation = "Erkek kardeşinizin kız çocuğu sizin kız yeğeninizdir (niece).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq5",
            unitTitle = "Family and relatives",
            questionText = "5. Your aunt's son or daughter is your _____.",
            optionA = "sibling",
            optionB = "nephew",
            optionC = "cousin",
            optionD = "niece",
            optionE = "child",
            correctOption = "C",
            explanation = "Teyzenizin veya halanızın çocuğu sizin kuzeninizdir (cousin).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq6",
            unitTitle = "Family and relatives",
            questionText = "6. A boy or man who has the same parents as you is your _____.",
            optionA = "brother",
            optionB = "sister",
            optionC = "husband",
            optionD = "uncle",
            optionE = "cousin",
            correctOption = "A",
            explanation = "Aynı anne babaya sahip erkek kardeş 'brother' olarak adlandırılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq7",
            unitTitle = "Family and relatives",
            questionText = "7. Your mother's mother is your _____.",
            optionA = "aunt",
            optionB = "grandmother",
            optionC = "mother-in-law",
            optionD = "sister",
            optionE = "niece",
            correctOption = "B",
            explanation = "Annenizin annesi anneanneniz yani büyükannenizdir (grandmother / grandma).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq8",
            unitTitle = "Family and relatives",
            questionText = "8. The man a woman is married to is her _____.",
            optionA = "brother-in-law",
            optionB = "uncle",
            optionC = "nephew",
            optionD = "husband",
            optionE = "father",
            correctOption = "D",
            explanation = "Bir kadının evli olduğu erkek onun kocası / eşidir (husband).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq9",
            unitTitle = "Family and relatives",
            questionText = "9. The daughter of your mother and father is your _____.",
            optionA = "sister",
            optionB = "brother",
            optionC = "aunt",
            optionD = "cousin",
            optionE = "niece",
            correctOption = "A",
            explanation = "Anne ve babanızın kız çocuğu sizin kız kardeşinizdir (sister).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t3_tq10",
            unitTitle = "Family and relatives",
            questionText = "10. Your sister is married to John. John is your _____.",
            optionA = "nephew",
            optionB = "brother-in-law",
            optionC = "uncle",
            optionD = "cousin",
            optionE = "father-in-law",
            correctOption = "B",
            explanation = "Kız kardeşinizin eşi sizin eniştenizdir (brother-in-law).",
            illustrationEmoji = ""
        )
    )

    // Choose Right Word for Topic 3
    private val a1Topic3InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "My mother's name is Linda, and I call her ",
            optionA = "Mom",
            optionB = "Dad",
            correctOption = "Mom",
            suffix = ".",
            emoji = "👩",
            promptHint = "anne"
        ),
        InlineChoiceItem(
            prefix = "David and Linda are my ",
            optionA = "parents",
            optionB = "kids",
            correctOption = "parents",
            suffix = ".",
            emoji = "👨‍👩‍👦",
            promptHint = "ebeveyn"
        ),
        InlineChoiceItem(
            prefix = "My sister is married to John. John is my ",
            optionA = "brother-in-law",
            optionB = "nephew",
            correctOption = "brother-in-law",
            suffix = ".",
            emoji = "🤵",
            promptHint = "enişte"
        ),
        InlineChoiceItem(
            prefix = "Sarah is my ",
            optionA = "wife",
            optionB = "sister",
            correctOption = "wife",
            suffix = ", so I am her husband.",
            emoji = "👰",
            promptHint = "eş (kadın)"
        ),
        InlineChoiceItem(
            prefix = "We have two ",
            optionA = "children",
            optionB = "parents",
            correctOption = "children",
            suffix = ": a son and a daughter.",
            emoji = "🧒",
            promptHint = "çocuklar"
        ),
        InlineChoiceItem(
            prefix = "Our son loves to play soccer with his ",
            optionA = "uncle",
            optionB = "niece",
            correctOption = "uncle",
            suffix = " Michael.",
            emoji = "👨",
            promptHint = "amca / dayı"
        ),
        InlineChoiceItem(
            prefix = "My mom's brother is my ",
            optionA = "uncle",
            optionB = "grandfather",
            correctOption = "uncle",
            suffix = ".",
            emoji = "👨",
            promptHint = "dayı"
        ),
        InlineChoiceItem(
            prefix = "Susan is Michael's wife, so she is my ",
            optionA = "aunt",
            optionB = "daughter",
            correctOption = "aunt",
            suffix = ".",
            emoji = "👩",
            promptHint = "yenge / teyze"
        ),
        InlineChoiceItem(
            prefix = "William and Jessica are Michael's kids, so they are my ",
            optionA = "cousins",
            optionB = "siblings",
            correctOption = "cousins",
            suffix = ".",
            emoji = "🧑",
            promptHint = "kuzenler"
        ),
        InlineChoiceItem(
            prefix = "Chloe is my sister's daughter, so she is my ",
            optionA = "niece",
            optionB = "nephew",
            correctOption = "niece",
            suffix = ".",
            emoji = "👧",
            promptHint = "kız yeğen"
        )
    )

    // =========================================================================
    // A1 TOPIC 4: OPPOSITE ADJECTIVES ACTIVITIES
    // =========================================================================

    // Blank Fill Exercise 1
    private val a1Topic4BlankFillSentences1 = listOf(
        BlankFillItem("cefr_a1_t4_bf1_1", "1.", "Adam is tall, but Axel is ", ".", "short"),
        BlankFillItem("cefr_a1_t4_bf1_2", "2.", "Some days I'm happy, and some days I'm ", ".", "sad"),
        BlankFillItem("cefr_a1_t4_bf1_3", "3.", "My uncle is fat, but my cousin is ", ".", "thin"),
        BlankFillItem("cefr_a1_t4_bf1_4", "4.", "I am weak, but my brother is ", ".", "strong"),
        BlankFillItem("cefr_a1_t4_bf1_5", "5.", "My history teacher is young, but my math teacher is ", ".", "old"),
        BlankFillItem("cefr_a1_t4_bf1_6", "6.", "Their garden is beautiful, but their house is ", ".", "ugly"),
        BlankFillItem("cefr_a1_t4_bf1_7", "7.", "They have a big house, but their car is ", ".", "small"),
        BlankFillItem("cefr_a1_t4_bf1_8", "8.", "It was hot yesterday, but today it's ", ".", "cold"),
        BlankFillItem("cefr_a1_t4_bf1_9", "9.", "The rabbit is fast, but the turtle is ", ".", "slow"),
        BlankFillItem("cefr_a1_t4_bf1_10", "10.", "Her cooking is usually good, but today's food is ", ".", "bad")
    )
    private val a1Topic4BlankFill1WordBank = listOf(
        "short", "sad", "thin", "strong", "old", "ugly", "small", "cold", "slow", "bad"
    ).shuffled()

    // Blank Fill Exercise 2
    private val a1Topic4BlankFillSentences2 = listOf(
        BlankFillItem("cefr_a1_t4_bf2_1", "1.", "My glass was full, but now it's ", ".", "empty"),
        BlankFillItem("cefr_a1_t4_bf2_2", "2.", "My backpack is heavy, and your backpack is ", ".", "light"),
        BlankFillItem("cefr_a1_t4_bf2_3", "3.", "The rooms downstairs are dim, but the rooms upstairs are ", ".", "bright"),
        BlankFillItem("cefr_a1_t4_bf2_4", "4.", "A koala is slow, and a kangaroo is ", ".", "fast"),
        BlankFillItem("cefr_a1_t4_bf2_5", "5.", "This restaurant was cheap in the past, but now it's ", ".", "expensive"),
        BlankFillItem("cefr_a1_t4_bf2_6", "6.", "This bed is hard. I want a ", " bed.", "soft"),
        BlankFillItem("cefr_a1_t4_bf2_7", "7.", "This line is very thin. You need to draw a ", " line.", "thick"),
        BlankFillItem("cefr_a1_t4_bf2_8", "8.", "Are these clothes clean or ", "?", "dirty"),
        BlankFillItem("cefr_a1_t4_bf2_9", "9.", "Your soup is cold, but my soup is ", ".", "hot"),
        BlankFillItem("cefr_a1_t4_bf2_10", "10.", "I don't like ", " films, I prefer short films.", "long")
    )
    private val a1Topic4BlankFill2WordBank = listOf(
        "empty", "light", "bright", "fast", "expensive", "soft", "thick", "dirty", "hot", "long"
    ).shuffled()

    // Blank Fill Exercise 3
    private val a1Topic4BlankFillSentences3 = listOf(
        BlankFillItem("cefr_a1_t4_bf3_1", "1.", "The rock is hard, but the pillow is ", ".", "soft"),
        BlankFillItem("cefr_a1_t4_bf3_2", "2.", "The steak is thick, but the paper is ", ".", "thin"),
        BlankFillItem("cefr_a1_t4_bf3_3", "3.", "The cup was full of water, but now it's ", ".", "empty"),
        BlankFillItem("cefr_a1_t4_bf3_4", "4.", "The room was clean, but now it's ", ".", "dirty"),
        BlankFillItem("cefr_a1_t4_bf3_5", "5.", "The sun is bright, but the moon is ", ".", "dim"),
        BlankFillItem("cefr_a1_t4_bf3_6", "6.", "This handbag is expensive, but that handbag is ", ".", "cheap"),
        BlankFillItem("cefr_a1_t4_bf3_7", "7.", "Is it a long story or a ", " story?", "short"),
        BlankFillItem("cefr_a1_t4_bf3_8", "8.", "He's normally happy, but today he looks ", ".", "sad"),
        BlankFillItem("cefr_a1_t4_bf3_9", "9.", "His aunt is ", ", but his uncle is fat.", "thin"),
        BlankFillItem("cefr_a1_t4_bf3_10", "10.", "The new student is ", ", but the teacher is old.", "young")
    )
    private val a1Topic4BlankFill3WordBank = listOf(
        "soft", "thin", "empty", "dirty", "dim", "cheap", "short", "sad", "thin", "young"
    ).shuffled()

    // Test Quiz for Topic 4
    private val a1Topic4TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq1",
            unitTitle = "Opposite adjectives",
            questionText = "1. The opposite of 'happy' is _____.",
            optionA = "sad",
            optionB = "tall",
            optionC = "fat",
            optionD = "slow",
            optionE = "empty",
            correctOption = "A",
            explanation = "'Happy' (mutlu) kelimesinin zıt anlamlısı 'sad' (üzgün) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq2",
            unitTitle = "Opposite adjectives",
            questionText = "2. An elephant is big, but an ant is _____.",
            optionA = "heavy",
            optionB = "small",
            optionC = "tall",
            optionD = "long",
            optionE = "thick",
            correctOption = "B",
            explanation = "'Big' (büyük) kelimesinin zıttı 'small' (küçük) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq3",
            unitTitle = "Opposite adjectives",
            questionText = "3. The coffee is hot, but the ice cream is _____.",
            optionA = "warm",
            optionB = "soft",
            optionC = "cold",
            optionD = "light",
            optionE = "dirty",
            correctOption = "C",
            explanation = "'Hot' (sıcak) sözcüğünün zıt anlamlısı 'cold' (soğuk) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq4",
            unitTitle = "Opposite adjectives",
            questionText = "4. The rock is very heavy, but the feather is _____.",
            optionA = "soft",
            optionB = "light",
            optionC = "thin",
            optionD = "cheap",
            optionE = "weak",
            correctOption = "B",
            explanation = "'Heavy' (ağır) kelimesinin zıttı 'light' (hafif) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq5",
            unitTitle = "Opposite adjectives",
            questionText = "5. The diamond ring is very expensive, but the plastic ring is _____.",
            optionA = "cheap",
            optionB = "ugly",
            optionC = "dim",
            optionD = "hard",
            optionE = "slow",
            correctOption = "A",
            explanation = "'Expensive' (pahalı) kelimesinin zıttı 'cheap' (ucuz) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq6",
            unitTitle = "Opposite adjectives",
            questionText = "6. He exercises every day and lifts weights, so he is very _____.",
            optionA = "weak",
            optionB = "strong",
            optionC = "empty",
            optionD = "dirty",
            optionE = "cold",
            correctOption = "B",
            explanation = "Her gün spor yapan biri güçlüdür (strong). Zıttı 'weak' (güçsüz).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq7",
            unitTitle = "Opposite adjectives",
            questionText = "7. The cushion is soft, but the stone is _____.",
            optionA = "thick",
            optionB = "hard",
            optionC = "bright",
            optionD = "heavy",
            optionE = "clean",
            correctOption = "B",
            explanation = "'Soft' (yumuşak) kelimesinin zıttı 'hard' (sert) kelimesidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq8",
            unitTitle = "Opposite adjectives",
            questionText = "8. There is no light in the room, so it is _____.",
            optionA = "bright",
            optionB = "clean",
            optionC = "dim",
            optionD = "full",
            optionE = "fat",
            correctOption = "C",
            explanation = "Işık olmayan veya az ışıklı yer 'dim' (loş/karanlık) olarak adlandırılır. Zıttı 'bright'.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq9",
            unitTitle = "Opposite adjectives",
            questionText = "9. A cheetah can run 100 km/h; it is very _____.",
            optionA = "fast",
            optionB = "slow",
            optionC = "bad",
            optionD = "short",
            optionE = "heavy",
            correctOption = "A",
            explanation = "Çita çok hızlıdır (fast). Zıttı 'slow' (yavaş).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t4_tq10",
            unitTitle = "Opposite adjectives",
            questionText = "10. Wash your clothes when they are _____.",
            optionA = "clean",
            optionB = "dirty",
            optionC = "empty",
            optionD = "thin",
            optionE = "sweet",
            correctOption = "B",
            explanation = "Giysiler kirli (dirty) olduğunda yıkanmalıdır. Zıttı 'clean' (temiz).",
            illustrationEmoji = ""
        )
    )

    // Choose Right Word - Step 1
    private val a1Topic4InlineChoicesStep1 = listOf(
        InlineChoiceItem("The tortoise walks slowly, but the rabbit runs very ", "fast", "slow", "fast", ".", "🏎️", "hızlı"),
        InlineChoiceItem("The weather is sunny and ", "hot", "cold", "hot", " in July.", "☀️", "sıcak"),
        InlineChoiceItem("The basketball player is 2 meters tall; he is very ", "tall", "short", "tall", ".", "🦒", "uzun boylu"),
        InlineChoiceItem("My grandfather is 92 years old; he is ", "old", "young", "old", ".", "👴", "yaşlı"),
        InlineChoiceItem("Carlos lifts heavy weights easily because he is ", "strong", "weak", "strong", ".", "💪", "güçlü"),
        InlineChoiceItem("The butterfly has colorful wings; it is very ", "beautiful", "ugly", "beautiful", ".", "🌺", "güzel"),
        InlineChoiceItem("The rock is too ", "heavy", "light", "heavy", " to carry alone.", "🪨", "ağır"),
        InlineChoiceItem("Turn on the lamp because this room is too ", "dim", "bright", "dim", ".", "🕯️", "loş / karanlık"),
        InlineChoiceItem("This luxury sports car is very ", "expensive", "cheap", "expensive", ".", "💎", "pahalı"),
        InlineChoiceItem("He drank all the juice, so the glass is now ", "empty", "full", "empty", ".", "🫙", "boş")
    )

    // Choose Right Word - Step 2
    private val a1Topic4InlineChoicesStep2 = listOf(
        InlineChoiceItem("He smiled all day because he was very ", "happy", "sad", "happy", ".", "😊", "mutlu"),
        InlineChoiceItem("Peter cannot reach the top shelf because he is ", "short", "tall", "short", ".", "📏", "kısa boylu"),
        InlineChoiceItem("The bird feather is very ", "light", "heavy", "light", " and floats gently.", "🪶", "hafif"),
        InlineChoiceItem("The pillow is fluffy and ", "soft", "hard", "soft", " under my head.", "🛋️", "yumuşak"),
        InlineChoiceItem("Always wash your hands when they get ", "dirty", "clean", "dirty", ".", "🧼", "kirli"),
        InlineChoiceItem("The sun is shining brightly, so the street is ", "bright", "dim", "bright", ".", "💡", "aydınlık"),
        InlineChoiceItem("The market sells fresh apples at a ", "cheap", "expensive", "cheap", " price.", "🏷️", "ucuz"),
        InlineChoiceItem("A dictionary is a very ", "thick", "thin", "thick", " book with many pages.", "📚", "kalın"),
        InlineChoiceItem("Eating vegetables and eggs is ", "good", "bad", "good", " for your health.", "🥗", "iyi"),
        InlineChoiceItem("The train journey takes 12 hours; it is a very ", "long", "short", "long", " trip.", "🚆", "uzun")
    )

    // =========================================================================
    // A1 TOPIC 5: DAILY ROUTINES ACTIVITIES
    // =========================================================================

    val a1Topic5BlankFill1WordBank = listOf(
        "check emails", "go for a run", "go shopping", "go to bed", "have breakfast",
        "have a shower", "have lunch", "starts work", "wake up", "watch TV"
    )

    private val a1Topic5BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t5_bf1_1",
            label = "1.",
            beforeBlank = "After I ",
            afterBlank = " in the morning, I make my bed.",
            correctAnswer = "wake up",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_2",
            label = "2.",
            beforeBlank = "Sam ",
            afterBlank = " at 9:00 every morning and finishes at 5:00.",
            correctAnswer = "starts work",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_3",
            label = "3.",
            beforeBlank = "The children put on their pyjamas before they ",
            afterBlank = ".",
            correctAnswer = "go to bed",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_4",
            label = "4.",
            beforeBlank = "I usually don't ",
            afterBlank = " because I'm not hungry in the morning.",
            correctAnswer = "have breakfast",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_5",
            label = "5.",
            beforeBlank = "We ",
            afterBlank = " on the sofa after we have dinner.",
            correctAnswer = "watch TV",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_6",
            label = "6.",
            beforeBlank = "I ",
            afterBlank = " once a week because I am trying to get fit.",
            correctAnswer = "go for a run",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_7",
            label = "7.",
            beforeBlank = "After I have breakfast, I turn on my computer, and I ",
            afterBlank = ".",
            correctAnswer = "check emails",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_8",
            label = "8.",
            beforeBlank = "I often ",
            afterBlank = " in the restaurant next to my office.",
            correctAnswer = "have lunch",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_9",
            label = "9.",
            beforeBlank = "I ",
            afterBlank = " at the supermarket every Saturday morning.",
            correctAnswer = "go shopping",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf1_10",
            label = "10.",
            beforeBlank = "After I ",
            afterBlank = ", I need to dry my hair.",
            correctAnswer = "have a shower",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic5BlankFill2WordBank = listOf(
        "brush my teeth", "do my homework", "finish work", "get dressed", "go home",
        "go shopping", "go to work", "have lunch", "start work", "wake up"
    )

    private val a1Topic5BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t5_bf2_1",
            label = "1.",
            beforeBlank = "I ",
            afterBlank = " in the bathroom before I go to bed.",
            correctAnswer = "brush my teeth",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_2",
            label = "2.",
            beforeBlank = "I ",
            afterBlank = " as soon as I arrive at the office.",
            correctAnswer = "start work",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_3",
            label = "3.",
            beforeBlank = "We often ",
            afterBlank = " in the school cafeteria.",
            correctAnswer = "have lunch",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_4",
            label = "4.",
            beforeBlank = "The teacher is angry if I don't ",
            afterBlank = ".",
            correctAnswer = "do my homework",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_5",
            label = "5.",
            beforeBlank = "I usually ",
            afterBlank = " by bus.",
            correctAnswer = "go to work",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_6",
            label = "6.",
            beforeBlank = "I pick up my clothes and start to ",
            afterBlank = ".",
            correctAnswer = "get dressed",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_7",
            label = "7.",
            beforeBlank = "I ",
            afterBlank = " at 6:00, then I catch the bus home.",
            correctAnswer = "finish work",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_8",
            label = "8.",
            beforeBlank = "I ",
            afterBlank = " early every morning when I hear my alarm.",
            correctAnswer = "wake up",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_9",
            label = "9.",
            beforeBlank = "We need to ",
            afterBlank = " because there's no food in the fridge.",
            correctAnswer = "go shopping",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t5_bf2_10",
            label = "10.",
            beforeBlank = "After I finish school, I ",
            afterBlank = " and do my homework.",
            correctAnswer = "go home",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic5TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t5_q1",
            unitTitle = "Daily routines",
            questionText = "1. After I _____, I get dressed, and I go to work.",
            optionA = "have breakfast",
            optionB = "have a shower",
            optionC = "finish work",
            optionD = "go shopping",
            optionE = "go to bed",
            correctOption = "B",
            explanation = "Duş aldıktan sonra giyinip işe giderim (have a shower).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q2",
            unitTitle = "Daily routines",
            questionText = "2. I _____ in the evening if there is a good series or film on.",
            optionA = "watch TV",
            optionB = "eat breakfast",
            optionC = "start work",
            optionD = "sleep",
            optionE = "go to work",
            correctOption = "A",
            explanation = "Akşamları iyi bir dizi veya film varsa televizyon izlerim (watch TV).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q3",
            unitTitle = "Daily routines",
            questionText = "3. After I _____, I catch the bus home.",
            optionA = "get up",
            optionB = "wake up",
            optionC = "start work",
            optionD = "finish work",
            optionE = "do homework",
            correctOption = "D",
            explanation = "İşi bitirdikten sonra eve giden otobüse binerim (finish work).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q4",
            unitTitle = "Daily routines",
            questionText = "4. I sometimes _____ in the park with my dog.",
            optionA = "get up",
            optionB = "go shopping",
            optionC = "go running",
            optionD = "go to bed",
            optionE = "check emails",
            correctOption = "C",
            explanation = "Köpeğimle bazen parkta koşuya çıkarım (go running).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q5",
            unitTitle = "Daily routines",
            questionText = "5. I usually _____ at the kitchen table with my wife.",
            optionA = "wake up",
            optionB = "have a shower",
            optionC = "have dinner",
            optionD = "brush my teeth",
            optionE = "start work",
            correctOption = "C",
            explanation = "Eşimle genellikle mutfak masasında akşam yemeği yeriz (have dinner).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q6",
            unitTitle = "Daily routines",
            questionText = "6. I _____ at the desk in my bedroom after school.",
            optionA = "get up",
            optionB = "do my homework",
            optionC = "finish work",
            optionD = "go shopping",
            optionE = "go to bed",
            correctOption = "B",
            explanation = "Okuldan sonra yatak odamdaki masada ödevimi yaparım (do my homework).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q7",
            unitTitle = "Daily routines",
            questionText = "7. I sometimes _____ at a café on my way to work.",
            optionA = "get up",
            optionB = "have a shower",
            optionC = "have breakfast",
            optionD = "go running",
            optionE = "finish work",
            correctOption = "C",
            explanation = "İşe giderken bazen bir kafede kahvaltı yaparım (have breakfast).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q8",
            unitTitle = "Daily routines",
            questionText = "8. As soon as I _____, I get out of bed.",
            optionA = "wake up",
            optionB = "have a shower",
            optionC = "have dinner",
            optionD = "brush my teeth",
            optionE = "cook dinner",
            correctOption = "A",
            explanation = "Uyanır uyanmaz yataktan kalkarım (wake up).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q9",
            unitTitle = "Daily routines",
            questionText = "9. After I have a shower, I _____ in my bedroom.",
            optionA = "finish work",
            optionB = "go to the gym",
            optionC = "get dressed",
            optionD = "go shopping",
            optionE = "leave home",
            correctOption = "C",
            explanation = "Duş aldıktan sonra yatak odamda giyinirim (get dressed).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t5_q10",
            unitTitle = "Daily routines",
            questionText = "10. I usually _____ by car, but sometimes I catch the bus.",
            optionA = "start work",
            optionB = "go to work",
            optionC = "have lunch",
            optionD = "finish work",
            optionE = "brush teeth",
            correctOption = "B",
            explanation = "Genellikle işe arabayla giderim ama bazen otobüse binerim (go to work).",
            illustrationEmoji = ""
        )
    )

    private val a1Topic5InlineChoicesStep1 = listOf(
        InlineChoiceItem("Every day, I ", "wake up", "cook dinner", "wake up", " early in the morning.", "🌅", "uyanmak"),
        InlineChoiceItem("Then, I get up and go to the bathroom to ", "brush my teeth", "go to bed", "brush my teeth", ".", "🪥", "dişleri fırçalamak"),
        InlineChoiceItem("After that, I ", "have breakfast", "finish work", "have breakfast", " in the kitchen.", "🍳", "kahvaltı yapmak"),
        InlineChoiceItem("I usually drink coffee and eat toast for ", "breakfast", "dinner", "breakfast", ".", "☕", "kahvaltı"),
        InlineChoiceItem("Next, I ", "have a shower", "go to the gym", "have a shower", " and get dressed.", "🚿", "duş almak"),
        InlineChoiceItem("I pick out my clothes and ", "get dressed", "wake up", "get dressed", " for work.", "👔", "giyinmek"),
        InlineChoiceItem("I usually ", "go to work", "sleep", "go to work", " by bus, but sometimes I walk.", "💼", "işe gitmek"),
        InlineChoiceItem("I ", "start work", "go to bed", "start work", " at 8 am every morning.", "⏰", "işe başlamak"),
        InlineChoiceItem("At work, I ", "check emails", "brush teeth", "check emails", " and do my tasks.", "📧", "e-postaları kontrol etmek"),
        InlineChoiceItem("At around 1 pm, I ", "have lunch", "wake up", "have lunch", " with my colleagues.", "🥪", "öğle yemeği yemek")
    )

    private val a1Topic5InlineChoicesStep2 = listOf(
        InlineChoiceItem("I ", "finish work", "start work", "finish work", " at 5 pm and go to the bus stop.", "🏁", "işi bitirmek"),
        InlineChoiceItem("After a long day at the office, I ", "go home", "go to work", "go home", " to relax.", "🏠", "eve gitmek"),
        InlineChoiceItem("In the evening, I sit at my desk and ", "do homework", "have a shower", "do homework", ".", "📝", "ödev yapmak"),
        InlineChoiceItem("I put on my trainers and ", "go for a run", "go to bed", "go for a run", " in the park.", "🏃", "koşuya çıkmak"),
        InlineChoiceItem("Sometimes I ", "go to the gym", "sleep", "go to the gym", " to lift weights and stay healthy.", "🏋️", "spor salonuna gitmek"),
        InlineChoiceItem("On weekends, I ", "go shopping", "wake up", "go shopping", " at the supermarket for food.", "🛍️", "alışverişe gitmek"),
        InlineChoiceItem("Later in the evening, I ", "cook dinner", "brush teeth", "cook dinner", " in the kitchen.", "🍲", "akşam yemeği pişirmek"),
        InlineChoiceItem("I always ", "have dinner", "start work", "have dinner", " together with my family.", "🍽️", "akşam yemeği yemek"),
        InlineChoiceItem("Finally, I sit on the sofa and ", "watch TV", "arrive at school", "watch TV", " before sleeping.", "📺", "televizyon izlemek"),
        InlineChoiceItem("When I feel tired at night, I ", "go to bed", "go to work", "go to bed", " and fall asleep.", "🛌", "yatmaya gitmek")
    )

    // =========================================================================
    // A1 TOPIC 6: DAYS, MONTHS AND SEASONS ACTIVITIES
    // =========================================================================

    val a1Topic6BlankFill1WordBank = listOf(
        "autumn", "January", "June", "May", "Saturday",
        "spring", "summer", "Sunday", "Thursday", "Tuesday"
    )

    private val a1Topic6BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t6_bf1_1",
            label = "1.",
            beforeBlank = "My birthday is in ",
            afterBlank = ", the first month of the year.",
            correctAnswer = "January",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_2",
            label = "2.",
            beforeBlank = "Today is ",
            afterBlank = ", so tomorrow is Wednesday.",
            correctAnswer = "Tuesday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_3",
            label = "3.",
            beforeBlank = "My favourite season is ",
            afterBlank = " because I love hot weather.",
            correctAnswer = "summer",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_4",
            label = "4.",
            beforeBlank = "",
            afterBlank = " is the month when the summer season starts.",
            correctAnswer = "June",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_5",
            label = "5.",
            beforeBlank = "Tomorrow is ",
            afterBlank = ", the first day of the weekend.",
            correctAnswer = "Saturday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_6",
            label = "6.",
            beforeBlank = "The school is only open during the week; it’s closed on Saturdays and ",
            afterBlank = ".",
            correctAnswer = "Sunday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_7",
            label = "7.",
            beforeBlank = "Winter is nearly over; soon it will be ",
            afterBlank = ".",
            correctAnswer = "spring",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_8",
            label = "8.",
            beforeBlank = "Fred’s birthday is in ",
            afterBlank = ", and my birthday is one month later, in June.",
            correctAnswer = "May",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_9",
            label = "9.",
            beforeBlank = "I love going for walks in the ",
            afterBlank = ", when the leaves start falling off the trees.",
            correctAnswer = "autumn",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf1_10",
            label = "10.",
            beforeBlank = "Yesterday was Friday, and the day before that it was ",
            afterBlank = ".",
            correctAnswer = "Thursday",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic6BlankFill2WordBank = listOf(
        "April", "February", "Friday", "July", "September",
        "spring", "summer", "Sunday", "Wednesday", "winter"
    )

    private val a1Topic6BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t6_bf2_1",
            label = "1.",
            beforeBlank = "The summer in Europe is in June, ",
            afterBlank = " and August.",
            correctAnswer = "July",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_2",
            label = "2.",
            beforeBlank = "When it is autumn in Europe, it’s ",
            afterBlank = " in Australia.",
            correctAnswer = "spring",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_3",
            label = "3.",
            beforeBlank = "Yesterday was ",
            afterBlank = "; today it is Thursday.",
            correctAnswer = "Wednesday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_4",
            label = "4.",
            beforeBlank = "October is the month after ",
            afterBlank = ".",
            correctAnswer = "September",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_5",
            label = "5.",
            beforeBlank = "It is cold here in January and ",
            afterBlank = ", but it's not so cold in March.",
            correctAnswer = "February",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_6",
            label = "6.",
            beforeBlank = "Today is ",
            afterBlank = ", so tomorrow is Saturday.",
            correctAnswer = "Friday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_7",
            label = "7.",
            beforeBlank = "I like going to the beach in the ",
            afterBlank = ", when it is very hot.",
            correctAnswer = "summer",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_8",
            label = "8.",
            beforeBlank = "",
            afterBlank = " comes after March; it is the fourth month of the year.",
            correctAnswer = "April",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_9",
            label = "9.",
            beforeBlank = "The only bad thing about ",
            afterBlank = " is that the next day is Monday.",
            correctAnswer = "Sunday",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t6_bf2_10",
            label = "10.",
            beforeBlank = "My region is very hot in the summer and very cold in the ",
            afterBlank = ".",
            correctAnswer = "winter",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic6Test1Questions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q1",
            unitTitle = "Days, months and seasons",
            questionText = "1. It’s _____ right now. Christmas is next month.",
            optionA = "September",
            optionB = "October",
            optionC = "November",
            optionD = "December",
            optionE = "August",
            correctOption = "C",
            explanation = "Noel (Christmas) Aralık ayında olduğundan, bir önceki ay Kasım'dır (November).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q2",
            unitTitle = "Days, months and seasons",
            questionText = "2. The baby was born in _____, the third month of the year.",
            optionA = "March",
            optionB = "April",
            optionC = "May",
            optionD = "June",
            optionE = "July",
            correctOption = "A",
            explanation = "Yılın 3. ayı Mart'tır (March).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q3",
            unitTitle = "Days, months and seasons",
            questionText = "3. Our favourite month is _____, because we love Halloween.",
            optionA = "September",
            optionB = "October",
            optionC = "November",
            optionD = "December",
            optionE = "August",
            correctOption = "B",
            explanation = "Cadılar Bayramı (Halloween) Ekim (October) ayında kutlanır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q4",
            unitTitle = "Days, months and seasons",
            questionText = "4. We have school from _____ to Friday, but not on weekends.",
            optionA = "Tuesday",
            optionB = "Wednesday",
            optionC = "Monday",
            optionD = "Friday",
            optionE = "Sunday",
            correctOption = "C",
            explanation = "Okul haftası Pazartesi (Monday) gününden Cuma gününe kadardır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q5",
            unitTitle = "Days, months and seasons",
            questionText = "5. My favourite thing about _____ is playing outside in the snow.",
            optionA = "summer",
            optionB = "winter",
            optionC = "spring",
            optionD = "autumn",
            optionE = "weekend",
            correctOption = "B",
            explanation = "Karda oynamak kış (winter) mevsiminde yapılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q6",
            unitTitle = "Days, months and seasons",
            questionText = "6. Tomorrow is the 1st of _____, the first day of the year.",
            optionA = "February",
            optionB = "Monday",
            optionC = "January",
            optionD = "March",
            optionE = "December",
            correctOption = "C",
            explanation = "Yılın ilk ayı ve ilk günü 1 Ocak'tır (January).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q7",
            unitTitle = "Days, months and seasons",
            questionText = "7. Yesterday was Monday, so today is _____.",
            optionA = "Tuesday",
            optionB = "Thursday",
            optionC = "Friday",
            optionD = "Saturday",
            optionE = "Sunday",
            correctOption = "A",
            explanation = "Dün Pazartesi olduğuna göre bugün Salı'dır (Tuesday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q8",
            unitTitle = "Days, months and seasons",
            questionText = "8. _____ is the eighth month of the year; it comes after July.",
            optionA = "June",
            optionB = "August",
            optionC = "September",
            optionD = "October",
            optionE = "November",
            correctOption = "B",
            explanation = "Temmuz'dan sonra gelen yılın sekizinci ayı Ağustos'tur (August).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q9",
            unitTitle = "Days, months and seasons",
            questionText = "9. Today is Saturday, my birthday is in two days, on _____.",
            optionA = "Friday",
            optionB = "Saturday",
            optionC = "Sunday",
            optionD = "Monday",
            optionE = "Wednesday",
            correctOption = "D",
            explanation = "Cumartesi'den 2 gün sonrası Pazartesi'dir (Monday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t1_q10",
            unitTitle = "Days, months and seasons",
            questionText = "10. Next month is _____, the last month of the year.",
            optionA = "October",
            optionB = "December",
            optionC = "November",
            optionD = "September",
            optionE = "January",
            correctOption = "B",
            explanation = "Yılın son ayı Aralık'tır (December).",
            illustrationEmoji = ""
        )
    )

    private val a1Topic6Test2Questions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q1",
            unitTitle = "Sequences and patterns",
            questionText = "1. What month comes next?\nJanuary - February - ____",
            optionA = "March",
            optionB = "April",
            optionC = "May",
            optionD = "June",
            optionE = "July",
            correctOption = "A",
            explanation = "Ocak ve Şubat'tan sonra gelen ay Mart'tır (March).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q2",
            unitTitle = "Sequences and patterns",
            questionText = "2. What month comes next?\nSeptember - October - ____",
            optionA = "August",
            optionB = "December",
            optionC = "November",
            optionD = "January",
            optionE = "July",
            correctOption = "C",
            explanation = "Eylül ve Ekim'den sonra gelen ay Kasım'dır (November).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q3",
            unitTitle = "Sequences and patterns",
            questionText = "3. What day comes next?\nThursday - Friday - ____",
            optionA = "Wednesday",
            optionB = "Saturday",
            optionC = "Sunday",
            optionD = "Monday",
            optionE = "Tuesday",
            correctOption = "B",
            explanation = "Perşembe ve Cuma'dan sonra gelen gün Cumartesi'dir (Saturday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q4",
            unitTitle = "Sequences and patterns",
            questionText = "4. What day comes in the middle?\nFriday - _____ - Sunday",
            optionA = "Monday",
            optionB = "Thursday",
            optionC = "Saturday",
            optionD = "Tuesday",
            optionE = "Wednesday",
            correctOption = "C",
            explanation = "Cuma ile Pazar arasındaki gün Cumartesi'dir (Saturday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q5",
            unitTitle = "Sequences and patterns",
            questionText = "5. Which season comes first in this sequence?\n_____ - spring - summer",
            optionA = "autumn",
            optionB = "winter",
            optionC = "weekend",
            optionD = "August",
            optionE = "July",
            correctOption = "B",
            explanation = "İlkbahar ve yazdan önceki mevsim kıştır (winter).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q6",
            unitTitle = "Sequences and patterns",
            questionText = "6. What day comes next?\nMonday - Tuesday - ____",
            optionA = "Thursday",
            optionB = "Sunday",
            optionC = "Wednesday",
            optionD = "Friday",
            optionE = "Saturday",
            correctOption = "C",
            explanation = "Pazartesi ve Salı'dan sonra gelen gün Çarşamba'dır (Wednesday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q7",
            unitTitle = "Sequences and patterns",
            questionText = "7. What month comes in the middle?\nMay - _____ - July",
            optionA = "June",
            optionB = "August",
            optionC = "April",
            optionD = "March",
            optionE = "September",
            correctOption = "A",
            explanation = "Mayıs ile Temmuz arasındaki ay Haziran'dır (June).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q8",
            unitTitle = "Sequences and patterns",
            questionText = "8. What day comes before?\n_____ - Saturday - Sunday",
            optionA = "Wednesday",
            optionB = "Thursday",
            optionC = "Friday",
            optionD = "Tuesday",
            optionE = "Monday",
            correctOption = "C",
            explanation = "Cumartesi ve Pazar'dan önceki gün Cuma'dır (Friday).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q9",
            unitTitle = "Sequences and patterns",
            questionText = "9. Which season comes next?\nsummer - autumn - ____",
            optionA = "spring",
            optionB = "winter",
            optionC = "fall",
            optionD = "December",
            optionE = "July",
            correctOption = "B",
            explanation = "Yaz ve sonbahardan sonra gelen mevsim kıştır (winter).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t6_t2_q10",
            unitTitle = "Sequences and patterns",
            questionText = "10. What month comes next?\nMarch - April - ____",
            optionA = "June",
            optionB = "May",
            optionC = "July",
            optionD = "August",
            optionE = "February",
            correctOption = "B",
            explanation = "Mart ve Nisan'dan sonra gelen ay Mayıs'tır (May).",
            illustrationEmoji = ""
        )
    )

    private val a1Topic6InlineChoicesStep1 = listOf(
        InlineChoiceItem("The school week begins on ", "Monday", "Sunday", "Monday", ".", "🗓️", "Pazartesi"),
        InlineChoiceItem("Yesterday was Monday, so today is ", "Tuesday", "Thursday", "Tuesday", ".", "🗓️", "Salı"),
        InlineChoiceItem("Today is Tuesday, so tomorrow is ", "Wednesday", "Friday", "Wednesday", ".", "🗓️", "Çarşamba"),
        InlineChoiceItem("The day right before Friday is ", "Thursday", "Monday", "Thursday", ".", "🗓️", "Perşembe"),
        InlineChoiceItem("The weekend starts on ", "Saturday", "Tuesday", "Saturday", " morning.", "🏖️", "Cumartesi"),
        InlineChoiceItem("The day of rest before Monday is ", "Sunday", "Friday", "Sunday", ".", "☀️", "Pazar"),
        InlineChoiceItem("The very first month of the calendar year is ", "January", "December", "January", ".", "❄️", "Ocak"),
        InlineChoiceItem("Valentine's Day is celebrated in ", "February", "August", "February", ".", "⛄", "Şubat"),
        InlineChoiceItem("The third month of the year is ", "March", "October", "March", ".", "🌱", "Mart"),
        InlineChoiceItem("The last month of the year is ", "December", "April", "December", ".", "🎄", "Aralık")
    )

    private val a1Topic6InlineChoicesStep2 = listOf(
        InlineChoiceItem("Flowers bloom and new leaves grow during ", "spring", "winter", "spring", ".", "🌱", "ilkbahar"),
        InlineChoiceItem("We go swimming at the beach during the hot ", "summer", "autumn", "summer", ".", "☀️", "yaz"),
        InlineChoiceItem("Leaves turn orange and fall from trees in ", "autumn", "summer", "autumn", ".", "🍂", "sonbahar"),
        InlineChoiceItem("Snow falls and temperatures freeze during cold ", "winter", "spring", "winter", ".", "⛄", "kış"),
        InlineChoiceItem("The fourth month of the year is ", "April", "July", "April", ".", "🌸", "Nisan"),
        InlineChoiceItem("Mother's Day is celebrated in ", "May", "January", "May", ".", "💐", "Mayıs"),
        InlineChoiceItem("Schools break for summer vacation in ", "June", "November", "June", ".", "☀️", "Haziran"),
        InlineChoiceItem("The eighth month of the year is ", "August", "February", "August", ".", "🌻", "Ağustos"),
        InlineChoiceItem("Halloween is celebrated at the end of ", "October", "March", "October", ".", "🎃", "Ekim"),
        InlineChoiceItem("Thanksgiving is celebrated in ", "November", "March", "November", ".", "🦃", "Kasım")
    )

    // =========================================================================
    // A1 TOPIC 7: FOOD AND MEALS ACTIVITIES
    // =========================================================================

    val a1Topic7BlankFill1WordBank = listOf(
        "beer", "dessert", "dinner", "fish", "lunch",
        "meal", "milk", "pasta", "vegetables", "water"
    )

    private val a1Topic7BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t7_bf1_1",
            label = "1.",
            beforeBlank = "I often eat ",
            afterBlank = " in a little restaurant next to my office.",
            correctAnswer = "lunch",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_2",
            label = "2.",
            beforeBlank = "Breakfast is my favourite ",
            afterBlank = " of the day.",
            correctAnswer = "meal",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_3",
            label = "3.",
            beforeBlank = "We live by the sea, so we eat a lot of ",
            afterBlank = ".",
            correctAnswer = "fish",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_4",
            label = "4.",
            beforeBlank = "I sometimes eat ice cream for ",
            afterBlank = ".",
            correctAnswer = "dessert",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_5",
            label = "5.",
            beforeBlank = "I drink my coffee black; I don’t put any ",
            afterBlank = " in it.",
            correctAnswer = "milk",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_6",
            label = "6.",
            beforeBlank = "I have a ",
            afterBlank = " with my friends at the pub on Friday evenings.",
            correctAnswer = "beer",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_7",
            label = "7.",
            beforeBlank = "I love all ",
            afterBlank = ", but carrots are my favourite.",
            correctAnswer = "vegetables",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_8",
            label = "8.",
            beforeBlank = "I drink a big bottle of ",
            afterBlank = " when I'm at the gym.",
            correctAnswer = "water",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_9",
            label = "9.",
            beforeBlank = "My family and I eat ",
            afterBlank = " together at 6:30 every evening.",
            correctAnswer = "dinner",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf1_10",
            label = "10.",
            beforeBlank = "I love ",
            afterBlank = " and pizza. Italian food is my favourite.",
            correctAnswer = "pasta",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic7BlankFill2WordBank = listOf(
        "breakfast", "cake", "candy bars", "cereal", "coffee",
        "crisps", "eggs", "jam", "toast", "wine"
    )

    private val a1Topic7BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t7_bf2_1",
            label = "1.",
            beforeBlank = "I won’t sleep tonight if I have another cup of ",
            afterBlank = ".",
            correctAnswer = "coffee",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_2",
            label = "2.",
            beforeBlank = "Every morning, I eat a bowl of ",
            afterBlank = " with milk.",
            correctAnswer = "cereal",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_3",
            label = "3.",
            beforeBlank = "I love to eat toast with strawberry ",
            afterBlank = " on it.",
            correctAnswer = "jam",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_4",
            label = "4.",
            beforeBlank = "We sometimes drink red ",
            afterBlank = " at dinner.",
            correctAnswer = "wine",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_5",
            label = "5.",
            beforeBlank = "I like eating ",
            afterBlank = " with peanut butter.",
            correctAnswer = "toast",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_6",
            label = "6.",
            beforeBlank = "They often eat fried ",
            afterBlank = " for breakfast.",
            correctAnswer = "eggs",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_7",
            label = "7.",
            beforeBlank = "During the movie, I ate a bag of ",
            afterBlank = ".",
            correctAnswer = "crisps",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_8",
            label = "8.",
            beforeBlank = "For my birthday, my mom made chocolate ",
            afterBlank = ".",
            correctAnswer = "cake",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_9",
            label = "9.",
            beforeBlank = "",
            afterBlank = " is my favourite meal of the day.",
            correctAnswer = "breakfast",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t7_bf2_10",
            label = "10.",
            beforeBlank = "Some very popular ",
            afterBlank = " are Snickers, Kit Kat, and Twix.",
            correctAnswer = "candy bars",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic7TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t7_q1",
            unitTitle = "Food and meals",
            questionText = "1. I was hungry in the middle of the afternoon, so I had a _____.",
            optionA = "breakfast",
            optionB = "lunch",
            optionC = "snack",
            optionD = "dinner",
            optionE = "meal",
            correctOption = "C",
            explanation = "Öğleden sonra acıkınca küçük bir atıştırmalık (snack) yendi.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q2",
            unitTitle = "Food and meals",
            questionText = "2. Apples and bananas are my favourite _____.",
            optionA = "vegetables",
            optionB = "meat",
            optionC = "fish",
            optionD = "fruits",
            optionE = "soups",
            correctOption = "D",
            explanation = "Elma ve muz en sevilen meyvelerdir (fruits).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q3",
            unitTitle = "Food and meals",
            questionText = "3. I don't drink coffee, but I drink five cups of _____ a day.",
            optionA = "beer",
            optionB = "tea",
            optionC = "coffee",
            optionD = "salad",
            optionE = "juice",
            correctOption = "B",
            explanation = "Kahve içilmiyor fakat günde beş fincan çay (tea) içiliyor.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q4",
            unitTitle = "Food and meals",
            questionText = "4. It was a cold day, so I had a hot bowl of _____ for lunch.",
            optionA = "wine",
            optionB = "soup",
            optionC = "bread",
            optionD = "dessert",
            optionE = "pasta",
            correctOption = "B",
            explanation = "Soğuk günde sıcak bir kase çorba (soup) içildi.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q5",
            unitTitle = "Food and meals",
            questionText = "5. My family is vegetarian, so we don’t eat any _____.",
            optionA = "vegetables",
            optionB = "crisps",
            optionC = "meat",
            optionD = "meals",
            optionE = "cheese",
            correctOption = "C",
            explanation = "Vejetaryen aileler et (meat) tüketmez.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q6",
            unitTitle = "Food and meals",
            questionText = "6. We made a nice _____ with some lettuce and tomatoes.",
            optionA = "dessert",
            optionB = "cake",
            optionC = "salad",
            optionD = "jam",
            optionE = "cookie",
            correctOption = "C",
            explanation = "Marul ve domatesle taze bir salata (salad) yapıldı.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q7",
            unitTitle = "Food and meals",
            questionText = "7. My sister and I had sandwiches and cakes for _____.",
            optionA = "tea",
            optionB = "coffee",
            optionC = "butter",
            optionD = "cereal",
            optionE = "ham",
            correctOption = "A",
            explanation = "İngiliz kültüründe ikindi çay saati öğününe 'tea' denir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q8",
            unitTitle = "Food and meals",
            questionText = "8. You need _____ to make a sandwich.",
            optionA = "lunch",
            optionB = "chips",
            optionC = "rice",
            optionD = "bread",
            optionE = "soup",
            correctOption = "D",
            explanation = "Sandviç hazırlamak için ekmek (bread) gerekir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q9",
            unitTitle = "Food and meals",
            questionText = "9. Mum made curry with some white _____.",
            optionA = "soup",
            optionB = "salad",
            optionC = "rice",
            optionD = "water",
            optionE = "toast",
            correctOption = "C",
            explanation = "Köri yemeğinin yanında beyaz pirinç pilavı (rice) yapılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t7_q10",
            unitTitle = "Food and meals",
            questionText = "10. I drink _____ every morning, made with oranges from our garden.",
            optionA = "juice",
            optionB = "milk",
            optionC = "tea",
            optionD = "coffee",
            optionE = "beer",
            correctOption = "A",
            explanation = "Taze portakallardan meyve suyu (juice) sıkılıp içilir.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic7InlineChoicesStep1 = listOf(
        InlineChoiceItem("People usually have three main ", "meals", "chips", "meals", " every day: breakfast, lunch, and dinner.", "🍽️", "öğün"),
        InlineChoiceItem("In the morning, I eat ", "breakfast", "dinner", "breakfast", " before going to school.", "🍳", "kahvaltı"),
        InlineChoiceItem("We eat a bowl of crunchy ", "cereal", "soup", "cereal", " with cold milk.", "🥣", "kahvaltılık gevrek"),
        InlineChoiceItem("Spread yellow ", "butter", "water", "butter", " on warm toast in the morning.", "🧈", "tereyağı"),
        InlineChoiceItem("She puts sweet strawberry ", "jam", "fish", "jam", " on her bread.", "🍓", "reçel"),
        InlineChoiceItem("Healthy eaters enjoy natural ", "yogurt", "wine", "yogurt", " with fresh fruit.", "🥛", "yoğurt"),
        InlineChoiceItem("Children love eating chocolate ", "cookies", "salad", "cookies", " with milk after class.", "🍪", "kurabiye"),
        InlineChoiceItem("You can take two slices of bread and make a delicious ", "sandwich", "tea", "sandwich", ".", "🥪", "sandviç"),
        InlineChoiceItem("At birthday parties, everyone gets a slice of sweet ", "cake", "meat", "cake", ".", "🎂", "pasta / kek"),
        InlineChoiceItem("When watching TV on the sofa, people often snack on salty ", "chips", "soup", "chips", ".", "🥔", "cips")
    )

    private val a1Topic7InlineChoicesStep2 = listOf(
        InlineChoiceItem("Spaghetti and macaroni are different shapes of Italian ", "pasta", "rice", "pasta", ".", "🍝", "makarna"),
        InlineChoiceItem("White ", "rice", "beer", "rice", " is very popular in Asian countries.", "🍚", "pirinç / pilav"),
        InlineChoiceItem("A round baked dough topped with cheese and tomato sauce is a ", "pizza", "cookie", "pizza", ".", "🍕", "pizza"),
        InlineChoiceItem("Carrots and broccoli are healthy green ", "vegetables", "candies", "vegetables", ".", "🥦", "sebzeler"),
        InlineChoiceItem("Hot lentil ", "soup", "wine", "soup", " is served in a bowl with a spoon.", "🥣", "çorba"),
        InlineChoiceItem("At the end of dinner, we order a sweet ", "dessert", "meat", "dessert", " like ice cream.", "🍨", "tatlı"),
        InlineChoiceItem("When you feel thirsty, drinking clean ", "water", "butter", "water", " is the healthiest choice.", "💧", "su"),
        InlineChoiceItem("Fresh orange ", "juice", "beer", "juice", " is full of vitamin C.", "🍊", "meyve suyu"),
        InlineChoiceItem("In the UK, people love drinking hot ", "tea", "salad", "tea", " with milk in the afternoon.", "☕", "çay"),
        InlineChoiceItem("Many adults drink dark hot ", "coffee", "jam", "coffee", " in the morning for caffeine.", "☕", "kahve")
    )

    val a1Topic8BlankFill1WordBank = listOf(
        "Arabic", "German", "Greek", "Hindi", "Indian", "Ireland", "Korean", "Russian", "Swedish", "the United States"
    )

    private val a1Topic8BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t8_bf1_1",
            label = "1.",
            beforeBlank = "My neighbour, Sven, is ",
            afterBlank = "; He was born in Stockholm.",
            correctAnswer = "Swedish",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_2",
            label = "2.",
            beforeBlank = "In Seoul, you can eat delicious ",
            afterBlank = " food.",
            correctAnswer = "Korean",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_3",
            label = "3.",
            beforeBlank = "People from ",
            afterBlank = " are called Americans.",
            correctAnswer = "the United States",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_4",
            label = "4.",
            beforeBlank = "Vladimir is from Moscow; his first language is ",
            afterBlank = ".",
            correctAnswer = "Russian",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_5",
            label = "5.",
            beforeBlank = "I went to Dublin when I visited ",
            afterBlank = " last year.",
            correctAnswer = "Ireland",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_6",
            label = "6.",
            beforeBlank = "I love ",
            afterBlank = " food, especially the hot curries.",
            correctAnswer = "Indian",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_7",
            label = "7.",
            beforeBlank = "Ali is from Egypt. His first language is ",
            afterBlank = ".",
            correctAnswer = "Arabic",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_8",
            label = "8.",
            beforeBlank = "We visited the ",
            afterBlank = " capital, Athens during our trip to Europe last year.",
            correctAnswer = "Greek",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_9",
            label = "9.",
            beforeBlank = "Many people in India speak ",
            afterBlank = ".",
            correctAnswer = "Hindi",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf1_10",
            label = "10.",
            beforeBlank = "I’m going to Berlin next year, so I’m trying to learn ",
            afterBlank = ".",
            correctAnswer = "German",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic8BlankFill2WordBank = listOf(
        "Australia", "Brazilian", "Canadian", "Chinese", "France", "French", "Germany", "Japanese", "Spain", "United Kingdom"
    )

    private val a1Topic8BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t8_bf2_1",
            label = "1.",
            beforeBlank = "Tim is going to ",
            afterBlank = " because he has a meeting in Berlin.",
            correctAnswer = "Germany",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_2",
            label = "2.",
            beforeBlank = "Ottawa, the ",
            afterBlank = " capital, can be very cold in winter.",
            correctAnswer = "Canadian",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_3",
            label = "3.",
            beforeBlank = "Jean’s family comes from Paris, so his first language is ",
            afterBlank = ".",
            correctAnswer = "French",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_4",
            label = "4.",
            beforeBlank = "When I lived in Tokyo, I learned to speak ",
            afterBlank = ".",
            correctAnswer = "Japanese",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_5",
            label = "5.",
            beforeBlank = "When we go to the ",
            afterBlank = ", we hope to visit Wales.",
            correctAnswer = "United Kingdom",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_6",
            label = "6.",
            beforeBlank = "The ",
            afterBlank = " capital, Beijing, is a very busy city.",
            correctAnswer = "Chinese",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_7",
            label = "7.",
            beforeBlank = "Next week I’m going to ",
            afterBlank = " to see my friend Juan who lives in Madrid.",
            correctAnswer = "Spain",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_8",
            label = "8.",
            beforeBlank = "I made a lot of ",
            afterBlank = " friends when I visited Rio de Janeiro last year.",
            correctAnswer = "Brazilian",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_9",
            label = "9.",
            beforeBlank = "Before I visit ",
            afterBlank = ", I need to learn some French.",
            correctAnswer = "France",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t8_bf2_10",
            label = "10.",
            beforeBlank = "Michael lives in ",
            afterBlank = ", in a town quite near Melbourne.",
            correctAnswer = "Australia",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic8TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t8_q1",
            unitTitle = "Countries and nationalities",
            questionText = "1. The _____ capital, Dublin, is a lovely place to visit.",
            optionA = "English",
            optionB = "Italian",
            optionC = "French",
            optionD = "Irish",
            optionE = "German",
            correctOption = "D",
            explanation = "Dublin, İrlanda'nın (Ireland) başkentidir; 'Irish capital' (İrlanda başkenti) denir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q2",
            unitTitle = "Countries and nationalities",
            questionText = "2. Joe speaks _____ well because he lived in Brazil for two years.",
            optionA = "Portuguese",
            optionB = "Spanish",
            optionC = "Italy",
            optionD = "Portugal",
            optionE = "French",
            correctOption = "A",
            explanation = "Brezilya'da (Brazil) konuşulan ana dil Portekizce'dir (Portuguese).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q3",
            unitTitle = "Countries and nationalities",
            questionText = "3. Canberra, the _____ capital, is beautiful in the spring.",
            optionA = "English",
            optionB = "Australia",
            optionC = "Brazilian",
            optionD = "Australian",
            optionE = "British",
            correctOption = "D",
            explanation = "Canberra, Avustralya'nın başkentidir; sıfat olarak 'Australian capital' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q4",
            unitTitle = "Countries and nationalities",
            questionText = "4. Tequila is a _____ drink that is famous all over the world.",
            optionA = "Mexico",
            optionB = "Portuguese",
            optionC = "Mexican",
            optionD = "Spanish",
            optionE = "Greek",
            correctOption = "C",
            explanation = "Tekila Meksika'ya (Mexico) özgü bir içecektir; 'Mexican drink' denir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q5",
            unitTitle = "Countries and nationalities",
            questionText = "5. Paolo learned to speak _____ when he moved to London last year.",
            optionA = "English",
            optionB = "Ireland",
            optionC = "England",
            optionD = "American",
            optionE = "Russian",
            correctOption = "A",
            explanation = "Londra'ya taşındığında İngilizce (English) konuşmayı öğrendi.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q6",
            unitTitle = "Countries and nationalities",
            questionText = "6. My favourite part of _____ was Athens, where we stayed for a month last year.",
            optionA = "Greek",
            optionB = "Greece",
            optionC = "Arabic",
            optionD = "Portugal",
            optionE = "Swedish",
            correctOption = "B",
            explanation = "Atina, Yunanistan'ın (Greece) başkentidir. 'part of Greece' ülke adı gerektirir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q7",
            unitTitle = "Countries and nationalities",
            questionText = "7. I love _____ food, especially pizza and pasta.",
            optionA = "Egyptian",
            optionB = "Italy",
            optionC = "Italian",
            optionD = "French",
            optionE = "Spanish",
            correctOption = "C",
            explanation = "Pizza ve makarna İtalyan (Italian) mutfağına aittir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q8",
            unitTitle = "Countries and nationalities",
            questionText = "8. When I visited _____, I stayed with a family in Stockholm.",
            optionA = "Germany",
            optionB = "Ireland",
            optionC = "Greece",
            optionD = "Sweden",
            optionE = "Brazil",
            correctOption = "D",
            explanation = "Stockholm, İsveç'in (Sweden) başkentidir. Ülke adı 'Sweden' gereklidir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q9",
            unitTitle = "Countries and nationalities",
            questionText = "9. _____ is a beautiful country on the west coast of Africa.",
            optionA = "Nigeria",
            optionB = "India",
            optionC = "Greece",
            optionD = "Germany",
            optionE = "Canada",
            correctOption = "A",
            explanation = "Nijerya (Nigeria), Batı Afrika kıyısında yer alan bir ülkedir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t8_q10",
            unitTitle = "Countries and nationalities",
            questionText = "10. Cairo is the capital city of _____.",
            optionA = "Egyptian",
            optionB = "Arab",
            optionC = "Italian",
            optionD = "Egypt",
            optionE = "Spain",
            correctOption = "D",
            explanation = "Kahire (Cairo), Mısır'ın (Egypt) başkentidir.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic8InlineChoicesStep1 = listOf(
        InlineChoiceItem("Canberra is the capital city of ", "Australia", "Australian", "Australia", ", and people there speak English.", "🇦🇺", "Avustralya"),
        InlineChoiceItem("People from Brazil speak ", "Portuguese", "Spanish", "Portuguese", " as their official language.", "🇧🇷", "Portekizce"),
        InlineChoiceItem("Ottawa is the ", "Canadian", "Canada", "Canadian", " capital, where English and French are spoken.", "🇨🇦", "Kanada başkenti"),
        InlineChoiceItem("Beijing is the famous capital city of ", "China", "Chinese", "China", ".", "🇨🇳", "Çin"),
        InlineChoiceItem("In Egypt, most citizens speak ", "Arabic", "French", "Arabic", " as their native tongue.", "🇪🇬", "Arapça"),
        InlineChoiceItem("Paris is the romantic capital of ", "France", "French", "France", ".", "🇫🇷", "Fransa"),
        InlineChoiceItem("Berlin is a vibrant city in ", "Germany", "German", "Germany", ".", "🇩🇪", "Almanya"),
        InlineChoiceItem("Athens is the ancient capital city of ", "Greece", "Greek", "Greece", ".", "🇬🇷", "Yunanistan"),
        InlineChoiceItem("A person from India is called an ", "Indian", "India", "Indian", " citizen.", "🇮🇳", "Hintli"),
        InlineChoiceItem("Dublin is the historic capital of ", "Ireland", "Irish", "Ireland", ".", "🇮🇪", "İrlanda")
    )

    private val a1Topic8InlineChoicesStep2 = listOf(
        InlineChoiceItem("Rome is the capital city of ", "Italy", "Italian", "Italy", ", famous for delicious food.", "🇮🇹", "İtalya"),
        InlineChoiceItem("Tokyo is the bustling capital of ", "Japan", "Japanese", "Japan", ".", "🇯🇵", "Japonya"),
        InlineChoiceItem("People in Mexico speak ", "Spanish", "English", "Spanish", " as their primary language.", "🇲🇽", "İspanyolca"),
        InlineChoiceItem("Lagos is the largest city in ", "Nigeria", "Nigerian", "Nigeria", ".", "🇳🇬", "Nijerya"),
        InlineChoiceItem("Moscow is the capital city of ", "Russia", "Russian", "Russia", ".", "🇷🇺", "Rusya"),
        InlineChoiceItem("Seoul is the dynamic capital of ", "South Korea", "Korean", "South Korea", ".", "🇰🇷", "Güney Kore"),
        InlineChoiceItem("Madrid is the capital and largest city in ", "Spain", "Spanish", "Spain", ".", "🇪🇸", "İspanya"),
        InlineChoiceItem("Stockholm is the beautiful capital of ", "Sweden", "Swedish", "Sweden", ".", "🇸🇪", "İsveç"),
        InlineChoiceItem("London is the capital of the ", "United Kingdom", "British", "United Kingdom", ".", "🇬🇧", "Birleşik Krallık"),
    )

    val a1Topic9BlankFill1WordBank = listOf(
        "bakery", "chemist's", "clothing store", "corner shop", "furniture store", "gift shop", "hardware store", "jewelry store", "pet store", "toy store"
    )

    private val a1Topic9BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t9_bf1_1",
            label = "1.",
            beforeBlank = "There were lots of sweet animals at the ",
            afterBlank = ".",
            correctAnswer = "pet store",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_2",
            label = "2.",
            beforeBlank = "We bought a new bed from the ",
            afterBlank = ".",
            correctAnswer = "furniture store",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_3",
            label = "3.",
            beforeBlank = "I'm going to the ",
            afterBlank = " to buy some bread.",
            correctAnswer = "bakery",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_4",
            label = "4.",
            beforeBlank = "My husband bought me a ring from the ",
            afterBlank = ".",
            correctAnswer = "jewelry store",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_5",
            label = "5.",
            beforeBlank = "I went to the ",
            afterBlank = " to buy some medicine.",
            correctAnswer = "chemist's",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_6",
            label = "6.",
            beforeBlank = "We got the Christmas presents for the children at the ",
            afterBlank = ".",
            correctAnswer = "toy store",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_7",
            label = "7.",
            beforeBlank = "Sara went to the ",
            afterBlank = " to buy a present for her mother.",
            correctAnswer = "gift shop",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_8",
            label = "8.",
            beforeBlank = "You can buy a magazine from the ",
            afterBlank = ".",
            correctAnswer = "corner shop",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_9",
            label = "9.",
            beforeBlank = "I saw some beautiful jeans at the ",
            afterBlank = " in town.",
            correctAnswer = "clothing store",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf1_10",
            label = "10.",
            beforeBlank = "Dad bought some tools from the ",
            afterBlank = ".",
            correctAnswer = "hardware store",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic9BlankFill2WordBank = listOf(
        "13 dollars.", "any winter coats?", "credit card?", "does this watch cost?", "for a pair of jeans.",
        "I help you?", "in cash.", "looking. Thanks.", "these shoes cost?", "this t-shirt?"
    )

    private val a1Topic9BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t9_bf2_1",
            label = "1.",
            beforeBlank = "How can ",
            afterBlank = "",
            correctAnswer = "I help you?",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_2",
            label = "2.",
            beforeBlank = "I'm just ",
            afterBlank = "",
            correctAnswer = "looking. Thanks.",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_3",
            label = "3.",
            beforeBlank = "How much do ",
            afterBlank = "",
            correctAnswer = "these shoes cost?",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_4",
            label = "4.",
            beforeBlank = "I'm looking ",
            afterBlank = "",
            correctAnswer = "for a pair of jeans.",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_5",
            label = "5.",
            beforeBlank = "Do you have ",
            afterBlank = "",
            correctAnswer = "any winter coats?",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_6",
            label = "6.",
            beforeBlank = "I'll pay ",
            afterBlank = "",
            correctAnswer = "in cash.",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_7",
            label = "7.",
            beforeBlank = "Can I pay by ",
            afterBlank = "",
            correctAnswer = "credit card?",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_8",
            label = "8.",
            beforeBlank = "How much ",
            afterBlank = "",
            correctAnswer = "does this watch cost?",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_9",
            label = "9.",
            beforeBlank = "It's ",
            afterBlank = "",
            correctAnswer = "13 dollars.",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t9_bf2_10",
            label = "10.",
            beforeBlank = "How much is ",
            afterBlank = "",
            correctAnswer = "this t-shirt?",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic9TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t9_q1",
            unitTitle = "Shops and shopping",
            questionText = "1. I bought a new television from the _____.",
            optionA = "electronics store",
            optionB = "newsagent’s",
            optionC = "stationery store",
            optionD = "pharmacy",
            optionE = "bookstore",
            correctOption = "A",
            explanation = "Televizyon ve elektronik eşyalar elektronik mağazasından (electronics store) satın alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q2",
            unitTitle = "Shops and shopping",
            questionText = "2. The _____ at the end of the street sells lots of pens and notebooks.",
            optionA = "pharmacy",
            optionB = "toy store",
            optionC = "stationery store",
            optionD = "pet store",
            optionE = "shoe store",
            correctOption = "C",
            explanation = "Kalem ve defter gibi yazı araçları kırtasiyeden (stationery store) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q3",
            unitTitle = "Shops and shopping",
            questionText = "3. Tom bought his wife some roses from the _____.",
            optionA = "hardware store",
            optionB = "electronics store",
            optionC = "flower shop",
            optionD = "shoe store",
            optionE = "bakery",
            correctOption = "C",
            explanation = "Gül ve çiçek buketleri çiçekçiden (flower shop) satın alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q4",
            unitTitle = "Shops and shopping",
            questionText = "4. Alice bought a pair of boots from the _____.",
            optionA = "pet shop",
            optionB = "shoe store",
            optionC = "chemist’s",
            optionD = "hardware store",
            optionE = "bookstore",
            correctOption = "B",
            explanation = "Çizme ve ayakkabılar ayakkabı mağazasından (shoe store) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q5",
            unitTitle = "Shops and shopping",
            questionText = "5. I could smell fresh bread when I walked past the _____.",
            optionA = "shoe store",
            optionB = "chemist’s",
            optionC = "gift shop",
            optionD = "bakery",
            optionE = "toy store",
            correctOption = "D",
            explanation = "Taze ekmek kokusu fırından (bakery) gelir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q6",
            unitTitle = "Shops and shopping",
            questionText = "6. I saw lots of beautiful necklaces at the _____.",
            optionA = "jewelry store",
            optionB = "chemist’s",
            optionC = "hardware store",
            optionD = "electronics store",
            optionE = "pet store",
            correctOption = "A",
            explanation = "Kolye ve mücevherler kuyumcudan (jewelry store) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q7",
            unitTitle = "Shops and shopping",
            questionText = "7. I’m going to the _____ to buy some cheese.",
            optionA = "electronics shop",
            optionB = "flower shop",
            optionC = "grocery store",
            optionD = "pet store",
            optionE = "shoe store",
            correctOption = "C",
            explanation = "Peynir ve gıda maddeleri bakkal veya marketten (grocery store) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q8",
            unitTitle = "Shops and shopping",
            questionText = "8. I bought a beautiful golden fish at the _____.",
            optionA = "hardware store",
            optionB = "pet store",
            optionC = "supermarket",
            optionD = "flower shop",
            optionE = "bakery",
            correctOption = "B",
            explanation = "Akvaryum balıkları evcil hayvan dükkanından (pet store) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q9",
            unitTitle = "Shops and shopping",
            questionText = "9. We went to the _____ to buy some pills.",
            optionA = "bakery",
            optionB = "chemist's",
            optionC = "stationery store",
            optionD = "supermarket",
            optionE = "toy store",
            correctOption = "B",
            explanation = "Hap ve ilaçlar eczaneden (chemist's) alınır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t9_q10",
            unitTitle = "Shops and shopping",
            questionText = "10. Mary is going to the _____ to buy a dress for the party.",
            optionA = "clothing store",
            optionB = "pet shop",
            optionC = "hardware store",
            optionD = "gift shop",
            optionE = "bookstore",
            correctOption = "A",
            explanation = "Parti elbisesi giyim mağazasından (clothing store) satın alınır.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic9InlineChoicesStep1 = listOf(
        InlineChoiceItem("When you need fresh bread, buns, or pastries, visit the ", "bakery", "pet store", "bakery", ".", "🥖", "fırın"),
        InlineChoiceItem("If you have a fever and need medicine, go to the ", "pharmacy", "shoe store", "pharmacy", ".", "💊", "eczane"),
        InlineChoiceItem("We bought a pair of comfortable running sneakers at the ", "shoe store", "flower shop", "shoe store", ".", "👟", "ayakkabı mağazası"),
        InlineChoiceItem("Children love looking at puzzles and teddy bears in the ", "toy store", "furniture store", "toy store", ".", "🧸", "oyuncakçı"),
        InlineChoiceItem("Dad needed screws, paint, and a hammer from the ", "hardware store", "bakery", "hardware store", ".", "🔨", "nalbur"),
        InlineChoiceItem("You can buy sparkling rings and gold necklaces at the ", "jewelry store", "grocery store", "jewelry store", ".", "💍", "kuyumcu"),
        InlineChoiceItem("He bought a gorgeous bouquet of red roses from the ", "flower shop", "electronics store", "flower shop", ".", "💐", "çiçekçi"),
        InlineChoiceItem("We bought bird seeds and a soft collar for our puppy at the ", "pet store", "furniture store", "pet store", ".", "🐱", "evcil hayvan dükkanı"),
        InlineChoiceItem("We chose a dining table, chairs, and a double bed at the ", "furniture store", "pharmacy", "furniture store", ".", "🛋️", "mobilya mağazası"),
        InlineChoiceItem("Tourists visit the ", "gift shop", "hardware store", "gift shop", " to buy nice souvenirs and magnets.", "🎁", "hediyelik eşya dükkanı")
    )

    private val a1Topic9InlineChoicesStep2 = listOf(
        InlineChoiceItem("Late at night, you can buy milk and snacks at the local ", "corner shop", "furniture store", "corner shop", ".", "🏪", "mahalle bakkalı"),
        InlineChoiceItem("Students buy pens, notebooks, and rulers from the ", "stationery store", "flower shop", "stationery store", ".", "✏️", "kırtasiye"),
        InlineChoiceItem("They went to the ", "electronics store", "bakery", "electronics store", " to inspect new laptops and smart TVs.", "💻", "elektronik mağazası"),
        InlineChoiceItem("The store assistant greeted me with, 'How can I ", "help", "pay", "help", " you today?'", "🤝", "yardım etmek"),
        InlineChoiceItem("When asked by the clerk, I said, 'I am just ", "looking", "costing", "looking", ", thank you.'", "👀", "bakmak"),
        InlineChoiceItem("'Excuse me, how much ", "do", "is", "do", " these stylish boots cost?'", "👢", "ne kadar"),
        InlineChoiceItem("'Excuse me, how much ", "is", "do", "is", " this cotton t-shirt?'", "👕", "ne kadar"),
        InlineChoiceItem("I will pay by credit ", "card", "cash", "card", " using the contactless machine.", "💳", "kartla"),
        InlineChoiceItem("I do not have my card with me, so I will pay in ", "cash", "receipt", "cash", ".", "💵", "nakit"),
    )

    val a1Topic10BlankFill1WordBank = listOf(
        "arms", "back", "ears", "eyes", "feet", "fingers", "head", "knees", "teeth", "tongue"
    )

    private val a1Topic10BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t10_bf1_1",
            label = "1.",
            beforeBlank = "Sara is holding the baby in her ",
            afterBlank = ".",
            correctAnswer = "arms",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_2",
            label = "2.",
            beforeBlank = "Open your mouth and show me your ",
            afterBlank = ".",
            correctAnswer = "tongue",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_3",
            label = "3.",
            beforeBlank = "I brush my ",
            afterBlank = " three times a day.",
            correctAnswer = "teeth",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_4",
            label = "4.",
            beforeBlank = "The baby’s ",
            afterBlank = " were closed because it was sleeping.",
            correctAnswer = "eyes",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_5",
            label = "5.",
            beforeBlank = "I have five ",
            afterBlank = " on each hand.",
            correctAnswer = "fingers",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_6",
            label = "6.",
            beforeBlank = "Your ",
            afterBlank = " are in the middle of your legs.",
            correctAnswer = "knees",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_7",
            label = "7.",
            beforeBlank = "John is lying on his ",
            afterBlank = ", looking up at the sky.",
            correctAnswer = "back",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_8",
            label = "8.",
            beforeBlank = "Ken is wearing a blue hat on his ",
            afterBlank = ".",
            correctAnswer = "head",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_9",
            label = "9.",
            beforeBlank = "My ",
            afterBlank = " were cold, so I put on some warm socks.",
            correctAnswer = "feet",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf1_10",
            label = "10.",
            beforeBlank = "The music was very loud, so I covered my ",
            afterBlank = " with my hands.",
            correctAnswer = "ears",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic10BlankFill2WordBank = listOf(
        "eyes", "feet", "finger", "hand", "head", "mouth", "nose", "stomach", "teeth", "toes"
    )

    private val a1Topic10BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t10_bf2_1",
            label = "1.",
            beforeBlank = "My ",
            afterBlank = " hurt when I wear these shoes.",
            correctAnswer = "feet",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_2",
            label = "2.",
            beforeBlank = "Claudia has blonde hair and blue ",
            afterBlank = ".",
            correctAnswer = "eyes",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_3",
            label = "3.",
            beforeBlank = "Tony's ",
            afterBlank = " often hurts because he eats a lot of cake.",
            correctAnswer = "stomach",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_4",
            label = "4.",
            beforeBlank = "We have five ",
            afterBlank = " on each foot.",
            correctAnswer = "toes",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_5",
            label = "5.",
            beforeBlank = "I can't see the top of Jim's ",
            afterBlank = " because he is wearing a hat.",
            correctAnswer = "head",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_6",
            label = "6.",
            beforeBlank = "Sally was wearing a ring on her ",
            afterBlank = ".",
            correctAnswer = "finger",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_7",
            label = "7.",
            beforeBlank = "Most adults have 34 ",
            afterBlank = " in their mouth.",
            correctAnswer = "teeth",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_8",
            label = "8.",
            beforeBlank = "Polly holds her mother's ",
            afterBlank = " when they cross the road.",
            correctAnswer = "hand",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_9",
            label = "9.",
            beforeBlank = "When Ken opened his ",
            afterBlank = ", I could see his white teeth.",
            correctAnswer = "mouth",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t10_bf2_10",
            label = "10.",
            beforeBlank = "The smell was very bad, so I covered my ",
            afterBlank = ".",
            correctAnswer = "nose",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic10TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t10_q1",
            unitTitle = "Parts of the Body",
            questionText = "1. Your ______ is in the middle of your face.",
            optionA = "eyes",
            optionB = "shoulders",
            optionC = "back",
            optionD = "nose",
            optionE = "mouth",
            correctOption = "D",
            explanation = "Burun (nose) yüzün ortasında yer alır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q2",
            unitTitle = "Parts of the Body",
            questionText = "2. My feet are so cold that I can't feel my ______.",
            optionA = "fingers",
            optionB = "toes",
            optionC = "eyes",
            optionD = "ears",
            optionE = "legs",
            correctOption = "B",
            explanation = "Ayak parmakları (toes) ayaklarda bulunur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q3",
            unitTitle = "Parts of the Body",
            questionText = "3. Tom was wearing shorts, so I could see his ______.",
            optionA = "arms",
            optionB = "ears",
            optionC = "legs",
            optionD = "eyes",
            optionE = "chest",
            correctOption = "C",
            explanation = "Şort giyildiğinde bacaklar (legs) görünür.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q4",
            unitTitle = "Parts of the Body",
            questionText = "4. Your hands are at the end of your ______.",
            optionA = "arms",
            optionB = "legs",
            optionC = "shoulders",
            optionD = "eyes",
            optionE = "knees",
            correctOption = "A",
            explanation = "Eller kolların (arms) ucunda yer alır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q5",
            unitTitle = "Parts of the Body",
            questionText = "5. Henry has a big tattoo on his ______.",
            optionA = "ears",
            optionB = "eyes",
            optionC = "toes",
            optionD = "chest",
            optionE = "tongue",
            correctOption = "D",
            explanation = "Dövme göğüs (chest) bölgesindedir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q6",
            unitTitle = "Parts of the Body",
            questionText = "6. Fred opened his ______ and started to speak.",
            optionA = "ears",
            optionB = "mouth",
            optionC = "nose",
            optionD = "fingers",
            optionE = "shoulders",
            correctOption = "B",
            explanation = "Konuşmak için ağız (mouth) açılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q7",
            unitTitle = "Parts of the Body",
            questionText = "7. Dan is holding a pencil in his ______.",
            optionA = "head",
            optionB = "nose",
            optionC = "stomach",
            optionD = "hand",
            optionE = "feet",
            correctOption = "D",
            explanation = "Kalem el (hand) ile tutulur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q8",
            unitTitle = "Parts of the Body",
            questionText = "8. After eating a big lunch, my ______ was full.",
            optionA = "nose",
            optionB = "stomach",
            optionC = "arms",
            optionD = "back",
            optionE = "knees",
            correctOption = "B",
            explanation = "Yemekten sonra mide / karın (stomach) dolar.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q9",
            unitTitle = "Parts of the Body",
            questionText = "9. She kissed her husband on the _____.",
            optionA = "ears",
            optionB = "eyes",
            optionC = "feet",
            optionD = "lips",
            optionE = "shoulders",
            correctOption = "D",
            explanation = "Dudaklardan (lips) öptü.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t10_q10",
            unitTitle = "Parts of the Body",
            questionText = "10. Your ______ are at the top of your arms.",
            optionA = "shoulders",
            optionB = "ears",
            optionC = "feet",
            optionD = "eyes",
            optionE = "fingers",
            correctOption = "A",
            explanation = "Omuzlar (shoulders) kolların en üst kısmında bulunur.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic10InlineChoicesStep1 = listOf(
        InlineChoiceItem("When you agree with someone and say yes, you nod your ", "head", "knee", "head", " up and down.", "🗣️", "baş / kafa"),
        InlineChoiceItem("We look at the beautiful sunrise using both of our ", "eyes", "ears", "eyes", ".", "👁️", "gözler"),
        InlineChoiceItem("Listen carefully to the teacher's instructions with your ", "ears", "teeth", "ears", ".", "👂", "kulaklar"),
        InlineChoiceItem("The human ", "nose", "back", "nose", " is used for breathing and smelling flowers.", "👃", "burun"),
        InlineChoiceItem("Open your ", "mouth", "stomach", "mouth", " wide so the dentist can examine you.", "👄", "ağız"),
        InlineChoiceItem("She smiled and applied red lipstick to her ", "lips", "arms", "lips", ".", "💄", "dudaklar"),
        InlineChoiceItem("Dentists recommend brushing your ", "teeth", "toes", "teeth", " twice every day.", "🪥", "dişler"),
        InlineChoiceItem("You use your ", "tongue", "ears", "tongue", " to taste sweet honey and spicy food.", "👅", "dil"),
        InlineChoiceItem("A warm scarf wraps gently around your ", "neck", "knees", "neck", " during chilly winter days.", "🧣", "boyun"),
        InlineChoiceItem("He carried a heavy school backpack across both of his ", "shoulders", "feet", "shoulders", ".", "🎒", "omuzlar")
    )

    private val a1Topic10InlineChoicesStep2 = listOf(
        InlineChoiceItem("From your shoulders down to your wrists, you have two long ", "arms", "knees", "arms", ".", "💪", "kollar"),
        InlineChoiceItem("You write, type on keyboards, and clap using your two ", "hands", "ears", "hands", ".", "✋", "eller"),
        InlineChoiceItem("Humans have four fingers and one thumb, making five ", "fingers", "toes", "fingers", " on each hand.", "🖐️", "el parmakları"),
        InlineChoiceItem("The front part of your upper body between your neck and stomach is the ", "chest", "back", "chest", ".", "🫁", "göğüs"),
        InlineChoiceItem("When you eat dinner, the swallowed food travels down to your ", "stomach", "tongue", "stomach", ".", "🤰", "mide / karın"),
        InlineChoiceItem("Sleeping flat on your ", "back", "nose", "back", " can help keep your spine straight.", "🛌", "sırt"),
        InlineChoiceItem("Athletes run, jump, and pedal bicycles with their strong ", "legs", "arms", "legs", ".", "🦵", "bacaklar"),
        InlineChoiceItem("The flexible joints located in the middle of each leg are your ", "knees", "shoulders", "knees", ".", "🦵", "dizler"),
    )

    val a1Topic11BlankFill1WordBank = listOf(
        "boots", "fit", "get dressed", "gloves", "jeans", "put on", "shirt", "suits", "tie", "underpants"
    )

    private val a1Topic11BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t11_bf1_1",
            label = "1.",
            beforeBlank = "Sam is wearing a smart, white ",
            afterBlank = " with his suit.",
            correctAnswer = "shirt",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_2",
            label = "2.",
            beforeBlank = "Sara bought a pair of blue ",
            afterBlank = ".",
            correctAnswer = "jeans",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_3",
            label = "3.",
            beforeBlank = "I always ",
            afterBlank = " my jacket before I go outside.",
            correctAnswer = "put on",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_4",
            label = "4.",
            beforeBlank = "Before putting on your trousers, don't forget to put on your clean ",
            afterBlank = ".",
            correctAnswer = "underpants",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_5",
            label = "5.",
            beforeBlank = "It is a rainy day, so I am wearing ",
            afterBlank = " on my feet.",
            correctAnswer = "boots",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_6",
            label = "6.",
            beforeBlank = "I always have a shower and then I ",
            afterBlank = ".",
            correctAnswer = "get dressed",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_7",
            label = "7.",
            beforeBlank = "These shoes don't ",
            afterBlank = " me. They're too small.",
            correctAnswer = "fit",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_8",
            label = "8.",
            beforeBlank = "Fred is wearing ",
            afterBlank = " to keep his hands warm.",
            correctAnswer = "gloves",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_9",
            label = "9.",
            beforeBlank = "Ron is wearing a black suit with a black ",
            afterBlank = ".",
            correctAnswer = "tie",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf1_10",
            label = "10.",
            beforeBlank = "All the men at the conference are wearing ",
            afterBlank = ".",
            correctAnswer = "suits",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic11BlankFill2WordBank = listOf(
        "dress", "hang up", "hat", "pants", "scarf", "size", "take off", "the laundry", "try on", "wear"
    )

    private val a1Topic11BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t11_bf2_1",
            label = "1.",
            beforeBlank = "Tom is wearing a new pair of ",
            afterBlank = ".",
            correctAnswer = "pants",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_2",
            label = "2.",
            beforeBlank = "Tina is wearing a ",
            afterBlank = " around her neck.",
            correctAnswer = "scarf",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_3",
            label = "3.",
            beforeBlank = "Please ",
            afterBlank = " your dirty shoes before coming inside.",
            correctAnswer = "take off",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_4",
            label = "4.",
            beforeBlank = "The girl is wearing a long ",
            afterBlank = ".",
            correctAnswer = "dress",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_5",
            label = "5.",
            beforeBlank = "Anna was wearing a green ",
            afterBlank = " on her head.",
            correctAnswer = "hat",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_6",
            label = "6.",
            beforeBlank = "I always ",
            afterBlank = " clothes before I buy them.",
            correctAnswer = "try on",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_7",
            label = "7.",
            beforeBlank = "These jeans are too small for me. Do you have them in a larger ",
            afterBlank = "?",
            correctAnswer = "size",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_8",
            label = "8.",
            beforeBlank = "I always ",
            afterBlank = " my coat after taking it off.",
            correctAnswer = "hang up",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_9",
            label = "9.",
            beforeBlank = "The children ",
            afterBlank = " a uniform to school.",
            correctAnswer = "wear",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t11_bf2_10",
            label = "10.",
            beforeBlank = "All my clothes are dirty. I need to do ",
            afterBlank = ".",
            correctAnswer = "the laundry",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic11TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t11_q1",
            unitTitle = "Clothes",
            questionText = "1. Tina is wearing a _____ with pink buttons.",
            optionA = "jeans",
            optionB = "boots",
            optionC = "blouse",
            optionD = "shorts",
            optionE = "socks",
            correctOption = "C",
            explanation = "Düğmeli kadın üst giysisi bluzdur (blouse).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q2",
            unitTitle = "Clothes",
            questionText = "2. I am feeling hot, so I will _____ my jacket.",
            optionA = "put on",
            optionB = "take off",
            optionC = "wear",
            optionD = "suit",
            optionE = "hang up",
            correctOption = "B",
            explanation = "Sıcak hissedildiğinde ceket çıkarmak için 'take off' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q3",
            unitTitle = "Clothes",
            questionText = "3. Sam is wearing blue _____ on his feet.",
            optionA = "jeans",
            optionB = "socks",
            optionC = "gloves",
            optionD = "dress",
            optionE = "hat",
            correctOption = "B",
            explanation = "Ayağa giyilen şey çoraptır (socks).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q4",
            unitTitle = "Clothes",
            questionText = "4. When you wear this _____, I can see your legs.",
            optionA = "skirt",
            optionB = "blouse",
            optionC = "jeans",
            optionD = "pants",
            optionE = "sweater",
            correctOption = "A",
            explanation = "Etek (skirt) giyildiğinde bacaklar görünür.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q5",
            unitTitle = "Clothes",
            questionText = "5. I don't like these _____ because my feet hurt when I wear them.",
            optionA = "trousers",
            optionB = "dress",
            optionC = "shoes",
            optionD = "gloves",
            optionE = "scarf",
            correctOption = "C",
            explanation = "Ayağı acıtan eşya ayakkabılardır (shoes).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q6",
            unitTitle = "Clothes",
            questionText = "6. I am wearing a warm _____ over my T-shirt.",
            optionA = "jeans",
            optionB = "gloves",
            optionC = "sweater",
            optionD = "tie",
            optionE = "shorts",
            correctOption = "C",
            explanation = "Tişörtün üstüne giyilen sıcak tutan giysi kazaktır (sweater).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q7",
            unitTitle = "Clothes",
            questionText = "7. Please _____ your hat before you enter the classroom.",
            optionA = "take off",
            optionB = "wear",
            optionC = "put on",
            optionD = "fit",
            optionE = "try on",
            correctOption = "A",
            explanation = "Sınıfa girmeden önce şapkayı çıkarmak için 'take off' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q8",
            unitTitle = "Clothes",
            questionText = "8. These shoes are the wrong _____; they're too big for me.",
            optionA = "wear",
            optionB = "size",
            optionC = "gloves",
            optionD = "fit",
            optionE = "coat",
            correctOption = "B",
            explanation = "Ayakkabı numarası / beden için 'size' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q9",
            unitTitle = "Clothes",
            questionText = "9. In summer, I usually wear _____ instead of trousers.",
            optionA = "shoes",
            optionB = "gloves",
            optionC = "boots",
            optionD = "shorts",
            optionE = "scarf",
            correctOption = "D",
            explanation = "Yazın pantolon yerine şort (shorts) giyilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t11_q10",
            unitTitle = "Clothes",
            questionText = "10. Anna is _____ in her bedroom.",
            optionA = "putting on",
            optionB = "taking off",
            optionC = "getting dressed",
            optionD = "fitting",
            optionE = "trying on",
            correctOption = "C",
            explanation = "Yatak odasında giyinmek için 'getting dressed' kalıbı kullanılır.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic11InlineChoicesStep1 = listOf(
        InlineChoiceItem("For job interviews and formal business meetings, men usually wear a dark ", "suit", "shorts", "suit", ".", "🤵", "takım elbise"),
        InlineChoiceItem("A smart long-sleeved ", "shirt", "socks", "shirt", " with front buttons is worn with a tie.", "👔", "gömlek"),
        InlineChoiceItem("At the wedding, she wore an elegant floral evening ", "dress", "jeans", "dress", ".", "👗", "elbise"),
        InlineChoiceItem("On hot summer afternoons, people prefer wearing cool denim ", "shorts", "coat", "shorts", " instead of trousers.", "🩳", "şort"),
        InlineChoiceItem("Blue denim ", "jeans", "gloves", "jeans", " are popular, durable trousers worn around the world.", "👖", "kot pantolon"),
        InlineChoiceItem("When the temperature drops in autumn, wear a thick woollen ", "sweater", "shorts", "sweater", " over your shirt.", "🧶", "kazak"),
        InlineChoiceItem("She paired a silk pleated ", "skirt", "tie", "skirt", " with high-heeled shoes.", "👗", "etek"),
        InlineChoiceItem("A professional woman often wears a tailored white ", "blouse", "socks", "blouse", " to the office.", "👚", "bluz"),
        InlineChoiceItem("When it starts snowing heavily, put on a thick winter ", "coat", "shorts", "coat", " to stay warm.", "🧥", "kaban / palto"),
        InlineChoiceItem("Under your trousers and outerwear, you should always put on fresh ", "underwear", "boots", "underwear", ".", "🩲", "iç çamaşırı")
    )

    private val a1Topic11InlineChoicesStep2 = listOf(
        InlineChoiceItem("In freezing winter weather, wear leather ", "boots", "sandals", "boots", " that cover your feet and ankles.", "🥾", "bot / çizme"),
        InlineChoiceItem("Keep your fingers warm in cold snow by wearing woollen ", "gloves", "ties", "gloves", ".", "🧤", "eldiven"),
        InlineChoiceItem("He wrapped a long cashmere ", "scarf", "belt", "scarf", " around his cold neck.", "🧣", "atkı / eşarp"),
        InlineChoiceItem("Wear a broad-brimmed sun ", "hat", "sock", "hat", " to shield your face at the sunny beach.", "👒", "şapka"),
        InlineChoiceItem("Before stepping inside a carpeted house, make sure to ", "take off", "put on", "take off", " your shoes.", "👞", "çıkarmak"),
        InlineChoiceItem("Always ", "try on", "hang up", "try on", " shoes in the store to verify they fit comfortably.", "👟", "denemek"),
        InlineChoiceItem("These trousers are too tight; they don't ", "fit", "wear", "fit", " me properly.", "📏", "bedeni uymak"),
        InlineChoiceItem("After removing your jacket, ", "hang up", "take off", "hang up", " it in the wardrobe on a hanger.", "🪝", "asmak"),
        InlineChoiceItem("On weekend mornings, we wash dirty garments and do the ", "laundry", "suit", "laundry", ".", "🧺", "çamaşır yıkamak"),
    )

    val a1Topic12BlankFill1WordBank = listOf(
        "armchair", "balcony", "bedside", "coffee", "cupboard", "desk", "door", "drawer", "sink", "wardrobe"
    )

    private val a1Topic12BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t12_bf1_1",
            label = "1.",
            beforeBlank = "I like to sit in this ",
            afterBlank = " to watch TV. It's very comfortable.",
            correctAnswer = "armchair",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_2",
            label = "2.",
            beforeBlank = "In my bedroom, I have a big ",
            afterBlank = " with lots of clothes in it.",
            correctAnswer = "wardrobe",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_3",
            label = "3.",
            beforeBlank = "Please leave the tea and cookies on the ",
            afterBlank = " table.",
            correctAnswer = "coffee",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_4",
            label = "4.",
            beforeBlank = "Open that ",
            afterBlank = " and take out three glasses.",
            correctAnswer = "cupboard",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_5",
            label = "5.",
            beforeBlank = "I keep my alarm clock on my ",
            afterBlank = " table.",
            correctAnswer = "bedside",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_6",
            label = "6.",
            beforeBlank = "There's a computer and a lamp on the ",
            afterBlank = ".",
            correctAnswer = "desk",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_7",
            label = "7.",
            beforeBlank = "All the dirty dishes are in the ",
            afterBlank = ".",
            correctAnswer = "sink",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_8",
            label = "8.",
            beforeBlank = "Please close the ",
            afterBlank = " when you leave.",
            correctAnswer = "door",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_9",
            label = "9.",
            beforeBlank = "They have a spectacular sea view from the ",
            afterBlank = ".",
            correctAnswer = "balcony",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf1_10",
            label = "10.",
            beforeBlank = "I keep my socks in the top ",
            afterBlank = ".",
            correctAnswer = "drawer",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic12BlankFill2WordBank = listOf(
        "bathroom", "bed", "bedroom", "fridge", "kitchen", "lamp", "sofa", "study", "wardrobe", "window"
    )

    private val a1Topic12BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t12_bf2_1",
            label = "1.",
            beforeBlank = "Every morning, I wake up in my comfortable ",
            afterBlank = " and get up.",
            correctAnswer = "bed",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_2",
            label = "2.",
            beforeBlank = "Then, I go to the ",
            afterBlank = " to brush my teeth and take a quick shower.",
            correctAnswer = "bathroom",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_3",
            label = "3.",
            beforeBlank = "After that, I go back into my ",
            afterBlank = " to pick out my clothes from the wardrobe.",
            correctAnswer = "bedroom",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_4",
            label = "4.",
            beforeBlank = "After that, I go back into my bedroom to pick out my clothes from the ",
            afterBlank = ".",
            correctAnswer = "wardrobe",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_5",
            label = "5.",
            beforeBlank = "For breakfast, I go to the ",
            afterBlank = ", and I get some orange juice from the fridge.",
            correctAnswer = "kitchen",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_6",
            label = "6.",
            beforeBlank = "I get some orange juice from the ",
            afterBlank = " and make toast using the toaster on the counter.",
            correctAnswer = "fridge",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_7",
            label = "7.",
            beforeBlank = "While I have my breakfast, I look through the ",
            afterBlank = " at the people and cars in the street.",
            correctAnswer = "window",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_8",
            label = "8.",
            beforeBlank = "After breakfast, it's time to work. I sit at my desk in the ",
            afterBlank = ", turn on the lamp, and start my computer.",
            correctAnswer = "study",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_9",
            label = "9.",
            beforeBlank = "I sit at my desk in the study, turn on the ",
            afterBlank = ", and start my computer.",
            correctAnswer = "lamp",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t12_bf2_10",
            label = "10.",
            beforeBlank = "At midday, I take a break and relax on the ",
            afterBlank = " in the living room.",
            correctAnswer = "sofa",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic12TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t12_q1",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "1. I keep all the clean dishes on a _____ over the sink.",
            optionA = "wardrobe",
            optionB = "bookshelf",
            optionC = "shelf",
            optionD = "fridge",
            optionE = "coffee table",
            correctOption = "C",
            explanation = "Lavabonun üzerindeki rafta (shelf) temiz tabaklar tutulur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q2",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "2. They keep all their old magazines in a big _____ in the living room.",
            optionA = "fridge",
            optionB = "bookcase",
            optionC = "hall",
            optionD = "rug",
            optionE = "ceiling",
            correctOption = "B",
            explanation = "Eski dergiler oturma odasındaki kitaplıkta (bookcase) saklanır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q3",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "3. This food is cold. Can you heat it in the _____?",
            optionA = "fridge",
            optionB = "lamp",
            optionC = "sink",
            optionD = "microwave",
            optionE = "wardrobe",
            correctOption = "D",
            explanation = "Soğuk yemek mikrodalgada (microwave) ısıtılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q4",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "4. When I drink a lot of water, I need to go to the _____.",
            optionA = "toilet",
            optionB = "shower",
            optionC = "garage",
            optionD = "hall",
            optionE = "balcony",
            correctOption = "A",
            explanation = "Çok su içildiğinde tuvalete (toilet) gidilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q5",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "5. Are you hungry? The chicken is in the _____.",
            optionA = "sink",
            optionB = "cooker",
            optionC = "drawer",
            optionD = "oven",
            optionE = "rug",
            correctOption = "D",
            explanation = "Pişen tavuk fırında (oven) bulunur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q6",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "6. We have a nice rug on our bedroom _____.",
            optionA = "floor",
            optionB = "wall",
            optionC = "ceiling",
            optionD = "bedside table",
            optionE = "stairs",
            correctOption = "A",
            explanation = "Kilim veya halı zemin / yer (floor) üzerine serilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q7",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "7. We eat all our meals in the _____.",
            optionA = "dining room",
            optionB = "bedroom",
            optionC = "floor",
            optionD = "drawer",
            optionE = "garage",
            correctOption = "A",
            explanation = "Yemekler yemek odasında (dining room) yenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q8",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "8. In our _____, we can park two cars.",
            optionA = "hall",
            optionB = "ceiling",
            optionC = "garage",
            optionD = "floor",
            optionE = "toilet",
            correctOption = "C",
            explanation = "Arabalar garaja (garage) park edilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q9",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "9. Every weekend, we have a barbecue in our _____.",
            optionA = "window",
            optionB = "cabinet",
            optionC = "kitchen",
            optionD = "backyard",
            optionE = "ceiling",
            correctOption = "D",
            explanation = "Barbekü evin arka bahçesinde (backyard) yapılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t12_q10",
            unitTitle = "The house: rooms, parts, and things",
            questionText = "10. They use an old _____ to cook their meals.",
            optionA = "fridge",
            optionB = "stove",
            optionC = "kitchen",
            optionD = "sink",
            optionE = "wardrobe",
            correctOption = "B",
            explanation = "Yemek pişirmek için ocak / soba (stove) kullanılır.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic12InlineChoicesStep1 = listOf(
        InlineChoiceItem("At night, we sleep peacefully in our comfortable ", "bedroom", "garage", "bedroom", ".", "🛏️", "yatak odası"),
        InlineChoiceItem("Brush your teeth and take a warm shower in the ", "bathroom", "balcony", "bathroom", ".", "🛁", "banyo"),
        InlineChoiceItem("The family gathers around the table for dinner in the ", "dining room", "hall", "dining room", ".", "🍽️", "yemek odası"),
        InlineChoiceItem("We sit and relax watching television in the ", "living room", "toilet", "living room", ".", "🛋️", "oturma odası / salon"),
        InlineChoiceItem("He works on his laptop and reads books quietly in the ", "study", "stairs", "study", ".", "📚", "çalışma odası"),
        InlineChoiceItem("Dad parks our family car securely inside the ", "garage", "ceiling", "garage", ".", "🚗", "garaj"),
        InlineChoiceItem("When guests enter through the front door, they step into the ", "hall", "roof", "hall", ".", "🚪", "antre / hol"),
        InlineChoiceItem("Step out onto the sunny ", "balcony", "drawer", "balcony", " to enjoy a beautiful city view.", "🌇", "balkon"),
        InlineChoiceItem("Open the glass ", "window", "carpet", "window", " to let fresh air and sunlight into the room.", "🪟", "pencere"),
        InlineChoiceItem("Walk carefully up the wooden ", "stairs", "sink", "stairs", " to go to the second floor.", "🪜", "merdiven")
    )

    private val a1Topic12InlineChoicesStep2 = listOf(
        InlineChoiceItem("Hang your winter coats and jackets inside the wooden ", "wardrobe", "cooker", "wardrobe", ".", "🚪", "gardırop"),
        InlineChoiceItem("Store cold milk, fresh cheese, and vegetables inside the ", "fridge", "oven", "fridge", ".", "🧊", "buzdolabı"),
        InlineChoiceItem("Mom baked delicious chocolate chip cookies inside the hot ", "oven", "rug", "oven", ".", "🥧", "fırın"),
        InlineChoiceItem("Heat up leftover soup quickly in the ", "microwave", "pillow", "microwave", ".", "📻", "mikrodalga"),
        InlineChoiceItem("Wash the greasy dinner plates and cups in the kitchen ", "sink", "bed", "sink", ".", "🚰", "lavabo / evye"),
        InlineChoiceItem("There is a soft patterned ", "rug", "ceiling", "rug", " on the floor next to my bed.", "🧶", "kilim / halı"),
        InlineChoiceItem("Turn on the desk ", "lamp", "curtain", "lamp", " when it gets dark in the evening.", "💡", "lamba / abajur"),
        InlineChoiceItem("Pull the bedroom ", "curtains", "shelves", "curtains", " closed at night to block outside streetlights.", "🪟", "perdeler"),
        InlineChoiceItem("He placed a glass of water on the small ", "bedside table", "cooker", "bedside table", " next to his bed.", "🛏️", "komodin"),
    )

    val a1Topic13BlankFill1WordBank = listOf(
        "bank", "cafe", "cinema", "downtown", "hospital", "hotel", "neighbourhood", "post office", "school", "village"
    )

    private val a1Topic13BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t13_bf1_1",
            label = "1.",
            beforeBlank = "There two good schools in the ",
            afterBlank = " where I live.",
            correctAnswer = "neighbourhood",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_2",
            label = "2.",
            beforeBlank = "I often meet my friends for coffee in the ",
            afterBlank = " on the corner.",
            correctAnswer = "cafe",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_3",
            label = "3.",
            beforeBlank = "He has an office ",
            afterBlank = ", where all the main stores and businesses are.",
            correctAnswer = "downtown",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_4",
            label = "4.",
            beforeBlank = "She teaches math in a very good ",
            afterBlank = ".",
            correctAnswer = "school",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_5",
            label = "5.",
            beforeBlank = "I went to the ",
            afterBlank = " to send a letter.",
            correctAnswer = "post office",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_6",
            label = "6.",
            beforeBlank = "I live in a small ",
            afterBlank = " in the countryside.",
            correctAnswer = "village",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_7",
            label = "7.",
            beforeBlank = "My father is a doctor; he works at the ",
            afterBlank = " in town.",
            correctAnswer = "hospital",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_8",
            label = "8.",
            beforeBlank = "We stayed in a nice ",
            afterBlank = " when we visited London last year.",
            correctAnswer = "hotel",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_9",
            label = "9.",
            beforeBlank = "I went to the ",
            afterBlank = " to get some money.",
            correctAnswer = "bank",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf1_10",
            label = "10.",
            beforeBlank = "We saw a great film when we went to the ",
            afterBlank = ".",
            correctAnswer = "cinema",
            hintTr = "",
            emoji = ""
        )
    )

    val a1Topic13BlankFill2WordBank = listOf(
        "airport", "bank", "city centre", "hospital", "museum", "park", "street", "theatre", "tourist attraction", "town"
    )

    private val a1Topic13BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t13_bf2_1",
            label = "1.",
            beforeBlank = "I come from a small ",
            afterBlank = " with just over 6,000 people living in it.",
            correctAnswer = "town",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_2",
            label = "2.",
            beforeBlank = "We had a wonderful time at the ",
            afterBlank = ". We saw a very good play.",
            correctAnswer = "theatre",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_3",
            label = "3.",
            beforeBlank = "The ",
            afterBlank = " near my house is full of tall trees and green grass.",
            correctAnswer = "park",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_4",
            label = "4.",
            beforeBlank = "We live near the ",
            afterBlank = ", so we often hear planes flying over our house.",
            correctAnswer = "airport",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_5",
            label = "5.",
            beforeBlank = "The houses on our ",
            afterBlank = " are all white.",
            correctAnswer = "street",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_6",
            label = "6.",
            beforeBlank = "Mary’s mother is a nurse at the local ",
            afterBlank = ".",
            correctAnswer = "hospital",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_7",
            label = "7.",
            beforeBlank = "I often go to the ",
            afterBlank = " to look at the old rocks and bones.",
            correctAnswer = "museum",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_8",
            label = "8.",
            beforeBlank = "I like to go to the shops and restaurants in the ",
            afterBlank = ".",
            correctAnswer = "city centre",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_9",
            label = "9.",
            beforeBlank = "Sagrada Familia is the most famous ",
            afterBlank = " in Barcelona.",
            correctAnswer = "tourist attraction",
            hintTr = "",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t13_bf2_10",
            label = "10.",
            beforeBlank = "I went to the ",
            afterBlank = " to put some money in my account.",
            correctAnswer = "bank",
            hintTr = "",
            emoji = ""
        )
    )

    private val a1Topic13TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t13_q1",
            unitTitle = "Places in a town",
            questionText = "1. He lives on a big _____ with a lot of traffic.",
            optionA = "avenue",
            optionB = "square",
            optionC = "park",
            optionD = "town",
            optionE = "village",
            correctOption = "A",
            explanation = "Yoğun trafiğin olduğu geniş cadde / bulvar için 'avenue' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q2",
            unitTitle = "Places in a town",
            questionText = "2. We waited for him on a bench in the _____ in front of the church.",
            optionA = "village",
            optionB = "square",
            optionC = "bus stop",
            optionD = "airport",
            optionE = "restaurant",
            correctOption = "B",
            explanation = "Kilisenin önündeki meydanda (square) bir bankta bekledik.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q3",
            unitTitle = "Places in a town",
            questionText = "3. We saw a wonderful play when we went to the _____.",
            optionA = "station",
            optionB = "avenue",
            optionC = "theatre",
            optionD = "road",
            optionE = "library",
            correctOption = "C",
            explanation = "Tiyatro oyunu (play) tiyatroda (theatre) izlenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q4",
            unitTitle = "Places in a town",
            questionText = "4. The science museum is probably the town’s most popular _____.",
            optionA = "theatre",
            optionB = "village",
            optionC = "avenue",
            optionD = "tourist attraction",
            optionE = "hotel",
            correctOption = "D",
            explanation = "Bilim müzesi kasabanın en popüler turistik cazibe merkezidir (tourist attraction).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q5",
            unitTitle = "Places in a town",
            questionText = "5. We had a lovely meal at a _____ by the river.",
            optionA = "school",
            optionB = "bus stop",
            optionC = "library",
            optionD = "restaurant",
            optionE = "hospital",
            correctOption = "D",
            explanation = "Nehir kenarında güzel bir yemek restoranda (restaurant) yenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q6",
            unitTitle = "Places in a town",
            questionText = "6. I walk my dog in the _____ every morning before work.",
            optionA = "post office",
            optionB = "cafe",
            optionC = "park",
            optionD = "hospital",
            optionE = "bank",
            correctOption = "C",
            explanation = "Köpek gezdirmek ve yürüyüş yapmak için parka (park) gidilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q7",
            unitTitle = "Places in a town",
            questionText = "7. If you want to go downtown, there's a _____ on the corner.",
            optionA = "airport",
            optionB = "village",
            optionC = "city",
            optionD = "bus stop",
            optionE = "museum",
            correctOption = "D",
            explanation = "Şehir merkezine gitmek için köşede otobüs durağı (bus stop) vardır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q8",
            unitTitle = "Places in a town",
            questionText = "8. I often borrow books from the _____.",
            optionA = "theatre",
            optionB = "library",
            optionC = "bank",
            optionD = "post office",
            optionE = "cinema",
            correctOption = "B",
            explanation = "Kitap ödünç almak için kütüphaneye (library) gidilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q9",
            unitTitle = "Places in a town",
            questionText = "9. We saw a funny film at the _____ last night.",
            optionA = "theatre",
            optionB = "cinema",
            optionC = "cafe",
            optionD = "square",
            optionE = "hotel",
            correctOption = "B",
            explanation = "Film (film / movie) sinemada (cinema) izlenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t13_q10",
            unitTitle = "Places in a town",
            questionText = "10. We got to the train _____ just in time to catch our train.",
            optionA = "stop",
            optionB = "airport",
            optionC = "road",
            optionD = "station",
            optionE = "park",
            correctOption = "D",
            explanation = "Trene binmek için tren istasyonuna (train station) gidilir.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic13InlineChoicesStep1 = listOf(
        InlineChoiceItem("Tokyo is an enormous and busy modern ", "city", "village", "city", " with millions of residents.", "🏙️", "büyük şehir / kent"),
        InlineChoiceItem("A peaceful rural settlement with only one shop and a church is a ", "village", "city", "village", ".", "🏡", "köy"),
        InlineChoiceItem("Our quiet residential ", "neighbourhood", "airport", "neighbourhood", " has friendly families and safe streets.", "🏘️", "mahalle / semt"),
        InlineChoiceItem("On weekends, people go shopping and dining in the bustling ", "downtown", "village", "downtown", " area.", "🏬", "şehir merkezi"),
        InlineChoiceItem("The cars drive slowly down our quiet neighborhood ", "street", "ocean", "street", ".", "🛣️", "sokak / cadde"),
        InlineChoiceItem("Champs-Élysées in Paris is a world-famous, wide ", "avenue", "room", "avenue", " lined with luxury shops.", "🛣️", "geniş cadde / bulvar"),
        InlineChoiceItem("Tourists gathered in the historic cobblestone ", "square", "stairs", "square", " to listen to street musicians.", "⛲", "meydan"),
        InlineChoiceItem("Children play tag on the green grass in the community ", "park", "hospital", "park", ".", "🌳", "park"),
        InlineChoiceItem("The Eiffel Tower is a globally celebrated ", "tourist attraction", "bus stop", "tourist attraction", " in France.", "🗼", "turistik cazibe merkezi"),
        InlineChoiceItem("A small settlement that is larger than a village but smaller than a metropolis is a ", "town", "country", "town", ".", "🏘️", "kasaba / küçük şehir")
    )

    private val a1Topic13InlineChoicesStep2 = listOf(
        InlineChoiceItem("Scholars and students borrow reference books from the quiet public ", "library", "cinema", "library", ".", "📚", "kütüphane"),
        InlineChoiceItem("Ancient dinosaur fossils and Egyptian mummies are exhibited at the ", "museum", "cafe", "museum", ".", "🏛️", "müze"),
        InlineChoiceItem("We reserved a table for dinner at an authentic Italian ", "restaurant", "bank", "restaurant", ".", "🍝", "restoran"),
        InlineChoiceItem("Let's meet for hot cappuccino and fresh croissants at the corner ", "cafe", "airport", "cafe", ".", "☕", "kafe"),
        InlineChoiceItem("Children attend elementary ", "school", "theatre", "school", " to study reading, science, and math.", "🏫", "okul"),
        InlineChoiceItem("The ambulance rushed the injured patient directly to the emergency ", "hospital", "hotel", "hospital", ".", "🏥", "hastane"),
        InlineChoiceItem("I mailed a heavy parcel and bought postage stamps at the ", "post office", "cinema", "post office", ".", "🏤", "postane"),
        InlineChoiceItem("He opened a savings account and deposited money at the commercial ", "bank", "library", "bank", ".", "🏦", "banka"),
        InlineChoiceItem("We bought popcorn and watched the latest superhero movie at the ", "cinema", "theatre", "cinema", ".", "🍿", "sinema"),
        InlineChoiceItem("Passengers arrived two hours early at the international ", "airport", "restaurant", "airport", " to board their flight.", "✈️", "havalimanı")
    )

    private val a1Topic14BlankFill1WordBank = listOf(
        "beverages", "cutlery", "dessert", "eat out", "reservation",
        "set menu", "specials", "starter", "tip", "waiter"
    )

    private val a1Topic14BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t14_bf1_1",
            label = "1.",
            beforeBlank = "I asked the ",
            afterBlank = " to bring me another glass of wine.",
            correctAnswer = "waiter",
            hintTr = "garson",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_2",
            label = "2.",
            beforeBlank = "Our ",
            afterBlank = " today are beef with a spicy sauce and a chicken salad.",
            correctAnswer = "specials",
            hintTr = "günün spesiyalleri",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_3",
            label = "3.",
            beforeBlank = "We have a ",
            afterBlank = " for 7:00.",
            correctAnswer = "reservation",
            hintTr = "rezervasyon",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_4",
            label = "4.",
            beforeBlank = "If you order the ",
            afterBlank = ", you get a starter, a main course, and dessert for $25.50.",
            correctAnswer = "set menu",
            hintTr = "fiks menü",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_5",
            label = "5.",
            beforeBlank = "I don't want a ",
            afterBlank = "; I'll just have a main course and a dessert.",
            correctAnswer = "starter",
            hintTr = "başlangıç yemeği",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_6",
            label = "6.",
            beforeBlank = "We don't ",
            afterBlank = " very often these days; we prefer to eat at home.",
            correctAnswer = "eat out",
            hintTr = "dışarıda yemek yemek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_7",
            label = "7.",
            beforeBlank = "There was no ",
            afterBlank = " on the table, so I asked the waiter for a fork and knife.",
            correctAnswer = "cutlery",
            hintTr = "çatal bıçak takımı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_8",
            label = "8.",
            beforeBlank = "We cannot serve alcoholic ",
            afterBlank = " to anyone under 18.",
            correctAnswer = "beverages",
            hintTr = "içecekler",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_9",
            label = "9.",
            beforeBlank = "After we paid the bill, we left a ",
            afterBlank = " for the waiter.",
            correctAnswer = "tip",
            hintTr = "bahşiş",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf1_10",
            label = "10.",
            beforeBlank = "I had strawberry ice cream for ",
            afterBlank = ", and Mike had chocolate cake.",
            correctAnswer = "dessert",
            hintTr = "tatlı",
            emoji = ""
        )
    )

    private val a1Topic14BlankFill2WordBank = listOf(
        "bill", "dessert", "main course", "menu", "order",
        "reservation", "side dish", "specials", "starters", "tip"
    )

    private val a1Topic14BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t14_bf2_1",
            label = "1.",
            beforeBlank = "CUSTOMER 1: Hello. We have a ",
            afterBlank = " for two people at 7:00. The name is Smith.",
            correctAnswer = "reservation",
            hintTr = "rezervasyon",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_2",
            label = "2.",
            beforeBlank = "WAITER: Here is your table, and here are your menus. Our ",
            afterBlank = " today are salmon with cream sauce and a beef and orange salad.",
            correctAnswer = "specials",
            hintTr = "günün spesiyalleri",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_3",
            label = "3.",
            beforeBlank = "CUSTOMER 1: Could we see the drinks ",
            afterBlank = " too, please?",
            correctAnswer = "menu",
            hintTr = "menü",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_4",
            label = "4.",
            beforeBlank = "WAITER: Here are your drinks. Are you ready to ",
            afterBlank = " your meal?",
            correctAnswer = "order",
            hintTr = "sipariş vermek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_5",
            label = "5.",
            beforeBlank = "CUSTOMER 2: And I’ll have the chicken with a ",
            afterBlank = " of vegetables.",
            correctAnswer = "side dish",
            hintTr = "garnitür / yan yemek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_6",
            label = "6.",
            beforeBlank = "WAITER: Certainly. And would you like any ",
            afterBlank = " before that?",
            correctAnswer = "starters",
            hintTr = "başlangıçlar",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_7",
            label = "7.",
            beforeBlank = "CUSTOMER 1: No, we’ll just have a ",
            afterBlank = ".",
            correctAnswer = "main course",
            hintTr = "ana yemek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_8",
            label = "8.",
            beforeBlank = "WAITER: How was your meal? Can I get you any ",
            afterBlank = "?",
            correctAnswer = "dessert",
            hintTr = "tatlı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_9",
            label = "9.",
            beforeBlank = "CUSTOMER 1: No, thanks. We’ll have the ",
            afterBlank = ", please.",
            correctAnswer = "bill",
            hintTr = "hesap / adisyon",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t14_bf2_10",
            label = "10.",
            beforeBlank = "CUSTOMER 1: That will be 48 euros. Here is my card, and please add a 5-euro ",
            afterBlank = ".",
            correctAnswer = "tip",
            hintTr = "bahşiş",
            emoji = ""
        )
    )

    private val a1Topic14TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t14_q1",
            unitTitle = "At the restaurant",
            questionText = "1. The waiter _____ the fish.",
            optionA = "ordered",
            optionB = "recommended",
            optionC = "booked",
            optionD = "ate out",
            optionE = "paid",
            correctOption = "B",
            explanation = "Garson müşteriye balığı önerdi / tavsiye etti (recommended).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q2",
            unitTitle = "At the restaurant",
            questionText = "2. I had soup as a starter and a steak as a _____.",
            optionA = "dessert",
            optionB = "beverage",
            optionC = "napkin",
            optionD = "main course",
            optionE = "side dish",
            correctOption = "D",
            explanation = "Başlangıç çorbasından sonra biftek ana yemek (main course) olarak yendi.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q3",
            unitTitle = "At the restaurant",
            questionText = "3. The restaurant will be busy tonight, so I think we should _____.",
            optionA = "book a table",
            optionB = "order",
            optionC = "eat out",
            optionD = "recommend",
            optionE = "pay the bill",
            correctOption = "A",
            explanation = "Restoran kalabalık olacağı için önceden masa ayırtmalıyız (book a table).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q4",
            unitTitle = "At the restaurant",
            questionText = "4. The waiter repeated our _____ to us to make sure it was correct.",
            optionA = "bill",
            optionB = "tip",
            optionC = "waitress",
            optionD = "order",
            optionE = "menu",
            correctOption = "D",
            explanation = "Garson doğru olduğundan emin olmak için siparişimizi (order) tekrarladı.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q5",
            unitTitle = "At the restaurant",
            questionText = "5. Sam ordered the steak with a _____ of potatoes.",
            optionA = "starter",
            optionB = "napkin",
            optionC = "side dish",
            optionD = "dessert",
            optionE = "cutlery",
            correctOption = "C",
            explanation = "Bifteğin yanına patates garnitürü / yan yemeği (side dish) sipariş etti.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q6",
            unitTitle = "At the restaurant",
            questionText = "6. Our _____ was very helpful, so we left her a large tip.",
            optionA = "customer",
            optionB = "waitress",
            optionC = "cutlery",
            optionD = "waiter",
            optionE = "bill",
            correctOption = "B",
            explanation = "Kadın garson (waitress) çok yardımcı olduğu için ona bahşiş bıraktık.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q7",
            unitTitle = "At the restaurant",
            questionText = "7. I was unable to read the _____ because it was written in Italian.",
            optionA = "napkin",
            optionB = "special",
            optionC = "starter",
            optionD = "menu",
            optionE = "bill",
            correctOption = "D",
            explanation = "Yemek listesi yani menü (menu) İtalyanca yazıldığı için okunamadı.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q8",
            unitTitle = "At the restaurant",
            questionText = "8. When I finished eating, I cleaned my mouth with my _____.",
            optionA = "cutlery",
            optionB = "starter",
            optionC = "napkin",
            optionD = "side dish",
            optionE = "menu",
            correctOption = "C",
            explanation = "Yemek bittikten sonra ağız peçete (napkin) ile temizlenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q9",
            unitTitle = "At the restaurant",
            questionText = "9. When we finished eating, I asked the waiter for the _____.",
            optionA = "set menu",
            optionB = "menu",
            optionC = "bill",
            optionD = "tip",
            optionE = "cutlery",
            correctOption = "C",
            explanation = "Yemek bittiğinde ödeme yapmak için garsondan hesap (bill / check) istenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t14_q10",
            unitTitle = "At the restaurant",
            questionText = "10. Are you ready to _____?",
            optionA = "order",
            optionB = "recommend",
            optionC = "book",
            optionD = "eat out",
            optionE = "pay",
            correctOption = "A",
            explanation = "Garson sipariş vermeye hazır mısınız (Are you ready to order?) diye sorar.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic14InlineChoicesStep1 = listOf(
        InlineChoiceItem("Soup or garlic bread is eaten as a light ", "starter", "dessert", "starter", " before dinner.", "🥣", "başlangıç yemeği / ordövr"),
        InlineChoiceItem("Grilled salmon with roast potatoes is a filling ", "main course", "napkin", "main course", ".", "🍗", "ana yemek"),
        InlineChoiceItem("Would you like a crispy ", "side dish", "cutlery", "side dish", " of chips with your burger?", "🍟", "garnitür / yan yemek"),
        InlineChoiceItem("After the savory meal, we ordered chocolate cake for ", "dessert", "bill", "dessert", ".", "🍰", "tatlı"),
        InlineChoiceItem("On Friday evenings, we love to ", "eat out", "clean", "eat out", " at cozy neighborhood bistros.", "🍽️", "dışarıda yemek yemek"),
        InlineChoiceItem("The restaurant is very popular, so please ", "book a table", "leave a tip", "book a table", " for four in advance.", "🪑", "masa ayırtmak / rezerve etmek"),
        InlineChoiceItem("Could you please ", "recommend", "order", "recommend", " the chef's best specialty pasta?", "👍", "tavsiye etmek / önermek"),
        InlineChoiceItem("The waiter arrived and asked, 'Are you ready to ", "order", "pay", "order", " your dinner?'", "📝", "sipariş / sipariş vermek"),
        InlineChoiceItem("After we finished eating our dessert, we asked to ", "pay the bill", "eat out", "pay the bill", ".", "💳", "hesabı ödemek"),
        InlineChoiceItem("Because the service was fantastic, we decided to ", "leave a tip", "book a table", "leave a tip", " for our server.", "💵", "bahşiş bırakmak")
    )

    private val a1Topic14InlineChoicesStep2 = listOf(
        InlineChoiceItem("Knives, forks, and spoons on the dining table are called ", "cutlery", "curtains", "cutlery", ".", "🍴", "çatal bıçak takımı"),
        InlineChoiceItem("Place the soft cloth ", "napkin", "menu", "napkin", " on your knee to protect your clothes.", "🧻", "peçete"),
        InlineChoiceItem("We called the Italian bistro and confirmed our dinner ", "reservation", "recipe", "reservation", " for 7:30 PM.", "📅", "rezervasyon"),
        InlineChoiceItem("The polite ", "waiter", "customer", "waiter", " took our drink order and brought fresh bread.", "🧑‍🍳", "garson (erkek)"),
        InlineChoiceItem("Our attentive ", "waitress", "cook", "waitress", " brought the hot dishes quickly and with a smile.", "👩‍🍳", "garson (kadın)"),
        InlineChoiceItem("Every diner or guest visiting a restaurant to eat is a valued ", "customer", "cutlery", "customer", ".", "👥", "müşteri"),
        InlineChoiceItem("Open the printed food ", "menu", "napkin", "menu", " to see the prices and dishes available.", "📋", "menü"),
        InlineChoiceItem("With the affordable ", "set menu", "cutlery", "set menu", ", you get a starter, main course, and dessert for one price.", "📜", "fiks menü"),
        InlineChoiceItem("Fruit juices, iced tea, and mineral water are listed under cold ", "beverages", "cutlery", "beverages", ".", "🥤", "içecek / meşrubat"),
        InlineChoiceItem("Today's fresh chef ", "special", "bill", "special", " is grilled salmon with lemon cream sauce.", "⭐", "güne özel yemek / spesiyal")
    )

    private val a1Topic15BlankFill1WordBank = listOf(
        "bottle", "cup", "fork", "glass", "knife",
        "napkin", "plate", "saucer", "spoon", "tray"
    )

    private val a1Topic15BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t15_bf1_1",
            label = "1.",
            beforeBlank = "Mike used a ",
            afterBlank = " to cut his chicken.",
            correctAnswer = "knife",
            hintTr = "bıçak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_2",
            label = "2.",
            beforeBlank = "Sam is drinking a ",
            afterBlank = " of tea.",
            correctAnswer = "cup",
            hintTr = "fincan",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_3",
            label = "3.",
            beforeBlank = "There is a cup and teaspoon on the ",
            afterBlank = ".",
            correctAnswer = "saucer",
            hintTr = "fincan tabağı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_4",
            label = "4.",
            beforeBlank = "The waiter carried our drinks to the table on a ",
            afterBlank = ".",
            correctAnswer = "tray",
            hintTr = "tepsi",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_5",
            label = "5.",
            beforeBlank = "I bought a ",
            afterBlank = " of water from the shop.",
            correctAnswer = "bottle",
            hintTr = "şişe",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_6",
            label = "6.",
            beforeBlank = "He served the pasta on a large ",
            afterBlank = ".",
            correctAnswer = "plate",
            hintTr = "tabak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_7",
            label = "7.",
            beforeBlank = "I need a ",
            afterBlank = " to eat my soup.",
            correctAnswer = "spoon",
            hintTr = "kaşık",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_8",
            label = "8.",
            beforeBlank = "Peter is eating his salad with a ",
            afterBlank = ".",
            correctAnswer = "fork",
            hintTr = "çatal",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_9",
            label = "9.",
            beforeBlank = "I drank a ",
            afterBlank = " of water with my lunch.",
            correctAnswer = "glass",
            hintTr = "bardak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t15_bf1_10",
            label = "10.",
            beforeBlank = "I put my ",
            afterBlank = " on my knee.",
            correctAnswer = "napkin",
            hintTr = "peçete",
            emoji = ""
        )
    )

    private val a1Topic15TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t15_q1",
            unitTitle = "Eating and drinking utensils",
            questionText = "1. She served the tea in beautiful little _____.",
            optionA = "cups",
            optionB = "saucers",
            optionC = "plates",
            optionD = "bowls",
            optionE = "spoons",
            correctOption = "A",
            explanation = "Çay güzel ve küçük fincanlarda (cups) servis edildi.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q2",
            unitTitle = "Eating and drinking utensils",
            questionText = "2. My mother made me a _____ of soup.",
            optionA = "spoon",
            optionB = "knife",
            optionC = "bowl",
            optionD = "plate",
            optionE = "fork",
            correctOption = "C",
            explanation = "Çorba derin bir kasede (bowl) sunulur ve içilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q3",
            unitTitle = "Eating and drinking utensils",
            questionText = "3. There was a _____ of water on the table.",
            optionA = "tray",
            optionB = "knife",
            optionC = "napkin",
            optionD = "jug",
            optionE = "plate",
            correctOption = "D",
            explanation = "Masada su servisi için bir sürahi (jug / pitcher) vardı.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q4",
            unitTitle = "Eating and drinking utensils",
            questionText = "4. Mary served the tea in a large _____.",
            optionA = "saucer",
            optionB = "teapot",
            optionC = "bowl",
            optionD = "plate",
            optionE = "glass",
            correctOption = "B",
            explanation = "Çay büyük bir çaydanlıkta veya demlikte (teapot) servis edilir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q5",
            unitTitle = "Eating and drinking utensils",
            questionText = "5. Peter used his _____ to cut his steak.",
            optionA = "spoon",
            optionB = "fork",
            optionC = "tray",
            optionD = "knife",
            optionE = "saucer",
            correctOption = "D",
            explanation = "Eti ve bifteği kesmek için bıçak (knife) kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q6",
            unitTitle = "Eating and drinking utensils",
            questionText = "6. I need a _____ to eat my yogurt.",
            optionA = "spoon",
            optionB = "plate",
            optionC = "fork",
            optionD = "napkin",
            optionE = "bottle",
            correctOption = "A",
            explanation = "Yoğurt veya çorba gibi akışkan yiyecekler kaşıkla (spoon) yenir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q7",
            unitTitle = "Eating and drinking utensils",
            questionText = "7. A waiter carries food to the table on a _____.",
            optionA = "napkin",
            optionB = "glass",
            optionC = "saucer",
            optionD = "tray",
            optionE = "teapot",
            correctOption = "D",
            explanation = "Garson yiyecek ve içecekleri masaya tepsi (tray) üzerinde taşır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q8",
            unitTitle = "Eating and drinking utensils",
            questionText = "8. We refer to knives, forks, and spoons as _____.",
            optionA = "jug",
            optionB = "cutlery",
            optionC = "glass",
            optionD = "cup",
            optionE = "tray",
            correctOption = "B",
            explanation = "Bıçak, çatal ve kaşıkların bütününe çatal bıçak takımı (cutlery) denir.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q9",
            unitTitle = "Eating and drinking utensils",
            questionText = "9. I used a _____ to add sugar to my tea.",
            optionA = "bowl",
            optionB = "teaspoon",
            optionC = "knife",
            optionD = "spoon",
            optionE = "jug",
            correctOption = "B",
            explanation = "Çaya şeker ekleyip karıştırmak için çay kaşığı (teaspoon) kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t15_q10",
            unitTitle = "Eating and drinking utensils",
            questionText = "10. I bought a _____ of wine from the shop.",
            optionA = "mug",
            optionB = "bowl",
            optionC = "bottle",
            optionD = "jug",
            optionE = "plate",
            correctOption = "C",
            explanation = "Marketten veya dükkandan bir şişe (bottle) şarap satın alındı.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic15InlineChoicesStep1 = listOf(
        InlineChoiceItem("You use a metal soup ", "spoon", "knife", "spoon", " to eat hot vegetable soup.", "🥄", "kaşık"),
        InlineChoiceItem("He stirred two cubes of white sugar into his coffee with a ", "teaspoon", "fork", "teaspoon", ".", "🥄", "çay kaşığı"),
        InlineChoiceItem("Use a sharp kitchen ", "knife", "spoon", "knife", " to cut meat into thin slices.", "🔪", "bıçak"),
        InlineChoiceItem("John picked up lettuce and tomatoes from the salad with a ", "fork", "knife", "fork", ".", "🍴", "çatal"),
        InlineChoiceItem("Knives, forks, and spoons provided on the table are called ", "cutlery", "curtains", "cutlery", ".", "🍴", "çatal bıçak takımı"),
        InlineChoiceItem("The waiter placed a hot toasted sandwich on a clean ceramic ", "plate", "napkin", "plate", ".", "🍽️", "tabak"),
        InlineChoiceItem("Serve crunchy cereal or hot lentil soup in a deep round ", "bowl", "knife", "bowl", ".", "🥣", "kase"),
        InlineChoiceItem("Wipe your fingers and mouth cleanly with a paper ", "napkin", "menu", "napkin", ".", "🧻", "peçete"),
        InlineChoiceItem("The server carried three dinner plates safely on a sturdy ", "tray", "fork", "tray", ".", "🍱", "tepsi"),
        InlineChoiceItem("Rest your porcelain tea cup and small spoon on the matching ", "saucer", "bottle", "saucer", ".", "🍽️", "fincan tabağı")
    )

    private val a1Topic15InlineChoicesStep2 = listOf(
        InlineChoiceItem("Pour fresh orange juice or cold water into a clear ", "glass", "knife", "glass", ".", "🥛", "bardak (cam)"),
        InlineChoiceItem("Every morning, I drink hot black coffee from a large ceramic ", "mug", "spoon", "mug", ".", "☕", "kupa bardak"),
        InlineChoiceItem("The waiter brought a delicate porcelain ", "cup", "fork", "cup", " of English breakfast tea.", "🍵", "fincan"),
        InlineChoiceItem("We bought a chilled glass ", "bottle", "saucer", "bottle", " of sparkling mineral water.", "🍾", "şişe"),
        InlineChoiceItem("Grandmother brewed fresh loose tea inside a traditional ", "teapot", "plate", "teapot", ".", "🫖", "demlik / çaydanlık"),
        InlineChoiceItem("She poured cold milk from a decorative ceramic ", "jug", "knife", "jug", " into the bowl.", "🫗", "sürahi"),
        InlineChoiceItem("Children enjoy sipping cold lemonade through a colorful ", "straw", "tray", "straw", ".", "🥤", "pipet"),
        InlineChoiceItem("Before starting dinner, remember to place the ", "cutlery", "bottles", "cutlery", " next to the plate.", "🍴", "çatal bıçak takımı"),
        InlineChoiceItem("The waitress carried all our drinks at once using a round ", "tray", "glass", "tray", ".", "🍱", "tepsi"),
        InlineChoiceItem("To protect your clothes, place the cloth ", "napkin", "teapot", "napkin", " gently on your lap.", "🧻", "peçete")
    )

    private val a1Topic16BlankFill1WordBank = listOf(
        "carry", "climb", "dance", "lift", "pass",
        "push", "run", "sit", "swim", "walk"
    )

    private val a1Topic16BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t16_bf1_1",
            label = "1.",
            beforeBlank = "My dogs always ",
            afterBlank = " after my neighbour's cat.",
            correctAnswer = "run",
            hintTr = "koşmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_2",
            label = "2.",
            beforeBlank = "Their children often ",
            afterBlank = " in the sea.",
            correctAnswer = "swim",
            hintTr = "yüzmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_3",
            label = "3.",
            beforeBlank = "Can you ",
            afterBlank = " the salt?",
            correctAnswer = "pass",
            hintTr = "uzatmak / pas vermek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_4",
            label = "4.",
            beforeBlank = "Don't pull. You need to ",
            afterBlank = " the door to open it.",
            correctAnswer = "push",
            hintTr = "itmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_5",
            label = "5.",
            beforeBlank = "I asked Sam to help me ",
            afterBlank = " the heavy sofa.",
            correctAnswer = "lift",
            hintTr = "kaldırmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_6",
            label = "6.",
            beforeBlank = "I usually ",
            afterBlank = " to work, but I take my car when it rains.",
            correctAnswer = "walk",
            hintTr = "yürümek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_7",
            label = "7.",
            beforeBlank = "The children like to ",
            afterBlank = " the tree in the garden.",
            correctAnswer = "climb",
            hintTr = "tırmanmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_8",
            label = "8.",
            beforeBlank = "The man offered to ",
            afterBlank = " my heavy bag for me.",
            correctAnswer = "carry",
            hintTr = "taşımak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_9",
            label = "9.",
            beforeBlank = "I often listen to music and ",
            afterBlank = " while I clean.",
            correctAnswer = "dance",
            hintTr = "dans etmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf1_10",
            label = "10.",
            beforeBlank = "Alice likes to ",
            afterBlank = " on the sofa and watch television.",
            correctAnswer = "sit",
            hintTr = "oturmak",
            emoji = ""
        )
    )

    private val a1Topic16BlankFill2WordBank = listOf(
        "carried", "climbed", "danced", "jogged", "lifted",
        "pulled", "sit", "stand", "swam", "walk"
    )

    private val a1Topic16BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t16_bf2_1",
            label = "1.",
            beforeBlank = "I work in an office. This means that I ",
            afterBlank = " at a desk every day, and I don't have much time to exercise.",
            correctAnswer = "sit",
            hintTr = "oturmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_2",
            label = "2.",
            beforeBlank = "The only time I move is at lunchtime, when I ",
            afterBlank = " up from my chair and...",
            correctAnswer = "stand",
            hintTr = "ayağa kalkmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_3",
            label = "3.",
            beforeBlank = "...and ",
            afterBlank = " to the fridge to get my lunch.",
            correctAnswer = "walk",
            hintTr = "yürümek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_4",
            label = "4.",
            beforeBlank = "On Monday morning, I put on my sports clothes and I ",
            afterBlank = " for 30 minutes before work.",
            correctAnswer = "jogged",
            hintTr = "koşu yaptı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_5",
            label = "5.",
            beforeBlank = "Then, at the office, I didn't take the elevator. I ",
            afterBlank = " all the stairs to the fifth floor.",
            correctAnswer = "climbed",
            hintTr = "tırmandı / merdiven çıktı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_6",
            label = "6.",
            beforeBlank = "In the evening, I went to the fitness centre where I ",
            afterBlank = " in the pool for an hour, then...",
            correctAnswer = "swam",
            hintTr = "yüzdü",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_7",
            label = "7.",
            beforeBlank = "...then ",
            afterBlank = " some weights in the gym.",
            correctAnswer = "lifted",
            hintTr = "ağırlık kaldırdı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_8",
            label = "8.",
            beforeBlank = "I bought lots of healthy vegetables to make a salad, then I ",
            afterBlank = " the heavy bags home.",
            correctAnswer = "carried",
            hintTr = "taşıdı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_9",
            label = "9.",
            beforeBlank = "When I got home, I ",
            afterBlank = " open the fridge door to get a drink, then...",
            correctAnswer = "pulled",
            hintTr = "çekip açtı",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t16_bf2_10",
            label = "10.",
            beforeBlank = "...then turned on the radio and ",
            afterBlank = " to music while I made dinner.",
            correctAnswer = "danced",
            hintTr = "dans etti",
            emoji = ""
        )
    )

    private val a1Topic16TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t16_q1",
            unitTitle = "Movement verbs",
            questionText = "1. Susan likes to ______ around the park every morning.",
            optionA = "swim",
            optionB = "sit",
            optionC = "stand",
            optionD = "jog",
            optionE = "fall",
            correctOption = "D",
            explanation = "Susan her sabah parkta hafif tempoda koşmayı (jog) sever.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q2",
            unitTitle = "Movement verbs",
            questionText = "2. There were no chairs in the room, so we had to ______.",
            optionA = "sit",
            optionB = "pull",
            optionC = "stand",
            optionD = "run",
            optionE = "dance",
            correctOption = "C",
            explanation = "Odada sandalye olmadığı için ayakta durmak (stand) zorunda kaldık.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q3",
            unitTitle = "Movement verbs",
            questionText = "3. I ______ my books to school in my green school bag.",
            optionA = "carry",
            optionB = "dance",
            optionC = "push",
            optionD = "pass",
            optionE = "swim",
            correctOption = "A",
            explanation = "Kitapları yeşil okul çantasında taşımak (carry).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q4",
            unitTitle = "Movement verbs",
            questionText = "4. I ______ the heavy door open.",
            optionA = "danced",
            optionB = "stood",
            optionC = "sat",
            optionD = "pulled",
            optionE = "swam",
            correctOption = "D",
            explanation = "Ağır kapıyı kendime doğru çekerek (pulled) açtım.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q5",
            unitTitle = "Movement verbs",
            questionText = "5. The horse ______ over the fence.",
            optionA = "danced",
            optionB = "jogged",
            optionC = "jumped",
            optionD = "ran",
            optionE = "fell",
            correctOption = "C",
            explanation = "At çitin üzerinden atladı / zıpladı (jumped).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q6",
            unitTitle = "Movement verbs",
            questionText = "6. Tim ______ off his bicycle and hurt his arm.",
            optionA = "swam",
            optionB = "ran",
            optionC = "danced",
            optionD = "fell",
            optionE = "jumped",
            correctOption = "D",
            explanation = "Tim bisikletten düştü (fell) ve kolunu incitti.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q7",
            unitTitle = "Movement verbs",
            questionText = "7. I can't ______ this box. It's too heavy!",
            optionA = "lift",
            optionB = "dance",
            optionC = "pass",
            optionD = "run",
            optionE = "push",
            correctOption = "A",
            explanation = "Kutu çok ağır olduğu için yukarı kaldıramıyorum (lift).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q8",
            unitTitle = "Movement verbs",
            questionText = "8. Sara is ______ on the sofa.",
            optionA = "standing",
            optionB = "sitting",
            optionC = "pushing",
            optionD = "passing",
            optionE = "falling",
            correctOption = "B",
            explanation = "Sara kanepede oturuyor (sitting).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q9",
            unitTitle = "Movement verbs",
            questionText = "9. I ______ the button and waited for the elevator to arrive.",
            optionA = "pressed",
            optionB = "pulled",
            optionC = "sat",
            optionD = "swam",
            optionE = "pushed",
            correctOption = "A",
            explanation = "Asansör çağırma düğmesine bastım (pressed).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t16_q10",
            unitTitle = "Movement verbs",
            questionText = "10. Please ______ me the salt.",
            optionA = "pull",
            optionB = "pass",
            optionC = "swim",
            optionD = "run",
            optionE = "push",
            correctOption = "B",
            explanation = "Sofrada tuzu bana uzat / pasla (pass).",
            illustrationEmoji = ""
        )
    )

    private val a1Topic16InlineChoicesStep1 = listOf(
        InlineChoiceItem("When the morning weather is sunny, I ", "walk", "swim", "walk", " slowly to school on foot.", "🚶", "yürümek"),
        InlineChoiceItem("You need to sprint and ", "run", "sit", "run", " very fast to catch the departure train.", "🏃", "koşmak"),
        InlineChoiceItem("He puts on athletic sneakers to ", "jog", "fall", "jog", " at an easy pace in the park.", "🏃‍♂️", "hafif tempoda koşmak"),
        InlineChoiceItem("The energetic dog can ", "jump", "carry", "jump", " high into the air over the wooden fence.", "🦘", "zıplamak / atlamak"),
        InlineChoiceItem("Adventure travelers decided to ", "climb", "swim", "climb", " the steep mountain path.", "🧗", "tırmanmak"),
        InlineChoiceItem("On hot sunny afternoons, children love to ", "swim", "sit", "swim", " across the cool swimming pool.", "🏊", "yüzmek"),
        InlineChoiceItem("The wedding guests cheered and began to ", "dance", "fall", "dance", " to lively music.", "💃", "dans etmek"),
        InlineChoiceItem("Step carefully on the wet stairs so you don't slip and ", "fall", "climb", "fall", ".", "🤸", "düşmek"),
        InlineChoiceItem("Feel free to make yourself comfortable and ", "sit", "stand", "sit", " on the soft sofa.", "🪑", "oturmak"),
        InlineChoiceItem("All the benches were occupied, so the audience had to ", "stand", "dance", "stand", " on their feet.", "🧍", "ayakta durmak")
    )

    private val a1Topic16InlineChoicesStep2 = listOf(
        InlineChoiceItem("To move the heavy revolving door forward, you must ", "push", "pull", "push", " it away from you.", "🚪", "itmek"),
        InlineChoiceItem("He gripped the brass handle and began to ", "pull", "push", "pull", " the door inward towards himself.", "🪢", "çekmek"),
        InlineChoiceItem("Lightly touch and ", "press", "lift", "press", " the silver button to ring the front doorbell.", "🔘", "basmak / bastırmak"),
        InlineChoiceItem("Could you please ", "pass", "carry", "pass", " the salad bowl to me across the table?", "⚽", "uzatmak / pas vermek"),
        InlineChoiceItem("She used both arms to ", "carry", "press", "carry", " the heavy shopping bags into the kitchen.", "🎒", "taşımak"),
        InlineChoiceItem("This loaded crate is too heavy for one person to ", "lift", "pass", "lift", " up from the floor.", "🏋️", "kaldırmak"),
        InlineChoiceItem("Be polite and never ", "push", "dance", "push", " people when standing in line.", "🚪", "itmek"),
        InlineChoiceItem("The child grabbed the red wagon string and started to ", "pull", "sit", "pull", " it along the sidewalk.", "🪢", "çekmek"),
        InlineChoiceItem("To switch off the alarm clock, simply ", "press", "climb", "press", " the top button.", "🔘", "basmak / bastırmak"),
        InlineChoiceItem("The midfielder took a quick glance and decided to ", "pass", "fall", "pass", " the ball forward.", "⚽", "uzatmak / pas vermek")
    )

    private val a1Topic17BlankFill1WordBank = listOf(
        "ago", "before yesterday", "in", "in a moment", "in the past",
        "last", "next", "on", "soon", "today"
    )

    private val a1Topic17BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t17_bf1_1",
            label = "1.",
            beforeBlank = "I am planning to visit my uncle in London ",
            afterBlank = " summer.",
            correctAnswer = "next",
            hintTr = "gelecek / önümüzdeki",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_2",
            label = "2.",
            beforeBlank = "I hope the bus comes ",
            afterBlank = "; I’m tired of waiting.",
            correctAnswer = "soon",
            hintTr = "yakında / birazdan",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_3",
            label = "3.",
            beforeBlank = "Families are much smaller these days than they were ",
            afterBlank = ".",
            correctAnswer = "in the past",
            hintTr = "geçmişte / eskiden",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_4",
            label = "4.",
            beforeBlank = "I’ll be ready ",
            afterBlank = ". I just need to put on my shoes.",
            correctAnswer = "in a moment",
            hintTr = "birazdan / bir dakika içinde",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_5",
            label = "5.",
            beforeBlank = "I have an appointment with the dentist ",
            afterBlank = " Monday at 4:00.",
            correctAnswer = "on",
            hintTr = "günlerden önce: on",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_6",
            label = "6.",
            beforeBlank = "I met my husband 10 years ",
            afterBlank = " when we were students at university.",
            correctAnswer = "ago",
            hintTr = "önce",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_7",
            label = "7.",
            beforeBlank = "We had pizza the day ",
            afterBlank = ".",
            correctAnswer = "before yesterday",
            hintTr = "evvelsi gün",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_8",
            label = "8.",
            beforeBlank = "",
            afterBlank = " is my Mum’s birthday, so I’m baking her a cake.",
            correctAnswer = "today",
            hintTr = "bugün",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_9",
            label = "9.",
            beforeBlank = "I didn’t go to work ",
            afterBlank = " week because I was ill.",
            correctAnswer = "last",
            hintTr = "geçen",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf1_10",
            label = "10.",
            beforeBlank = "We have lessons ",
            afterBlank = " the morning, but we are free in the afternoon.",
            correctAnswer = "in",
            hintTr = "in the morning",
            emoji = ""
        )
    )

    private val a1Topic17BlankFill2WordBank = listOf(
        "after tomorrow", "ago", "at", "at", "in",
        "in the future", "last", "on", "soon", "today", "tomorrow"
    )

    private val a1Topic17BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t17_bf2_1",
            label = "1.",
            beforeBlank = "Greetings from sunny Greece. I arrived here ten days ",
            afterBlank = ", and I am having lots of fun.",
            correctAnswer = "ago",
            hintTr = "önce",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_2",
            label = "2.",
            beforeBlank = "There are so many things to do here that time passes very quickly. ",
            afterBlank = " weekend, I went on a boat trip with some friends from my English course.",
            correctAnswer = "last",
            hintTr = "geçen",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_3",
            label = "3.",
            beforeBlank = "We got on the boat ",
            afterBlank = " 9:30...",
            correctAnswer = "at",
            hintTr = "saatlerden önce: at",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_4",
            label = "4.",
            beforeBlank = "...9:30 ",
            afterBlank = " the morning and spent the day visiting different islands and swimming in the sea.",
            correctAnswer = "in",
            hintTr = "in the morning",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_5",
            label = "5.",
            beforeBlank = "It is very beautiful here, but I am going back to the hotel ",
            afterBlank = " because I am getting too hot.",
            correctAnswer = "soon",
            hintTr = "yakında / birazdan",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_6",
            label = "6.",
            beforeBlank = "",
            afterBlank = " is my last day on the island. I plan to visit a famous temple then...",
            correctAnswer = "tomorrow",
            hintTr = "yarın",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_7",
            label = "7.",
            beforeBlank = "...then go dancing with some friends ",
            afterBlank = " night.",
            correctAnswer = "at",
            hintTr = "at night",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_8",
            label = "8.",
            beforeBlank = "I am flying home the day ",
            afterBlank = ", because I have to work...",
            correctAnswer = "after tomorrow",
            hintTr = "the day after tomorrow (öbür gün)",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_9",
            label = "9.",
            beforeBlank = "...because I have to work ",
            afterBlank = " Monday, but I would like to come back...",
            correctAnswer = "on",
            hintTr = "günlerden önce: on",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t17_bf2_10",
            label = "10.",
            beforeBlank = "...but I would like to come back ",
            afterBlank = " and see more of this beautiful place.",
            correctAnswer = "in the future",
            hintTr = "gelecekte / ileride",
            emoji = ""
        )
    )

    private val a1Topic17TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t17_q1",
            unitTitle = "Time words",
            questionText = "1. My mother met my father _____ 1998.",
            optionA = "on",
            optionB = "next",
            optionC = "in",
            optionD = "last",
            optionE = "ago",
            correctOption = "C",
            explanation = "Yıllardan önce 'in' edatı kullanılır (in 1998).",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q2",
            unitTitle = "Time words",
            questionText = "2. I saw Alice _____ on my way to school.",
            optionA = "soon",
            optionB = "at the moment",
            optionC = "tomorrow",
            optionD = "yesterday",
            optionE = "next",
            correctOption = "D",
            explanation = "Geçmiş zaman (saw) bildiren cümlede 'dün' anlamında yesterday kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q3",
            unitTitle = "Time words",
            questionText = "3. I often drink milk _____ night, before I go to bed.",
            optionA = "in",
            optionB = "at",
            optionC = "on",
            optionD = "tomorrow",
            optionE = "next",
            correctOption = "B",
            explanation = "Geceleyin / geceleri derken 'at night' edat kalıbı kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q4",
            unitTitle = "Time words",
            questionText = "4. Sam bought a new house _____.",
            optionA = "tomorrow",
            optionB = "at night",
            optionC = "in the future",
            optionD = "recently",
            optionE = "next year",
            correctOption = "D",
            explanation = "Geçmiş zaman için 'son zamanlarda / geçenlerde' anlamında recently uygundur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q5",
            unitTitle = "Time words",
            questionText = "5. I hope to visit Asia one day _____.",
            optionA = "at the moment",
            optionB = "last year",
            optionC = "in the future",
            optionD = "yesterday",
            optionE = "two days ago",
            correctOption = "C",
            explanation = "Gelecekte bir gün gitmeyi ummak için 'in the future' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q6",
            unitTitle = "Time words",
            questionText = "6. I usually watch television _____ the evening after dinner.",
            optionA = "in",
            optionB = "on",
            optionC = "at",
            optionD = "ago",
            optionE = "next",
            correctOption = "A",
            explanation = "Günün bölümlerinden akşam için 'in the evening' kalıbı kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q7",
            unitTitle = "Time words",
            questionText = "7. I have an important exam _____.",
            optionA = "yesterday",
            optionB = "recently",
            optionC = "the day after tomorrow",
            optionD = "two days ago",
            optionE = "in the past",
            correctOption = "C",
            explanation = "Geleceğe yönelik sınav tarihi için 'öbür gün' (the day after tomorrow) uygundur.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q8",
            unitTitle = "Time words",
            questionText = "8. I bought my phone a year _____ from the phone shop in town.",
            optionA = "next",
            optionB = "ago",
            optionC = "last",
            optionD = "recently",
            optionE = "future",
            correctOption = "B",
            explanation = "Bir yıl önce derken 'a year ago' zaman ifadesi kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q9",
            unitTitle = "Time words",
            questionText = "9. Nick is living with his parents _____ while he looks for another apartment.",
            optionA = "recently",
            optionB = "yesterday",
            optionC = "tomorrow",
            optionD = "at the moment",
            optionE = "in the past",
            correctOption = "D",
            explanation = "Şimdiki zamanda süregelen durum için 'şu anda' anlamında at the moment kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t17_q10",
            unitTitle = "Time words",
            questionText = "10. I drink coffee _____ the morning before I go to work.",
            optionA = "in",
            optionB = "on",
            optionC = "at",
            optionD = "yesterday",
            optionE = "ago",
            correctOption = "A",
            explanation = "Sabahleyin derken 'in the morning' kalıbı kullanılır.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic17InlineChoicesStep1 = listOf(
        InlineChoiceItem("Please speak softly because the infant is sleeping soundly ", "at the moment", "yesterday", "at the moment", ".", "⏱️", "şu anda / şu an"),
        InlineChoiceItem("The weather in our town is remarkably warm and pleasant ", "today", "ago", "today", ".", "📅", "bugün"),
        InlineChoiceItem("We stayed inside all afternoon because it rained heavily ", "yesterday", "tomorrow", "yesterday", ".", "⏪", "dün"),
        InlineChoiceItem("I traveled to the coast and went swimming ", "last", "next", "last", " weekend.", "⏮️", "geçen / önceki"),
        InlineChoiceItem("My elder brother moved abroad exactly two years ", "ago", "next", "ago", ".", "⏳", "önce"),
        InlineChoiceItem("Long before smartphones, people sent handwritten letters ", "in the past", "tomorrow", "in the past", ".", "📜", "geçmişte / eskiden"),
        InlineChoiceItem("Have you watched any exciting new science films ", "recently", "in a moment", "recently", "?", "🕒", "son zamanlarda / geçenlerde"),
        InlineChoiceItem("I met my best friend on Wednesday, which was ", "the day before yesterday", "tomorrow", "the day before yesterday", ".", "📆", "evvelsi gün"),
        InlineChoiceItem("I always wake up refreshed early ", "in the morning", "at night", "in the morning", " at sunrise.", "🌅", "sabahleyin / sabahları"),
        InlineChoiceItem("The bright stars and round moon glow clearly in the dark sky ", "at night", "in the morning", "at night", ".", "🌙", "geceleyin / geceleri")
    )

    private val a1Topic17InlineChoicesStep2 = listOf(
        InlineChoiceItem("We need to pack our luggage because our holiday starts ", "tomorrow", "yesterday", "tomorrow", " morning.", "⏩", "yarın"),
        InlineChoiceItem("Our teacher announced that we will have an English exam ", "next", "last", "next", " Friday.", "⏭️", "gelecek / önümüzdeki"),
        InlineChoiceItem("Please take a seat; the manager will meet you ", "in a moment", "yesterday", "in a moment", ".", "⌛", "birazdan / bir dakika içinde"),
        InlineChoiceItem("Space scientists believe people will live on the Moon ", "in the future", "in the past", "in the future", ".", "🚀", "gelecekte / ileride"),
        InlineChoiceItem("Today is Tuesday, so our trip begins on Thursday, ", "the day after tomorrow", "yesterday", "the day after tomorrow", ".", "📆", "öbür gün / yarından sonraki gün"),
        InlineChoiceItem("Hurry and sit down; the live concert is going to start ", "soon", "ago", "soon", ".", "⏰", "yakında / birazdan"),
        InlineChoiceItem("We usually play basketball with our school friends ", "on", "in", "on", " Saturday morning.", "🗓️", "on + day"),
        InlineChoiceItem("I often drink warm herbal tea and read a book ", "in the afternoon", "at night", "in the afternoon", " around 3 PM.", "☀️", "öğleden sonra"),
        InlineChoiceItem("Our family gathers around the kitchen table to eat dinner ", "in the evening", "in a moment", "in the evening", ".", "🌆", "akşamleyin / akşamları"),
        InlineChoiceItem("My parents were married ", "in", "on", "in", " 1999.", "🗓️", "in (yıllardan önce)")
    )

    private val a1Topic18BlankFill1WordBank = listOf(
        "come back", "come in", "get on", "get out", "go away",
        "go in", "go up", "hurry up", "sit down", "wake up"
    )

    private val a1Topic18BlankFillSentences1 = listOf(
        BlankFillItem(
            id = "cefr_a1_t18_bf1_1",
            label = "1.",
            beforeBlank = "It's late. Please ",
            afterBlank = " home now. We are waiting for you.",
            correctAnswer = "come back",
            hintTr = "geri gelmek / dönmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_2",
            label = "2.",
            beforeBlank = "The teacher heard a knock on the door and said, 'Please ",
            afterBlank = "!'",
            correctAnswer = "come in",
            hintTr = "içeri girmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_3",
            label = "3.",
            beforeBlank = "They always say goodbye before they ",
            afterBlank = " the bus.",
            correctAnswer = "get on",
            hintTr = "otobüse binmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_4",
            label = "4.",
            beforeBlank = "We needed five hours to ",
            afterBlank = " the mountain.",
            correctAnswer = "go up",
            hintTr = "yukarı çıkmak / tırmanmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_5",
            label = "5.",
            beforeBlank = "What a beautiful shop! Let's ",
            afterBlank = " and buy some presents.",
            correctAnswer = "go in",
            hintTr = "içeri girmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_6",
            label = "6.",
            beforeBlank = "He was angry and told me to ",
            afterBlank = ", so I left.",
            correctAnswer = "go away",
            hintTr = "çekip gitmek / uzaklaşmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_7",
            label = "7.",
            beforeBlank = "The children were tired, so they decided to ",
            afterBlank = ".",
            correctAnswer = "sit down",
            hintTr = "oturmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_8",
            label = "8.",
            beforeBlank = "They usually ",
            afterBlank = " at seven o'clock to go to school.",
            correctAnswer = "wake up",
            hintTr = "uyanmak",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_9",
            label = "9.",
            beforeBlank = "Come on, please ",
            afterBlank = " or we'll be late!",
            correctAnswer = "hurry up",
            hintTr = "acele etmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf1_10",
            label = "10.",
            beforeBlank = "You need to ",
            afterBlank = " of the taxi at the station.",
            correctAnswer = "get out",
            hintTr = "inmek / dışarı çıkmak",
            emoji = ""
        )
    )

    private val a1Topic18BlankFill2WordBank = listOf(
        "came back", "got off", "got on", "got up", "go in",
        "hurry up", "sit down", "went in", "went out", "woke up"
    )

    private val a1Topic18BlankFillSentences2 = listOf(
        BlankFillItem(
            id = "cefr_a1_t18_bf2_1",
            label = "1.",
            beforeBlank = "Last Saturday, my family and I wanted to go to the park. In the morning, I ",
            afterBlank = " very early.",
            correctAnswer = "woke up",
            hintTr = "uyandım",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_2",
            label = "2.",
            beforeBlank = "Then I ",
            afterBlank = " from bed and went to the kitchen.",
            correctAnswer = "got up",
            hintTr = "yataktan kalktım",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_3",
            label = "3.",
            beforeBlank = "My brother was already there. My mother said, 'Please ",
            afterBlank = " and have breakfast with us.'",
            correctAnswer = "sit down",
            hintTr = "oturun",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_4",
            label = "4.",
            beforeBlank = "After breakfast, we all left the house. My father told me, '",
            afterBlank = ", or we'll miss the bus!'",
            correctAnswer = "hurry up",
            hintTr = "acele et",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_5",
            label = "5.",
            beforeBlank = "At the bus stop, many people ",
            afterBlank = " the bus.",
            correctAnswer = "got on",
            hintTr = "otobüse bindi",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_6",
            label = "6.",
            beforeBlank = "We ",
            afterBlank = " the bus near the park and walked together.",
            correctAnswer = "got off",
            hintTr = "otobüsten indik",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_7",
            label = "7.",
            beforeBlank = "When we arrived at the park, we wanted to play football, but it started to rain. There is a small café in the park, so we decided to ",
            afterBlank = ".",
            correctAnswer = "go in",
            hintTr = "içeri girmek",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_8",
            label = "8.",
            beforeBlank = "After ten minutes the sun came back, so we ",
            afterBlank = " again.",
            correctAnswer = "went out",
            hintTr = "dışarı çıktık",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_9",
            label = "9.",
            beforeBlank = "In the afternoon, we were tired, so we went back home. When we ",
            afterBlank = ", my grandmother was standing by the door and was very happy to see us.",
            correctAnswer = "went in",
            hintTr = "içeri girdiğimizde",
            emoji = ""
        ),
        BlankFillItem(
            id = "cefr_a1_t18_bf2_10",
            label = "10.",
            beforeBlank = "She said, 'I'm glad you ",
            afterBlank = "!'",
            correctAnswer = "came back",
            hintTr = "geri geldiniz",
            emoji = ""
        )
    )

    private val a1Topic18TestQuestions = listOf(
        Grade8TestQuestion(
            id = "cefr_a1_t18_q1",
            unitTitle = "Basic phrasal verbs",
            questionText = "1. You need to _____ the stairs one floor.",
            optionA = "go down",
            optionB = "get off",
            optionC = "stand up",
            optionD = "hurry up",
            optionE = "get in",
            correctOption = "A",
            explanation = "Merdivenlerden bir kat aşağı inmek için 'go down' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q2",
            unitTitle = "Basic phrasal verbs",
            questionText = "2. Please _____ on the chair.",
            optionA = "sit down",
            optionB = "wake up",
            optionC = "go back",
            optionD = "get off",
            optionE = "come in",
            correctOption = "A",
            explanation = "Sandalyeye oturmak için 'sit down' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q3",
            unitTitle = "Basic phrasal verbs",
            questionText = "3. She _____ at seven o'clock every morning and has breakfast.",
            optionA = "gets on",
            optionB = "wakes up",
            optionC = "goes away",
            optionD = "sits down",
            optionE = "goes down",
            correctOption = "B",
            explanation = "Sabah saat yedide uyanmak için 'wakes up' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q4",
            unitTitle = "Basic phrasal verbs",
            questionText = "4. We must _____ the bus at the next stop.",
            optionA = "come in",
            optionB = "go up",
            optionC = "get off",
            optionD = "sit down",
            optionE = "wake up",
            correctOption = "C",
            explanation = "Otobüsten, trenden veya uçaktan inmek için 'get off' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q5",
            unitTitle = "Basic phrasal verbs",
            questionText = "5. It's late. We need to _____ home now.",
            optionA = "get in",
            optionB = "go away",
            optionC = "go back",
            optionD = "wake up",
            optionE = "get on",
            correctOption = "C",
            explanation = "Eve geri dönmek için 'go back' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q6",
            unitTitle = "Basic phrasal verbs",
            questionText = "6. They _____ the taxi quickly.",
            optionA = "got into",
            optionB = "went up",
            optionC = "went away",
            optionD = "stood up",
            optionE = "got off",
            correctOption = "A",
            explanation = "Taksiye veya arabaya binmek için 'got in / into' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q7",
            unitTitle = "Basic phrasal verbs",
            questionText = "7. We want to _____ for a walk in the park.",
            optionA = "stand up",
            optionB = "go out",
            optionC = "get off",
            optionD = "wake up",
            optionE = "come back",
            correctOption = "B",
            explanation = "Yürüyüşe çıkmak veya dışarı çıkmak için 'go out' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q8",
            unitTitle = "Basic phrasal verbs",
            questionText = "8. Please _____, or we will miss the bus!",
            optionA = "sit down",
            optionB = "hurry up",
            optionC = "wake up",
            optionD = "go back",
            optionE = "get on",
            correctOption = "B",
            explanation = "Acele etmek veya hızlı davranmak için 'hurry up' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q9",
            unitTitle = "Basic phrasal verbs",
            questionText = "9. The teacher asked the boy to _____ and answer the question.",
            optionA = "stand up",
            optionB = "go away",
            optionC = "get on",
            optionD = "hurry up",
            optionE = "get off",
            correctOption = "A",
            explanation = "Ayağa kalkmak için 'stand up' kullanılır.",
            illustrationEmoji = ""
        ),
        Grade8TestQuestion(
            id = "cefr_a1_t18_q10",
            unitTitle = "Basic phrasal verbs",
            questionText = "10. She told him to _____ of the car.",
            optionA = "stand up",
            optionB = "go away",
            optionC = "get out",
            optionD = "wake up",
            optionE = "go up",
            correctOption = "C",
            explanation = "Arabadan inmek veya dışarı çıkmak için 'get out' kullanılır.",
            illustrationEmoji = ""
        )
    )

    private val a1Topic18InlineChoicesStep1 = listOf(
        InlineChoiceItem("The yellow taxi arrived at the curb and we opened the door to ", "get in", "get off", "get in", ".", "🚕", "(arabaya, taksiye) binmek"),
        InlineChoiceItem("When the car stopped safely at the airport curb, we had to ", "get out", "get on", "get out", " of it.", "🚖", "(arabadan) inmek / çıkmak"),
        InlineChoiceItem("Commuters queued on the platform to ", "get on", "get out", "get on", " the morning passenger train.", "🚌", "(otobüse, trene) binmek"),
        InlineChoiceItem("Remember to take your backpack before you ", "get off", "get in", "get off", " the city bus.", "🚏", "(otobüsten, trenden) inmek"),
        InlineChoiceItem("The elevator was under maintenance, so we decided to ", "go up", "get off", "go up", " the staircase.", "⬆️", "yukarı çıkmak / tırmanmak"),
        InlineChoiceItem("The students walked carefully as they began to ", "go down", "wake up", "go down", " the steep hillside path.", "⬇️", "aşağı inmek"),
        InlineChoiceItem("When someone knocks on your office door, you smile and say 'Please ", "come in", "go away", "come in", "!/'", "🚪", "içeri girmek"),
        InlineChoiceItem("The weather is sunny and fresh, so let's ", "go out", "sit down", "go out", " for a pleasant walk in the park.", "🚶", "dışarı çıkmak"),
        InlineChoiceItem("My brother went to the bakery to buy bread and will ", "come back", "get on", "come back", " very soon.", "🔙", "geri gelmek / dönmek"),
        InlineChoiceItem("It is getting late and chilly outside, so we should ", "go back", "get out", "go back", " home now.", "🏠", "geri dönmek")
    )

    private val a1Topic18InlineChoicesStep2 = listOf(
        InlineChoiceItem("I usually set my morning alarm clock to ", "wake up", "hurry up", "wake up", " at 7:00 AM.", "⏰", "uyanmak"),
        InlineChoiceItem("After opening my eyes, I stretch and ", "get up", "sit down", "get up", " from bed to start the day.", "🛌", "yataktan kalkmak"),
        InlineChoiceItem("You look very tired after the long run; please ", "sit down", "stand up", "sit down", " on the comfortable sofa.", "🪑", "oturmak"),
        InlineChoiceItem("When the teacher entered the classroom, all the pupils had to ", "stand up", "lie down", "stand up", " politely.", "🧍", "ayağa kalkmak"),
        InlineChoiceItem("We only have five minutes left before the gate closes, so please ", "hurry up", "wake up", "hurry up", "!", "⚡", "acele etmek"),
        InlineChoiceItem("The frightened cat was scared by the loud noise and decided to ", "go away", "come in", "go away", " into the garden.", "🛫", "çekip gitmek / uzaklaşmak"),
        InlineChoiceItem("It started pouring with rain outside, so let's ", "go in", "get off", "go in", " the warm bookstore.", "🚪", "içeri girmek"),
        InlineChoiceItem("On warm summer evenings, neighborhood friends love to ", "go out", "wake up", "go out", " together.", "🚶", "dışarı çıkmak"),
        InlineChoiceItem("Please wipe your wet boots on the doormat before you ", "come in", "go away", "come in", ".", "🚪", "içeri girmek"),
        InlineChoiceItem("We loved our holiday in London and cannot wait to ", "come back", "get on", "come back", " next summer.", "🔙", "geri gelmek / dönmek")
    )


    data class CefrBlankFillExercise(
        val title: String,
        val wordBank: List<String>,
        val sentences: List<BlankFillItem>
    )

    fun getBlankFillExercises(unit: EnglishUnit): List<CefrBlankFillExercise> {
        if (unit.id == "cefr_a1_t01" || (unit.grade == 201 && unit.unitNumber == 1)) {
            val wordBank = a1Topic1BlankFillSentences.map { it.correctAnswer }.shuffled()
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Cümleler",
                    wordBank = wordBank,
                    sentences = a1Topic1BlankFillSentences
                )
            )
        }
        if (unit.id == "cefr_a1_t02" || (unit.grade == 201 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Cümleler",
                    wordBank = a1Topic2BlankFill1WordBank,
                    sentences = a1Topic2BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Günlük Rutin Hikayesi",
                    wordBank = a1Topic2BlankFill2WordBank,
                    sentences = a1Topic2BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t03" || (unit.grade == 201 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Aile ve Akrabalar",
                    wordBank = a1Topic3BlankFillWordBank,
                    sentences = a1Topic3BlankFillSentences
                )
            )
        }
        if (unit.id == "cefr_a1_t04" || (unit.grade == 201 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Zıt Sıfatlar",
                    wordBank = a1Topic4BlankFill1WordBank,
                    sentences = a1Topic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a1Topic4BlankFill2WordBank,
                    sentences = a1Topic4BlankFillSentences2
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 3: Pekiştirme",
                    wordBank = a1Topic4BlankFill3WordBank,
                    sentences = a1Topic4BlankFillSentences3
                )
            )
        }
        if (unit.id == "cefr_a1_t05" || (unit.grade == 201 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Günlük Rutinler",
                    wordBank = a1Topic5BlankFill1WordBank,
                    sentences = a1Topic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a1Topic5BlankFill2WordBank,
                    sentences = a1Topic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t06" || (unit.grade == 201 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Günler, Aylar ve Mevsimler",
                    wordBank = a1Topic6BlankFill1WordBank,
                    sentences = a1Topic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Pekiştirme ve Cümle Tamamlama",
                    wordBank = a1Topic6BlankFill2WordBank,
                    sentences = a1Topic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t07" || (unit.grade == 201 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yiyecekler ve Öğünler",
                    wordBank = a1Topic7BlankFill1WordBank,
                    sentences = a1Topic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a1Topic7BlankFill2WordBank,
                    sentences = a1Topic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t08" || (unit.grade == 201 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ülkeler, Milliyetler ve Diller",
                    wordBank = a1Topic8BlankFill1WordBank,
                    sentences = a1Topic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama ve Pekiştirme",
                    wordBank = a1Topic8BlankFill2WordBank,
                    sentences = a1Topic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t09" || (unit.grade == 201 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Dükkanlar ve Mağazalar",
                    wordBank = a1Topic9BlankFill1WordBank,
                    sentences = a1Topic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Alışveriş Diyalogları ve Kalıplar",
                    wordBank = a1Topic9BlankFill2WordBank,
                    sentences = a1Topic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t10" || (unit.grade == 201 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Vücudun Bölümleri",
                    wordBank = a1Topic10BlankFill1WordBank,
                    sentences = a1Topic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Vücut Bölümleri Cümle Tamamlama",
                    wordBank = a1Topic10BlankFill2WordBank,
                    sentences = a1Topic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t11" || (unit.grade == 201 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kıyafetler ve Giysiler",
                    wordBank = a1Topic11BlankFill1WordBank,
                    sentences = a1Topic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Kıyafet Eylemleri ve Kalıplar",
                    wordBank = a1Topic11BlankFill2WordBank,
                    sentences = a1Topic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t12" || (unit.grade == 201 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ev ve Eşyalar",
                    wordBank = a1Topic12BlankFill1WordBank,
                    sentences = a1Topic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Bir Günün Rutini ve Ev",
                    wordBank = a1Topic12BlankFill2WordBank,
                    sentences = a1Topic12BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t13" || (unit.grade == 201 && unit.unitNumber == 13)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Şehir ve Mekanlar",
                    wordBank = a1Topic13BlankFill1WordBank,
                    sentences = a1Topic13BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Şehirde Gezinti ve Hizmetler",
                    wordBank = a1Topic13BlankFill2WordBank,
                    sentences = a1Topic13BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t14" || (unit.grade == 201 && unit.unitNumber == 14)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Restoran ve Yemek Terimleri",
                    wordBank = a1Topic14BlankFill1WordBank,
                    sentences = a1Topic14BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Restoran Diyaloğu",
                    wordBank = a1Topic14BlankFill2WordBank,
                    sentences = a1Topic14BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t15" || (unit.grade == 201 && unit.unitNumber == 15)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yeme ve İçme Araçları",
                    wordBank = a1Topic15BlankFill1WordBank,
                    sentences = a1Topic15BlankFillSentences1
                )
            )
        }
        if (unit.id == "cefr_a1_t16" || (unit.grade == 201 && unit.unitNumber == 16)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Hareket Fiilleri",
                    wordBank = a1Topic16BlankFill1WordBank,
                    sentences = a1Topic16BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sağlıklı Bir Gün Hikayesi",
                    wordBank = a1Topic16BlankFill2WordBank,
                    sentences = a1Topic16BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t17" || (unit.grade == 201 && unit.unitNumber == 17)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Zaman İfadeleri",
                    wordBank = a1Topic17BlankFill1WordBank,
                    sentences = a1Topic17BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Yunanistan Tatil Mektubu",
                    wordBank = a1Topic17BlankFill2WordBank,
                    sentences = a1Topic17BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a1_t18" || (unit.grade == 201 && unit.unitNumber == 18)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Temel Deyimsel Fiiller",
                    wordBank = a1Topic18BlankFill1WordBank,
                    sentences = a1Topic18BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Park Gezisi ve Yağmur",
                    wordBank = a1Topic18BlankFill2WordBank,
                    sentences = a1Topic18BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t01" || (unit.grade == 202 && unit.unitNumber == 1)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Edatlar (Prepositions)",
                    wordBank = a2Topic1BlankFill1WordBank,
                    sentences = a2Topic1BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümlelerde Edat Kullanımı",
                    wordBank = a2Topic1BlankFill2WordBank,
                    sentences = a2Topic1BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t02" || (unit.grade == 202 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Dış Görünüşü Betimleme",
                    wordBank = a2Topic2BlankFill1WordBank,
                    sentences = a2Topic2BlankFillSentences1
                )
            )
        }
        if (unit.id == "cefr_a2_t03" || (unit.grade == 202 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kişilik Özellikleri",
                    wordBank = a2Topic3BlankFill1WordBank,
                    sentences = a2Topic3BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a2Topic3BlankFill2WordBank,
                    sentences = a2Topic3BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t04" || (unit.grade == 202 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Mağazalar ve Alışveriş",
                    wordBank = a2Topic4BlankFill1WordBank,
                    sentences = a2Topic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Mağaza Diyaloğu",
                    wordBank = a2Topic4BlankFill2WordBank,
                    sentences = a2Topic4BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t05" || (unit.grade == 202 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Giysiler ve Aksesuarlar",
                    wordBank = a2Topic5BlankFill1WordBank,
                    sentences = a2Topic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a2Topic5BlankFill2WordBank,
                    sentences = a2Topic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t06" || (unit.grade == 202 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ev İşleri ve Eylemler",
                    wordBank = a2Topic6BlankFill1WordBank,
                    sentences = a2Topic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a2Topic6BlankFill2WordBank,
                    sentences = a2Topic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t07" || (unit.grade == 202 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Şehirdeki Mekanlar",
                    wordBank = a2Topic7BlankFill1WordBank,
                    sentences = a2Topic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Şehir Sıfatları ve Cümleler",
                    wordBank = a2Topic7BlankFill2WordBank,
                    sentences = a2Topic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t08" || (unit.grade == 202 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Günlük Deyimsel Fiiller",
                    wordBank = a2Topic8BlankFill1WordBank,
                    sentences = a2Topic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümle Tamamlama",
                    wordBank = a2Topic8BlankFill2WordBank,
                    sentences = a2Topic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t09" || (unit.grade == 202 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Hava Durumu ve Sıcaklık",
                    wordBank = a2Topic9BlankFill1WordBank,
                    sentences = a2Topic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Doğa Olayları ve Fırtınalar",
                    wordBank = a2Topic9BlankFill2WordBank,
                    sentences = a2Topic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t10" || unit.id == "cefr_a2_t010" || (unit.grade == 202 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Otel Odaları ve Olanaklar",
                    wordBank = a2Topic10BlankFill1WordBank,
                    sentences = a2Topic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Otel Hizmetleri ve Rezervasyon",
                    wordBank = a2Topic10BlankFill2WordBank,
                    sentences = a2Topic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t11" || unit.id == "cefr_a2_t011" || (unit.grade == 202 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İlgi Alanları ve Hobiler",
                    wordBank = a2Topic11BlankFill1WordBank,
                    sentences = a2Topic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sanat, Spor ve Aktiviteler",
                    wordBank = a2Topic11BlankFill2WordBank,
                    sentences = a2Topic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t12" || unit.id == "cefr_a2_t012" || (unit.grade == 202 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İfade ve Konuşma Fiilleri",
                    wordBank = a2Topic12BlankFill1WordBank,
                    sentences = a2Topic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Cümlelerde Doğru Fiil Kullanımı",
                    wordBank = a2Topic12BlankFill2WordBank,
                    sentences = a2Topic12BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t13" || unit.id == "cefr_a2_t013" || (unit.grade == 202 && unit.unitNumber == 13)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yön Tarifleri ve Konum Edatları",
                    wordBank = a2Topic13BlankFill1WordBank,
                    sentences = a2Topic13BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sokak Yönergeleri ve Seyir",
                    wordBank = a2Topic13BlankFill2WordBank,
                    sentences = a2Topic13BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t14" || unit.id == "cefr_a2_t014" || (unit.grade == 202 && unit.unitNumber == 14)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Tatil ve Seyahat Terimleri",
                    wordBank = a2Topic14BlankFill1WordBank,
                    sentences = a2Topic14BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Tatil Aktiviteleri ve Fiilleri",
                    wordBank = a2Topic14BlankFill2WordBank,
                    sentences = a2Topic14BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t15" || unit.id == "cefr_a2_t015" || (unit.grade == 202 && unit.unitNumber == 15)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kırsal Binalar ve Araziler",
                    wordBank = a2Topic15BlankFill1WordBank,
                    sentences = a2Topic15BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Doğa, Su ve Coğrafi Şekiller",
                    wordBank = a2Topic15BlankFill2WordBank,
                    sentences = a2Topic15BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t16" || unit.id == "cefr_a2_t016" || (unit.grade == 202 && unit.unitNumber == 16)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kaplar ve Dilimler",
                    wordBank = a2Topic16BlankFill1WordBank,
                    sentences = a2Topic16BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Ambalajlar ve Porsiyonlar",
                    wordBank = a2Topic16BlankFill2WordBank,
                    sentences = a2Topic16BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t17" || unit.id == "cefr_a2_t017" || (unit.grade == 202 && unit.unitNumber == 17)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Cihazlar ve Donanım",
                    wordBank = a2Topic17BlankFill1WordBank,
                    sentences = a2Topic17BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: İnternet ve Dijital Eylemler",
                    wordBank = a2Topic17BlankFill2WordBank,
                    sentences = a2Topic17BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_a2_t18" || unit.id == "cefr_a2_t018" || (unit.grade == 202 && unit.unitNumber == 18)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sorunlar ve Çözümler (Set 1)",
                    wordBank = a2Topic18BlankFill1WordBank,
                    sentences = a2Topic18BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Günlük Durumlar ve İfadeler (Set 2)",
                    wordBank = a2Topic18BlankFill2WordBank,
                    sentences = a2Topic18BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t01" || unit.id == "cefr_b1_t1" || (unit.grade == 203 && unit.unitNumber == 1)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sabah ve Gün İçi Rutinler (Set 1)",
                    wordBank = b1Topic1BlankFill1WordBank,
                    sentences = b1Topic1BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Akşam ve Gece Alışkanlıkları (Set 2)",
                    wordBank = b1Topic1BlankFill2WordBank,
                    sentences = b1Topic1BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t02" || unit.id == "cefr_b1_t2" || (unit.grade == 203 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İnsanlar ve İlişki Rolleri (Set 1)",
                    wordBank = b1Topic2BlankFill1WordBank,
                    sentences = b1Topic2BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Eylemler ve İlişki Süreçleri (Set 2)",
                    wordBank = b1Topic2BlankFill2WordBank,
                    sentences = b1Topic2BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t03" || unit.id == "cefr_b1_t3" || (unit.grade == 203 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sınavlar ve Akademik Eylemler (Set 1)",
                    wordBank = b1Topic3BlankFill1WordBank,
                    sentences = b1Topic3BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Okul Türleri ve Dereceler (Set 2)",
                    wordBank = b1Topic3BlankFill2WordBank,
                    sentences = b1Topic3BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t04" || unit.id == "cefr_b1_t4" || (unit.grade == 203 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Para ve Bankacılık Eylemleri (Set 1)",
                    wordBank = b1Topic4BlankFill1WordBank,
                    sentences = b1Topic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Finansal Terimler ve Araçlar (Set 2)",
                    wordBank = b1Topic4BlankFill2WordBank,
                    sentences = b1Topic4BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t05" || unit.id == "cefr_b1_t5" || (unit.grade == 203 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kariyer ve Çalışma Eylemleri (Set 1)",
                    wordBank = b1Topic5BlankFill1WordBank,
                    sentences = b1Topic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: İş Türleri ve Çalışma Koşulları (Set 2)",
                    wordBank = b1Topic5BlankFill2WordBank,
                    sentences = b1Topic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t06" || unit.id == "cefr_b1_t6" || (unit.grade == 203 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yiyecekler ve Pişirme Yöntemleri (Set 1)",
                    wordBank = b1Topic6BlankFill1WordBank,
                    sentences = b1Topic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sebzeler, Deniz Ürünleri ve Diyet (Set 2)",
                    wordBank = b1Topic6BlankFill2WordBank,
                    sentences = b1Topic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t07" || unit.id == "cefr_b1_t7" || (unit.grade == 203 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Konaklama Türleri ve Genel Nitelikler (Set 1)",
                    wordBank = b1Topic7BlankFill1WordBank,
                    sentences = b1Topic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Hizmet, Temizlik, Konfor ve Fiyat (Set 2)",
                    wordBank = b1Topic7BlankFill2WordBank,
                    sentences = b1Topic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t08" || unit.id == "cefr_b1_t8" || (unit.grade == 203 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Taşıtlar ve Seyahat Kalıpları (Set 1)",
                    wordBank = b1Topic8BlankFill1WordBank,
                    sentences = b1Topic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Yol, Trafik ve Taşıt Terimleri (Set 2)",
                    wordBank = b1Topic8BlankFill2WordBank,
                    sentences = b1Topic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t09" || unit.id == "cefr_b1_t9" || (unit.grade == 203 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Evin Bölümleri ve Alanları (Set 1)",
                    wordBank = b1Topic9BlankFill1WordBank,
                    sentences = b1Topic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Ev Durumu, Nitelikler ve Tadilat (Set 2)",
                    wordBank = b1Topic9BlankFill2WordBank,
                    sentences = b1Topic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t10" || (unit.grade == 203 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sosyalleşme, Dışarı Çıkma ve Hobiler (Set 1)",
                    wordBank = b1Topic10BlankFill1WordBank,
                    sentences = b1Topic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Spor, Eğlence ve Keyif Aktiviteleri (Set 2)",
                    wordBank = b1Topic10BlankFill2WordBank,
                    sentences = b1Topic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t11" || (unit.grade == 203 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Spordaki Kişiler, Tesisler ve Eylemler (Set 1)",
                    wordBank = b1Topic11BlankFill1WordBank,
                    sentences = b1Topic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Hakemler, Sahalar, Rekorlar ve Top Hareketleri (Set 2)",
                    wordBank = b1Topic11BlankFill2WordBank,
                    sentences = b1Topic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t12" || (unit.grade == 203 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Vücudun Bölümleri ve Kemikler (Set 1)",
                    wordBank = b1Topic12BlankFill1WordBank,
                    sentences = b1Topic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Bedensel Eylemler, Hareketler ve Tepkiler (Set 2)",
                    wordBank = b1Topic12BlankFill2WordBank,
                    sentences = b1Topic12BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t13" || (unit.grade == 203 && unit.unitNumber == 13)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Manşetler, Yayınlar ve Medya İnsanları (Set 1)",
                    wordBank = b1Topic13BlankFill1WordBank,
                    sentences = b1Topic13BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Basın, Kanallar, Dinleyiciler ve Haberler (Set 2)",
                    wordBank = b1Topic13BlankFill2WordBank,
                    sentences = b1Topic13BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t14" || (unit.grade == 203 && unit.unitNumber == 14)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Hayvanlar ve Vücut Bölümleri (Set 1)",
                    wordBank = b1Topic14BlankFill1WordBank,
                    sentences = b1Topic14BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Hayvan Sesleri ve Karakteristik Özellikler (Set 2)",
                    wordBank = b1Topic14BlankFill2WordBank,
                    sentences = b1Topic14BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t15" || (unit.grade == 203 && unit.unitNumber == 15)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Film Türleri ve Sinema Formatları (Set 1)",
                    wordBank = b1Topic15BlankFill1WordBank,
                    sentences = b1Topic15BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Televizyon Şovları ve Yayın Formatları (Set 2)",
                    wordBank = b1Topic15BlankFill2WordBank,
                    sentences = b1Topic15BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t16" || (unit.grade == 203 && unit.unitNumber == 16)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Telefon Terimleri, Cihazlar ve Bildirimler (Set 1)",
                    wordBank = b1Topic16BlankFill1WordBank,
                    sentences = b1Topic16BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Arama İfadeleri, Hat Durumları ve İşlemler (Set 2)",
                    wordBank = b1Topic16BlankFill2WordBank,
                    sentences = b1Topic16BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t17" || (unit.grade == 203 && unit.unitNumber == 17)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yaş Grupları ve İnsan Gelişimi Evreleri (Set 1)",
                    wordBank = b1Topic17BlankFill1WordBank,
                    sentences = b1Topic17BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Yaş Dönemleri ve Hayat Safhaları (Set 2)",
                    wordBank = b1Topic17BlankFill2WordBank,
                    sentences = b1Topic17BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1_t18" || (unit.grade == 203 && unit.unitNumber == 18)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kirlilik Türleri ve Çevresel Hasarlar (Set 1)",
                    wordBank = b1Topic18BlankFill1WordBank,
                    sentences = b1Topic18BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Çevre Koruma Çözümleri ve Sürdürülebilirlik (Set 2)",
                    wordBank = b1Topic18BlankFill2WordBank,
                    sentences = b1Topic18BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t01" || (unit.grade == 204 && unit.unitNumber == 1)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Aşırı Hava Olayları ve Doğal Felaketler (Set 1)",
                    wordBank = b1pTopic1BlankFill1WordBank,
                    sentences = b1pTopic1BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Atmosfer Durumları, İklim ve Jeolojik Afetler (Set 2)",
                    wordBank = b1pTopic1BlankFill2WordBank,
                    sentences = b1pTopic1BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t02" || (unit.grade == 204 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yaygın Hastalıklar, Belirtiler ve Yaralanmalar (Set 1)",
                    wordBank = b1pTopic2BlankFill1WordBank,
                    sentences = b1pTopic2BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Tıbbi Tedaviler, Cerrahi ve İlaçlar (Set 2)",
                    wordBank = b1pTopic2BlankFill2WordBank,
                    sentences = b1pTopic2BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t03" || (unit.grade == 204 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Havalimanı Süreçleri ve Uçuş Aşamaları (Set 1)",
                    wordBank = b1pTopic3BlankFill1WordBank,
                    sentences = b1pTopic3BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Uçuş Ekibi, Güvenlik ve Uçak İçi Hizmetler (Set 2)",
                    wordBank = b1pTopic3BlankFill2WordBank,
                    sentences = b1pTopic3BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t04" || (unit.grade == 204 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ceza Yargılaması, Deliller ve İfade Süreçleri (Set 1)",
                    wordBank = b1pTopic4BlankFill1WordBank,
                    sentences = b1pTopic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Mahkeme Heyeti, Hukuki Roller ve Yargı Kararları (Set 2)",
                    wordBank = b1pTopic4BlankFill2WordBank,
                    sentences = b1pTopic4BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t05" || (unit.grade == 204 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Mülkiyet, Şiddet ve Mala Karşı Suçlar (Set 1)",
                    wordBank = b1pTopic5BlankFill1WordBank,
                    sentences = b1pTopic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Mali Suçlar, Bilişim ve Organize Suç Tipleri (Set 2)",
                    wordBank = b1pTopic5BlankFill2WordBank,
                    sentences = b1pTopic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t06" || (unit.grade == 204 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kumaş Türleri, Desenler ve Kalıplar (Set 1)",
                    wordBank = b1pTopic6BlankFill1WordBank,
                    sentences = b1pTopic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Giysi Eylemleri ve Bakım Fiilleri (Set 2)",
                    wordBank = b1pTopic6BlankFill2WordBank,
                    sentences = b1pTopic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t07" || (unit.grade == 204 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yapay Zekâ, Ağ Cihazları ve Sistem Terimleri (Set 1)",
                    wordBank = b1pTopic7BlankFill1WordBank,
                    sentences = b1pTopic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Yazılım Geliştirme, Sanal Gerçeklik ve Dijital Eylemler (Set 2)",
                    wordBank = b1pTopic7BlankFill2WordBank,
                    sentences = b1pTopic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t08" || (unit.grade == 204 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Olumlu Kişilik ve Karakter Özellikleri (Set 1)",
                    wordBank = b1pTopic8BlankFill1WordBank,
                    sentences = b1pTopic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Nötr ve Olumsuz Karakter Davranışları (Set 2)",
                    wordBank = b1pTopic8BlankFill2WordBank,
                    sentences = b1pTopic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t09" || (unit.grade == 204 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İşletme Yapısı, Borsa ve Gelir Terimleri (Set 1)",
                    wordBank = b1pTopic9BlankFill1WordBank,
                    sentences = b1pTopic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Kurumsal Fiiller ve Şirket Eylemleri (Set 2)",
                    wordBank = b1pTopic9BlankFill2WordBank,
                    sentences = b1pTopic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t10" || (unit.grade == 204 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Konut Türleri, Emlak ve Mülk Sorunları (Set 1)",
                    wordBank = b1pTopic10BlankFill1WordBank,
                    sentences = b1pTopic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: İkiz Evler, Kiracılık, Faturalar ve Yalıtım (Set 2)",
                    wordBank = b1pTopic10BlankFill2WordBank,
                    sentences = b1pTopic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t11" || (unit.grade == 204 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Korku Sıfatları, Tepkiler ve Fobiler (Set 1)",
                    wordBank = b1pTopic11BlankFill1WordBank,
                    sentences = b1pTopic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Fobik Durumlar ve Duygusal Tepkiler (Set 2)",
                    wordBank = b1pTopic11BlankFill2WordBank,
                    sentences = b1pTopic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t12" || (unit.grade == 204 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Memeliler, Yırtıcılar, Tehdit Altındaki Türler ve Barınaklar (Set 1)",
                    wordBank = b1pTopic12BlankFill1WordBank,
                    sentences = b1pTopic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sürüngenler, Leş Yiyiciler, Zararlılar ve Ekolojik Fiiller (Set 2)",
                    wordBank = b1pTopic12BlankFill2WordBank,
                    sentences = b1pTopic12BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t13" || (unit.grade == 204 && unit.unitNumber == 13)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Kitap Özellikleri, Olay Örgüsü Kırılmaları ve Okur Alışkanlıkları (Set 1)",
                    wordBank = b1pTopic13BlankFill1WordBank,
                    sentences = b1pTopic13BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Edebi Unsurlar, Anlatı Gelişimi ve Okuma Terimleri (Set 2)",
                    wordBank = b1pTopic13BlankFill2WordBank,
                    sentences = b1pTopic13BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t14" || (unit.grade == 204 && unit.unitNumber == 14)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Hayati İkilemeler, Zıtlıklar ve Günlük Kalıplar (Set 1)",
                    wordBank = b1pTopic14BlankFill1WordBank,
                    sentences = b1pTopic14BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Kamu Düzeni, Sadakat, Oyunlar ve Değerlendirmeler (Set 2)",
                    wordBank = b1pTopic14BlankFill2WordBank,
                    sentences = b1pTopic14BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t15" || (unit.grade == 204 && unit.unitNumber == 15)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Deniz Aşırı Seferler, Rotalar ve Gezi Çeşitleri (Set 1)",
                    wordBank = b1pTopic15BlankFill1WordBank,
                    sentences = b1pTopic15BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Şehir Kaçamakları, Sırt Çantalı Gezginlik ve Güzergâhlar (Set 2)",
                    wordBank = b1pTopic15BlankFill2WordBank,
                    sentences = b1pTopic15BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t16" || (unit.grade == 204 && unit.unitNumber == 16)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ev ve Tesisat Aksilikleri, Bozulmalar ve Sızıntılar (Set 1)",
                    wordBank = b1pTopic16BlankFill1WordBank,
                    sentences = b1pTopic16BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Fiziksel Yaralanmalar, Spazmlar ve Küçük Kazalar (Set 2)",
                    wordBank = b1pTopic16BlankFill2WordBank,
                    sentences = b1pTopic16BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t17" || (unit.grade == 204 && unit.unitNumber == 17)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sosyal Medya Paylaşımları, Etiketler ve Bildirimler (Set 1)",
                    wordBank = b1pTopic17BlankFill1WordBank,
                    sentences = b1pTopic17BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Canlı Yayınlar, Durum Güncellemeleri ve Tanışma Uygulamaları (Set 2)",
                    wordBank = b1pTopic17BlankFill2WordBank,
                    sentences = b1pTopic17BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b1p_t18" || (unit.grade == 204 && unit.unitNumber == 18)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Geri Adım Atma, Fikir Bulma ve Başarılı Olma (Set 1)",
                    wordBank = b1pTopic18BlankFill1WordBank,
                    sentences = b1pTopic18BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Telafi Etme, Devralma ve Meyvesini Verme (Set 2)",
                    wordBank = b1pTopic18BlankFill2WordBank,
                    sentences = b1pTopic18BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t01" || (unit.grade == 205 && unit.unitNumber == 1)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Çıkma, Aldatma ve İlişki Sonlandırma (Set 1)",
                    wordBank = b2Topic1BlankFill1WordBank,
                    sentences = b2Topic1BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Arkadaşlık Dinamikleri, Hayranlık ve Çatışmalar (Set 2)",
                    wordBank = b2Topic1BlankFill2WordBank,
                    sentences = b2Topic1BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t02" || (unit.grade == 205 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Olumlu, Olumsuz ve Nötr Duygular (Set 1)",
                    wordBank = b2Topic2BlankFill1WordBank,
                    sentences = b2Topic2BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Yoğun Duygular ve Ruh Halleri (Set 2)",
                    wordBank = b2Topic2BlankFill2WordBank,
                    sentences = b2Topic2BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t03" || (unit.grade == 205 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yayıncılık, Haber Sunuculuğu ve Sansür (Set 1)",
                    wordBank = b2Topic3BlankFill1WordBank,
                    sentences = b2Topic3BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Basın Bültenleri, Köşe Yazıları ve Medya Organları (Set 2)",
                    wordBank = b2Topic3BlankFill2WordBank,
                    sentences = b2Topic3BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t04" || (unit.grade == 205 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Ateşkes, İnsani Kriz ve Barış Görüşmeleri (Set 1)",
                    wordBank = b2Topic4BlankFill1WordBank,
                    sentences = b2Topic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Çatışma Eylemleri, İstilalar ve Geri Çekilme (Set 2)",
                    wordBank = b2Topic4BlankFill2WordBank,
                    sentences = b2Topic4BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t05" || (unit.grade == 205 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Şehir, Doğa ve Gezilecek Yerler (Set 1)",
                    wordBank = b2Topic5BlankFill1WordBank,
                    sentences = b2Topic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Tatil Aktiviteleri ve Seyahat Sıfatları (Set 2)",
                    wordBank = b2Topic5BlankFill2WordBank,
                    sentences = b2Topic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t06" || (unit.grade == 205 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Çevre Kirliliği, Karbon Ayak İzi ve İklim Tehditleri (Set 1)",
                    wordBank = b2Topic6BlankFill1WordBank,
                    sentences = b2Topic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Çevre Dostu Çözümler, Ağaçlandırma ve Yenilenebilir Enerji (Set 2)",
                    wordBank = b2Topic6BlankFill2WordBank,
                    sentences = b2Topic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t07" || (unit.grade == 205 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Faturalar, Krediler, İflas ve Finansal Terimler (Set 1)",
                    wordBank = b2Topic7BlankFill1WordBank,
                    sentences = b2Topic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Birikim, Yatırım, Bütçe ve Geçim Deyimleri (Set 2)",
                    wordBank = b2Topic7BlankFill2WordBank,
                    sentences = b2Topic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t08" || (unit.grade == 205 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yol Altyapısı, Kavşaklar ve Hız Kuralları (Set 1)",
                    wordBank = b2Topic8BlankFill1WordBank,
                    sentences = b2Topic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sürüş Manevraları, Güvenlik ve Trafik Olayları (Set 2)",
                    wordBank = b2Topic8BlankFill2WordBank,
                    sentences = b2Topic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t09" || (unit.grade == 205 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sağlık Durumu, Beslenme ve Tıbbi Tanımlar (Set 1)",
                    wordBank = b2Topic9BlankFill1WordBank,
                    sentences = b2Topic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Hastalık Eylemleri, İlaç ve İyileşme Süreci (Set 2)",
                    wordBank = b2Topic9BlankFill2WordBank,
                    sentences = b2Topic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t10" || (unit.grade == 205 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İstihdam, Haklar ve Mesleki Şartlar (Set 1)",
                    wordBank = b2Topic10BlankFill1WordBank,
                    sentences = b2Topic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Çalışma Eylemleri, İhbar ve İşten Ayrılma (Set 2)",
                    wordBank = b2Topic10BlankFill2WordBank,
                    sentences = b2Topic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t11" || (unit.grade == 205 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Akademik Kadro, Öğrenciler ve Ders Ödevleri (Set 1)",
                    wordBank = b2Topic11BlankFill1WordBank,
                    sentences = b2Topic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Üniversite Eylemleri, Burs ve Disiplin (Set 2)",
                    wordBank = b2Topic11BlankFill2WordBank,
                    sentences = b2Topic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t12" || (unit.grade == 205 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Hedefler, Engeller ve Başarı Faktörleri (Set 1)",
                    wordBank = b2Topic12BlankFill1WordBank,
                    sentences = b2Topic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Zorluklarla Başa Çıkma ve Beklentileri Aşma (Set 2)",
                    wordBank = b2Topic12BlankFill2WordBank,
                    sentences = b2Topic12BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t13" || (unit.grade == 205 && unit.unitNumber == 13)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Gıda Nitelikleri, Tazelik ve Tatlar (Set 1)",
                    wordBank = b2Topic13BlankFill1WordBank,
                    sentences = b2Topic13BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Mutfak Hazırlıkları ve Ürün Grupları (Set 2)",
                    wordBank = b2Topic13BlankFill2WordBank,
                    sentences = b2Topic13BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t14" || (unit.grade == 205 && unit.unitNumber == 14)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İnsan Sesi, İfadeler ve Vokal Tepkiler (Set 1)",
                    wordBank = b2Topic14BlankFill1WordBank,
                    sentences = b2Topic14BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Çevre Sesleri ve Mekanik Akustik (Set 2)",
                    wordBank = b2Topic14BlankFill2WordBank,
                    sentences = b2Topic14BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t15" || (unit.grade == 205 && unit.unitNumber == 15)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sosyal Kutlamalar ve Partiler (Set 1)",
                    wordBank = b2Topic15BlankFill1WordBank,
                    sentences = b2Topic15BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sosyal Eylemler ve Kişilik Rolleri (Set 2)",
                    wordBank = b2Topic15BlankFill2WordBank,
                    sentences = b2Topic15BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t16" || (unit.grade == 205 && unit.unitNumber == 16)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Film Prodüksiyonu, Gösterim ve Eleştiri Sıfatları (Set 1)",
                    wordBank = b2Topic16BlankFill1WordBank,
                    sentences = b2Topic16BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sinema Formatları, Ekip ve Sahne Unsurları (Set 2)",
                    wordBank = b2Topic16BlankFill2WordBank,
                    sentences = b2Topic16BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t17" || (unit.grade == 205 && unit.unitNumber == 17)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Cihaz Depolama, Yedekleme ve Sistem İşlemleri (Set 1)",
                    wordBank = b2Topic17BlankFill1WordBank,
                    sentences = b2Topic17BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sorun Giderme, Güncelleme ve Donanım (Set 2)",
                    wordBank = b2Topic17BlankFill2WordBank,
                    sentences = b2Topic17BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_b2_t18" || (unit.grade == 205 && unit.unitNumber == 18)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Temel Deyimsel Fiiller 1-10 (Set 1)",
                    wordBank = b2Topic18BlankFill1WordBank,
                    sentences = b2Topic18BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Zorluklar, Kaynaklar ve İletişim 11-20 (Set 2)",
                    wordBank = b2Topic18BlankFill2WordBank,
                    sentences = b2Topic18BlankFillSentences2
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 3: İlerleme, Çözüm ve Sosyal Eylemler 21-30 (Set 3)",
                    wordBank = b2Topic18BlankFill3WordBank,
                    sentences = b2Topic18BlankFillSentences3
                )
            )
        }
        if (unit.id == "cefr_b2_t19" || (unit.grade == 205 && unit.unitNumber == 19)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: İletişim, Duygular ve İlişkiler 31-40 (Set 1)",
                    wordBank = b2Topic19BlankFill1WordBank,
                    sentences = b2Topic19BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Tutumlar, Olaylar ve Tepkiler 41-50 (Set 2)",
                    wordBank = b2Topic19BlankFill2WordBank,
                    sentences = b2Topic19BlankFillSentences2
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 3: Karşılaşmalar, Eylemler ve Tüketim 51-60 (Set 3)",
                    wordBank = b2Topic19BlankFill3WordBank,
                    sentences = b2Topic19BlankFillSentences3
                )
            )
        }
        if (unit.id == "cefr_c1_t01" || unit.id == "cefr_c1_t1" || (unit.grade == 206 && unit.unitNumber == 1)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Gülme, Sevinç, Mahcubiyet ve Öfke Tepkileri (Set 1)",
                    wordBank = c1Topic1BlankFill1WordBank,
                    sentences = c1Topic1BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Üzüntü, Hayal Kırıklığı, Telaş ve Şaşkınlık (Set 2)",
                    wordBank = c1Topic1BlankFill2WordBank,
                    sentences = c1Topic1BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t02" || unit.id == "cefr_c1_t2" || (unit.grade == 206 && unit.unitNumber == 2)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yavaş, Zorlu ve Sakin Yürüyüşler (Set 1)",
                    wordBank = c1Topic2BlankFill1WordBank,
                    sentences = c1Topic2BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Gösterişli, Hızlı ve Özel Hareket Türleri (Set 2)",
                    wordBank = c1Topic2BlankFill2WordBank,
                    sentences = c1Topic2BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t03" || unit.id == "cefr_c1_t3" || (unit.grade == 206 && unit.unitNumber == 3)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yaklaşık Rakamlar ve Resmî İfadeler (Set 1)",
                    wordBank = c1Topic3BlankFill1WordBank,
                    sentences = c1Topic3BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Sınırlar, Ekler ve Kısmi Doğruluk (Set 2)",
                    wordBank = c1Topic3BlankFill2WordBank,
                    sentences = c1Topic3BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t04" || unit.id == "cefr_c1_t4" || (unit.grade == 206 && unit.unitNumber == 4)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Görüş, Doğrudanlık ve Kötüleşen Durumlar (Set 1)",
                    wordBank = c1Topic4BlankFill1WordBank,
                    sentences = c1Topic4BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Özetleme, Örnekleme ve Beklenmedik Tepkiler (Set 2)",
                    wordBank = c1Topic4BlankFill2WordBank,
                    sentences = c1Topic4BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t05" || unit.id == "cefr_c1_t5" || (unit.grade == 206 && unit.unitNumber == 5)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Endişe, Kesinlik ve Tutum Eşdizimleri (Set 1)",
                    wordBank = c1Topic5BlankFill1WordBank,
                    sentences = c1Topic5BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: İlişki, Neden-Sonuç ve Yaygınlık Eşdizimleri (Set 2)",
                    wordBank = c1Topic5BlankFill2WordBank,
                    sentences = c1Topic5BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t06" || unit.id == "cefr_c1_t6" || (unit.grade == 206 && unit.unitNumber == 6)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Yeme ve İçme Eylemleri (Set 1)",
                    wordBank = c1Topic6BlankFill1WordBank,
                    sentences = c1Topic6BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Diyet, Gıda Kalitesi ve Deyimler (Set 2)",
                    wordBank = c1Topic6BlankFill2WordBank,
                    sentences = c1Topic6BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t07" || unit.id == "cefr_c1_t7" || (unit.grade == 206 && unit.unitNumber == 7)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Mekan Deyimleri (Set 1)",
                    wordBank = c1Topic7BlankFill1WordBank,
                    sentences = c1Topic7BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Zaman Deyimleri (Set 2)",
                    wordBank = c1Topic7BlankFill2WordBank,
                    sentences = c1Topic7BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t08" || unit.id == "cefr_c1_t8" || (unit.grade == 206 && unit.unitNumber == 8)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Anayasal Yapı ve Yasa Yapımı (Set 1)",
                    wordBank = c1Topic8BlankFill1WordBank,
                    sentences = c1Topic8BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Hükûmet, Seçimler ve Meşruiyet (Set 2)",
                    wordBank = c1Topic8BlankFill2WordBank,
                    sentences = c1Topic8BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t09" || unit.id == "cefr_c1_t9" || (unit.grade == 206 && unit.unitNumber == 9)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Neden-Sonuç Fiilleri ve Kalıpları (Set 1)",
                    wordBank = c1Topic9BlankFill1WordBank,
                    sentences = c1Topic9BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Eşdizimler ve Sabit Kalıplar (Set 2)",
                    wordBank = c1Topic9BlankFill2WordBank,
                    sentences = c1Topic9BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t10" || (unit.grade == 206 && unit.unitNumber == 10)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Sayılar, Oranlar ve Eğilimler (Set 1)",
                    wordBank = c1Topic10BlankFill1WordBank,
                    sentences = c1Topic10BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: İstatistiksel Terimler ve Karşılaştırmalar (Set 2)",
                    wordBank = c1Topic10BlankFill2WordBank,
                    sentences = c1Topic10BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t11" || (unit.grade == 206 && unit.unitNumber == 11)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Avantajlar, Dezavantajlar ve Nitelikler (Set 1)",
                    wordBank = c1Topic11BlankFill1WordBank,
                    sentences = c1Topic11BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Maliyetler, Denge ve Karar Verme (Set 2)",
                    wordBank = c1Topic11BlankFill2WordBank,
                    sentences = c1Topic11BlankFillSentences2
                )
            )
        }
        if (unit.id == "cefr_c1_t12" || (unit.grade == 206 && unit.unitNumber == 12)) {
            return listOf(
                CefrBlankFillExercise(
                    title = "Alıştırma 1: Argüman Geliştirme ve Kabul İfadeleri (Set 1)",
                    wordBank = c1Topic12BlankFill1WordBank,
                    sentences = c1Topic12BlankFillSentences1
                ),
                CefrBlankFillExercise(
                    title = "Alıştırma 2: Kanıtlama, Sorgulama ve Çürütme (Set 2)",
                    wordBank = c1Topic12BlankFill2WordBank,
                    sentences = c1Topic12BlankFillSentences2
                )
            )
        }
        return emptyList()
    }

    fun getBlankFillExercise(unit: EnglishUnit): Pair<List<String>, List<BlankFillItem>>? {
        val exercises = getBlankFillExercises(unit)
        if (exercises.isNotEmpty()) {
            return Pair(exercises.first().wordBank, exercises.first().sentences)
        }
        return null
    }

    fun getInlineChoiceItems(unit: EnglishUnit, step: Int = 1): List<InlineChoiceItem> {
        if (unit.id == "cefr_a1_t01" || (unit.grade == 201 && unit.unitNumber == 1)) {
            return a1Topic1InlineChoices
        }
        if (unit.id == "cefr_a1_t02" || (unit.grade == 201 && unit.unitNumber == 2)) {
            return a1Topic2InlineChoices
        }
        if (unit.id == "cefr_a1_t03" || (unit.grade == 201 && unit.unitNumber == 3)) {
            return a1Topic3InlineChoices
        }
        if (unit.id == "cefr_a1_t04" || (unit.grade == 201 && unit.unitNumber == 4)) {
            return if (step == 2) a1Topic4InlineChoicesStep2 else a1Topic4InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t05" || (unit.grade == 201 && unit.unitNumber == 5)) {
            return if (step == 2) a1Topic5InlineChoicesStep2 else a1Topic5InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t06" || (unit.grade == 201 && unit.unitNumber == 6)) {
            return if (step == 2) a1Topic6InlineChoicesStep2 else a1Topic6InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t07" || (unit.grade == 201 && unit.unitNumber == 7)) {
            return if (step == 2) a1Topic7InlineChoicesStep2 else a1Topic7InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t08" || (unit.grade == 201 && unit.unitNumber == 8)) {
            return if (step == 2) a1Topic8InlineChoicesStep2 else a1Topic8InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t09" || (unit.grade == 201 && unit.unitNumber == 9)) {
            return if (step == 2) a1Topic9InlineChoicesStep2 else a1Topic9InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t10" || (unit.grade == 201 && unit.unitNumber == 10)) {
            return if (step == 2) a1Topic10InlineChoicesStep2 else a1Topic10InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t11" || (unit.grade == 201 && unit.unitNumber == 11)) {
            return if (step == 2) a1Topic11InlineChoicesStep2 else a1Topic11InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t12" || (unit.grade == 201 && unit.unitNumber == 12)) {
            return if (step == 2) a1Topic12InlineChoicesStep2 else a1Topic12InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t13" || (unit.grade == 201 && unit.unitNumber == 13)) {
            return if (step == 2) a1Topic13InlineChoicesStep2 else a1Topic13InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t14" || (unit.grade == 201 && unit.unitNumber == 14)) {
            return if (step == 2) a1Topic14InlineChoicesStep2 else a1Topic14InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t15" || (unit.grade == 201 && unit.unitNumber == 15)) {
            return if (step == 2) a1Topic15InlineChoicesStep2 else a1Topic15InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t16" || (unit.grade == 201 && unit.unitNumber == 16)) {
            return if (step == 2) a1Topic16InlineChoicesStep2 else a1Topic16InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t17" || (unit.grade == 201 && unit.unitNumber == 17)) {
            return if (step == 2) a1Topic17InlineChoicesStep2 else a1Topic17InlineChoicesStep1
        }
        if (unit.id == "cefr_a1_t18" || (unit.grade == 201 && unit.unitNumber == 18)) {
            return if (step == 2) a1Topic18InlineChoicesStep2 else a1Topic18InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t01" || (unit.grade == 202 && unit.unitNumber == 1)) {
            return if (step == 2) a2Topic1InlineChoicesStep2 else a2Topic1InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t02" || (unit.grade == 202 && unit.unitNumber == 2)) {
            return if (step == 2) a2Topic2InlineChoicesStep2 else a2Topic2InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t03" || (unit.grade == 202 && unit.unitNumber == 3)) {
            return if (step == 2) a2Topic3InlineChoicesStep2 else a2Topic3InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t04" || (unit.grade == 202 && unit.unitNumber == 4)) {
            return if (step == 2) a2Topic4InlineChoicesStep2 else a2Topic4InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t05" || (unit.grade == 202 && unit.unitNumber == 5)) {
            return if (step == 2) a2Topic5InlineChoicesStep2 else a2Topic5InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t06" || (unit.grade == 202 && unit.unitNumber == 6)) {
            return if (step == 2) a2Topic6InlineChoicesStep2 else a2Topic6InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t07" || (unit.grade == 202 && unit.unitNumber == 7)) {
            return if (step == 2) a2Topic7InlineChoicesStep2 else a2Topic7InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t08" || (unit.grade == 202 && unit.unitNumber == 8)) {
            return if (step == 2) a2Topic8InlineChoicesStep2 else a2Topic8InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t09" || (unit.grade == 202 && unit.unitNumber == 9)) {
            return if (step == 2) a2Topic9InlineChoicesStep2 else a2Topic9InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t10" || unit.id == "cefr_a2_t010" || (unit.grade == 202 && unit.unitNumber == 10)) {
            return if (step == 2) a2Topic10InlineChoicesStep2 else a2Topic10InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t11" || unit.id == "cefr_a2_t011" || (unit.grade == 202 && unit.unitNumber == 11)) {
            return if (step == 2) a2Topic11InlineChoicesStep2 else a2Topic11InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t12" || unit.id == "cefr_a2_t012" || (unit.grade == 202 && unit.unitNumber == 12)) {
            return if (step == 2) a2Topic12InlineChoicesStep2 else a2Topic12InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t13" || unit.id == "cefr_a2_t013" || (unit.grade == 202 && unit.unitNumber == 13)) {
            return if (step == 2) a2Topic13InlineChoicesStep2 else a2Topic13InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t14" || unit.id == "cefr_a2_t014" || (unit.grade == 202 && unit.unitNumber == 14)) {
            return if (step == 2) a2Topic14InlineChoicesStep2 else a2Topic14InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t15" || unit.id == "cefr_a2_t015" || (unit.grade == 202 && unit.unitNumber == 15)) {
            return if (step == 2) a2Topic15InlineChoicesStep2 else a2Topic15InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t16" || unit.id == "cefr_a2_t016" || (unit.grade == 202 && unit.unitNumber == 16)) {
            return if (step == 2) a2Topic16InlineChoicesStep2 else a2Topic16InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t17" || unit.id == "cefr_a2_t017" || (unit.grade == 202 && unit.unitNumber == 17)) {
            return if (step == 2) a2Topic17InlineChoicesStep2 else a2Topic17InlineChoicesStep1
        }
        if (unit.id == "cefr_a2_t18" || unit.id == "cefr_a2_t018" || (unit.grade == 202 && unit.unitNumber == 18)) {
            return if (step == 2) a2Topic18InlineChoicesStep2 else a2Topic18InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t01" || unit.id == "cefr_b1_t1" || (unit.grade == 203 && unit.unitNumber == 1)) {
            return if (step == 2) b1Topic1InlineChoicesStep2 else b1Topic1InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t02" || unit.id == "cefr_b1_t2" || (unit.grade == 203 && unit.unitNumber == 2)) {
            return if (step == 2) b1Topic2InlineChoicesStep2 else b1Topic2InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t03" || unit.id == "cefr_b1_t3" || (unit.grade == 203 && unit.unitNumber == 3)) {
            return if (step == 2) b1Topic3InlineChoicesStep2 else b1Topic3InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t04" || unit.id == "cefr_b1_t4" || (unit.grade == 203 && unit.unitNumber == 4)) {
            return if (step == 2) b1Topic4InlineChoicesStep2 else b1Topic4InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t05" || unit.id == "cefr_b1_t5" || (unit.grade == 203 && unit.unitNumber == 5)) {
            return if (step == 2) b1Topic5InlineChoicesStep2 else b1Topic5InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t06" || unit.id == "cefr_b1_t6" || (unit.grade == 203 && unit.unitNumber == 6)) {
            return if (step == 2) b1Topic6InlineChoicesStep2 else b1Topic6InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t07" || unit.id == "cefr_b1_t7" || (unit.grade == 203 && unit.unitNumber == 7)) {
            return if (step == 2) b1Topic7InlineChoicesStep2 else b1Topic7InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t08" || unit.id == "cefr_b1_t8" || (unit.grade == 203 && unit.unitNumber == 8)) {
            return if (step == 2) b1Topic8InlineChoicesStep2 else b1Topic8InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t09" || unit.id == "cefr_b1_t9" || (unit.grade == 203 && unit.unitNumber == 9)) {
            return if (step == 2) b1Topic9InlineChoicesStep2 else b1Topic9InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t10" || (unit.grade == 203 && unit.unitNumber == 10)) {
            return if (step == 2) b1Topic10InlineChoicesStep2 else b1Topic10InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t11" || (unit.grade == 203 && unit.unitNumber == 11)) {
            return if (step == 2) b1Topic11InlineChoicesStep2 else b1Topic11InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t12" || (unit.grade == 203 && unit.unitNumber == 12)) {
            return if (step == 2) b1Topic12InlineChoicesStep2 else b1Topic12InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t13" || (unit.grade == 203 && unit.unitNumber == 13)) {
            return if (step == 2) b1Topic13InlineChoicesStep2 else b1Topic13InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t14" || (unit.grade == 203 && unit.unitNumber == 14)) {
            return if (step == 2) b1Topic14InlineChoicesStep2 else b1Topic14InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t15" || (unit.grade == 203 && unit.unitNumber == 15)) {
            return if (step == 2) b1Topic15InlineChoicesStep2 else b1Topic15InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t16" || (unit.grade == 203 && unit.unitNumber == 16)) {
            return if (step == 2) b1Topic16InlineChoicesStep2 else b1Topic16InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t17" || (unit.grade == 203 && unit.unitNumber == 17)) {
            return if (step == 2) b1Topic17InlineChoicesStep2 else b1Topic17InlineChoicesStep1
        }
        if (unit.id == "cefr_b1_t18" || (unit.grade == 203 && unit.unitNumber == 18)) {
            return if (step == 2) b1Topic18InlineChoicesStep2 else b1Topic18InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t01" || (unit.grade == 204 && unit.unitNumber == 1)) {
            return if (step == 2) b1pTopic1InlineChoicesStep2 else b1pTopic1InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t02" || (unit.grade == 204 && unit.unitNumber == 2)) {
            return if (step == 2) b1pTopic2InlineChoicesStep2 else b1pTopic2InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t03" || (unit.grade == 204 && unit.unitNumber == 3)) {
            return if (step == 2) b1pTopic3InlineChoicesStep2 else b1pTopic3InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t04" || (unit.grade == 204 && unit.unitNumber == 4)) {
            return if (step == 2) b1pTopic4InlineChoicesStep2 else b1pTopic4InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t05" || (unit.grade == 204 && unit.unitNumber == 5)) {
            return if (step == 2) b1pTopic5InlineChoicesStep2 else b1pTopic5InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t06" || (unit.grade == 204 && unit.unitNumber == 6)) {
            return if (step == 2) b1pTopic6InlineChoicesStep2 else b1pTopic6InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t07" || (unit.grade == 204 && unit.unitNumber == 7)) {
            return if (step == 2) b1pTopic7InlineChoicesStep2 else b1pTopic7InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t08" || (unit.grade == 204 && unit.unitNumber == 8)) {
            return if (step == 2) b1pTopic8InlineChoicesStep2 else b1pTopic8InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t09" || (unit.grade == 204 && unit.unitNumber == 9)) {
            return if (step == 2) b1pTopic9InlineChoicesStep2 else b1pTopic9InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t10" || (unit.grade == 204 && unit.unitNumber == 10)) {
            return if (step == 2) b1pTopic10InlineChoicesStep2 else b1pTopic10InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t11" || (unit.grade == 204 && unit.unitNumber == 11)) {
            return if (step == 2) b1pTopic11InlineChoicesStep2 else b1pTopic11InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t12" || (unit.grade == 204 && unit.unitNumber == 12)) {
            return if (step == 2) b1pTopic12InlineChoicesStep2 else b1pTopic12InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t13" || (unit.grade == 204 && unit.unitNumber == 13)) {
            return if (step == 2) b1pTopic13InlineChoicesStep2 else b1pTopic13InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t14" || (unit.grade == 204 && unit.unitNumber == 14)) {
            return if (step == 2) b1pTopic14InlineChoicesStep2 else b1pTopic14InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t15" || (unit.grade == 204 && unit.unitNumber == 15)) {
            return if (step == 2) b1pTopic15InlineChoicesStep2 else b1pTopic15InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t16" || (unit.grade == 204 && unit.unitNumber == 16)) {
            return if (step == 2) b1pTopic16InlineChoicesStep2 else b1pTopic16InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t17" || (unit.grade == 204 && unit.unitNumber == 17)) {
            return if (step == 2) b1pTopic17InlineChoicesStep2 else b1pTopic17InlineChoicesStep1
        }
        if (unit.id == "cefr_b1p_t18" || (unit.grade == 204 && unit.unitNumber == 18)) {
            return if (step == 2) b1pTopic18InlineChoicesStep2 else b1pTopic18InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t01" || (unit.grade == 205 && unit.unitNumber == 1)) {
            return if (step == 2) b2Topic1InlineChoicesStep2 else b2Topic1InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t02" || (unit.grade == 205 && unit.unitNumber == 2)) {
            return if (step == 2) b2Topic2InlineChoicesStep2 else b2Topic2InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t03" || (unit.grade == 205 && unit.unitNumber == 3)) {
            return if (step == 2) b2Topic3InlineChoicesStep2 else b2Topic3InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t04" || (unit.grade == 205 && unit.unitNumber == 4)) {
            return if (step == 2) b2Topic4InlineChoicesStep2 else b2Topic4InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t05" || (unit.grade == 205 && unit.unitNumber == 5)) {
            return if (step == 2) b2Topic5InlineChoicesStep2 else b2Topic5InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t06" || (unit.grade == 205 && unit.unitNumber == 6)) {
            return if (step == 2) b2Topic6InlineChoicesStep2 else b2Topic6InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t07" || (unit.grade == 205 && unit.unitNumber == 7)) {
            return if (step == 2) b2Topic7InlineChoicesStep2 else b2Topic7InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t08" || (unit.grade == 205 && unit.unitNumber == 8)) {
            return if (step == 2) b2Topic8InlineChoicesStep2 else b2Topic8InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t09" || (unit.grade == 205 && unit.unitNumber == 9)) {
            return if (step == 2) b2Topic9InlineChoicesStep2 else b2Topic9InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t10" || (unit.grade == 205 && unit.unitNumber == 10)) {
            return if (step == 2) b2Topic10InlineChoicesStep2 else b2Topic10InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t11" || (unit.grade == 205 && unit.unitNumber == 11)) {
            return if (step == 2) b2Topic11InlineChoicesStep2 else b2Topic11InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t12" || (unit.grade == 205 && unit.unitNumber == 12)) {
            return if (step == 2) b2Topic12InlineChoicesStep2 else b2Topic12InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t13" || (unit.grade == 205 && unit.unitNumber == 13)) {
            return if (step == 2) b2Topic13InlineChoicesStep2 else b2Topic13InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t14" || (unit.grade == 205 && unit.unitNumber == 14)) {
            return if (step == 2) b2Topic14InlineChoicesStep2 else b2Topic14InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t15" || (unit.grade == 205 && unit.unitNumber == 15)) {
            return if (step == 2) b2Topic15InlineChoicesStep2 else b2Topic15InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t16" || (unit.grade == 205 && unit.unitNumber == 16)) {
            return if (step == 2) b2Topic16InlineChoicesStep2 else b2Topic16InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t17" || (unit.grade == 205 && unit.unitNumber == 17)) {
            return if (step == 2) b2Topic17InlineChoicesStep2 else b2Topic17InlineChoicesStep1
        }
        if (unit.id == "cefr_b2_t18" || (unit.grade == 205 && unit.unitNumber == 18)) {
            return when (step) {
                2 -> b2Topic18InlineChoicesStep2
                3 -> b2Topic18InlineChoicesStep3
                else -> b2Topic18InlineChoicesStep1
            }
        }
        if (unit.id == "cefr_b2_t19" || (unit.grade == 205 && unit.unitNumber == 19)) {
            return when (step) {
                2 -> b2Topic19InlineChoicesStep2
                3 -> b2Topic19InlineChoicesStep3
                else -> b2Topic19InlineChoicesStep1
            }
        }
        if (unit.id == "cefr_c1_t01" || unit.id == "cefr_c1_t1" || (unit.grade == 206 && unit.unitNumber == 1)) {
            return if (step == 2) c1Topic1InlineChoicesStep2 else c1Topic1InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t02" || unit.id == "cefr_c1_t2" || (unit.grade == 206 && unit.unitNumber == 2)) {
            return when (step) {
                2 -> c1Topic2InlineChoicesStep2
                3 -> c1Topic2InlineChoicesStep3
                else -> c1Topic2InlineChoicesStep1
            }
        }
        if (unit.id == "cefr_c1_t03" || unit.id == "cefr_c1_t3" || (unit.grade == 206 && unit.unitNumber == 3)) {
            return if (step == 2) c1Topic3InlineChoicesStep2 else c1Topic3InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t04" || unit.id == "cefr_c1_t4" || (unit.grade == 206 && unit.unitNumber == 4)) {
            return if (step == 2) c1Topic4InlineChoicesStep2 else c1Topic4InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t05" || unit.id == "cefr_c1_t5" || (unit.grade == 206 && unit.unitNumber == 5)) {
            return if (step == 2) c1Topic5InlineChoicesStep2 else c1Topic5InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t06" || unit.id == "cefr_c1_t6" || (unit.grade == 206 && unit.unitNumber == 6)) {
            return if (step == 2) c1Topic6InlineChoicesStep2 else c1Topic6InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t07" || unit.id == "cefr_c1_t7" || (unit.grade == 206 && unit.unitNumber == 7)) {
            return if (step == 2) c1Topic7InlineChoicesStep2 else c1Topic7InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t08" || unit.id == "cefr_c1_t8" || (unit.grade == 206 && unit.unitNumber == 8)) {
            return if (step == 2) c1Topic8InlineChoicesStep2 else c1Topic8InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t09" || unit.id == "cefr_c1_t9" || (unit.grade == 206 && unit.unitNumber == 9)) {
            return if (step == 2) c1Topic9InlineChoicesStep2 else c1Topic9InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t10" || (unit.grade == 206 && unit.unitNumber == 10)) {
            return if (step == 2) c1Topic10InlineChoicesStep2 else c1Topic10InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t11" || (unit.grade == 206 && unit.unitNumber == 11)) {
            return if (step == 2) c1Topic11InlineChoicesStep2 else c1Topic11InlineChoicesStep1
        }
        if (unit.id == "cefr_c1_t12" || (unit.grade == 206 && unit.unitNumber == 12)) {
            return if (step == 2) c1Topic12InlineChoicesStep2 else c1Topic12InlineChoicesStep1
        }
        return emptyList()
    }

    fun getTestsForUnit(unit: EnglishUnit): List<Grade8Test> {
        if (unit.id == "cefr_a1_t01" || (unit.grade == 201 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Common Things",
                    description = "10 Soruluk Kelime ve Tanım Testi (A - E Şıkları)",
                    questions = a1Topic1TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t02" || (unit.grade == 201 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Common Verbs and Phrases",
                    description = "10 Soruluk Fiil ve Fiil Öbekleri Testi (A - E Şıkları)",
                    questions = a1Topic2TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t03" || (unit.grade == 201 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Family and Relatives",
                    description = "10 Soruluk Aile ve Akrabalar Testi (A - E Şıkları)",
                    questions = a1Topic3TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t04" || (unit.grade == 201 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Opposite Adjectives",
                    description = "10 Soruluk Zıt Sıfatlar Testi (A - E Şıkları)",
                    questions = a1Topic4TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t05" || (unit.grade == 201 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Daily Routines",
                    description = "10 Soruluk Günlük Rutinler Testi (A - E Şıkları)",
                    questions = a1Topic5TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t06" || (unit.grade == 201 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Days, Months and Seasons",
                    description = "10 Soruluk Günler, Aylar ve Mevsimler Testi (A - E Şıkları)",
                    questions = a1Topic6Test1Questions
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Sequences and Patterns",
                    description = "10 Soruluk Sıralama ve Zaman Dizileri Testi (A - E Şıkları)",
                    questions = a1Topic6Test2Questions
                )
            )
        }
        if (unit.id == "cefr_a1_t07" || (unit.grade == 201 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Food and Meals",
                    description = "10 Soruluk Yiyecekler ve Öğünler Testi (A - E Şıkları)",
                    questions = a1Topic7TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t08" || (unit.grade == 201 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Countries and Nationalities",
                    description = "10 Soruluk Ülkeler ve Milliyetler Testi (A - E Şıkları)",
                    questions = a1Topic8TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t09" || (unit.grade == 201 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Shops and Shopping",
                    description = "10 Soruluk Dükkanlar ve Alışveriş Testi (A - E Şıkları)",
                    questions = a1Topic9TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t10" || (unit.grade == 201 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Parts of the Body",
                    description = "10 Soruluk Vücudun Bölümleri Testi (A - E Şıkları)",
                    questions = a1Topic10TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t11" || (unit.grade == 201 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Clothes",
                    description = "10 Soruluk Kıyafetler Testi (A - E Şıkları)",
                    questions = a1Topic11TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t12" || (unit.grade == 201 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: The House: Rooms, Parts, and Things",
                    description = "10 Soruluk Ev, Odalar ve Eşyalar Testi (A - E Şıkları)",
                    questions = a1Topic12TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t13" || (unit.grade == 201 && unit.unitNumber == 13)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Places in a Town",
                    description = "10 Soruluk Şehirdeki Mekanlar Testi (A - E Şıkları)",
                    questions = a1Topic13TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t14" || (unit.grade == 201 && unit.unitNumber == 14)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: At the Restaurant",
                    description = "10 Soruluk Restoranda Yemek ve Hizmet Testi (A - E Şıkları)",
                    questions = a1Topic14TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t15" || (unit.grade == 201 && unit.unitNumber == 15)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Eating and Drinking Utensils",
                    description = "10 Soruluk Sofra ve İçecek Gereçleri Testi (A - E Şıkları)",
                    questions = a1Topic15TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t16" || (unit.grade == 201 && unit.unitNumber == 16)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Movement Verbs",
                    description = "10 Soruluk Hareket ve Eylem Fiilleri Testi (A - E Şıkları)",
                    questions = a1Topic16TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t17" || (unit.grade == 201 && unit.unitNumber == 17)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Time Words",
                    description = "10 Soruluk Zaman İfadeleri Testi (A - E Şıkları)",
                    questions = a1Topic17TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a1_t18" || (unit.grade == 201 && unit.unitNumber == 18)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Basic Phrasal Verbs",
                    description = "10 Soruluk Temel Deyimsel Fiiller Testi (A - E Şıkları)",
                    questions = a1Topic18TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t01" || (unit.grade == 202 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Words with Prepositions",
                    description = "10 Soruluk Edatlı Kelimeler ve Kalıplar Testi (A - D Şıkları)",
                    questions = a2Topic1TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t02" || (unit.grade == 202 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Describing People's Appearance",
                    description = "10 Soruluk Dış Görünüşü Betimleme Testi (A - D Şıkları)",
                    questions = a2Topic2TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t03" || (unit.grade == 202 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Describing People's Personality",
                    description = "10 Soruluk Kişilik ve Karakter Özellikleri Testi (A - D Şıkları)",
                    questions = a2Topic3TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t04" || (unit.grade == 202 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Shops and Shopping",
                    description = "10 Soruluk Alışveriş ve Mağazalar Testi (A - D Şıkları)",
                    questions = a2Topic4TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t05" || (unit.grade == 202 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Clothes",
                    description = "10 Soruluk Giysiler, Aksesuarlar ve Ayakkabılar Testi (A - D Şıkları)",
                    questions = a2Topic5TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t06" || (unit.grade == 202 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Housework",
                    description = "10 Soruluk Ev İşleri ve Temizlik Testi (A - D Şıkları)",
                    questions = a2Topic6TestQuestions
                )
            )
        }
        if (unit.id == "cefr_a2_t07" || (unit.grade == 202 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Town & City Places (Set 1)",
                    description = "10 Soruluk Şehir Mekanları ve Nitelikleri Testi (A - D Şıkları)",
                    questions = a2Topic7TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: City Infrastructure (Set 2)",
                    description = "10 Soruluk Şehir Yaşamı ve Alanları Testi (A - D Şıkları)",
                    questions = a2Topic7TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Towns and Cities Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic7TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t08" || (unit.grade == 202 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Common Phrasal Verbs (Set 1)",
                    description = "10 Soruluk Deyimsel Fiiller Testi (A - D Şıkları)",
                    questions = a2Topic8TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Phrasal Verbs in Context (Set 2)",
                    description = "10 Soruluk Günlük Deyimsel Fiiller Testi (A - D Şıkları)",
                    questions = a2Topic8TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Phrasal Verbs Practice",
                    description = "10 Soruluk Pekiştirme ve Anlam Testi (A - D Şıkları)",
                    questions = a2Topic8TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t09" || (unit.grade == 202 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Weather Conditions (Set 1)",
                    description = "10 Soruluk Hava Durumu ve Olayları Testi (A - D Şıkları)",
                    questions = a2Topic9TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Temperature & Storms (Set 2)",
                    description = "10 Soruluk Sıcaklık ve Fırtınalar Testi (A - D Şıkları)",
                    questions = a2Topic9TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Weather Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic9TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t10" || unit.id == "cefr_a2_t010" || (unit.grade == 202 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Hotel Rooms & Amenities (Set 1)",
                    description = "10 Soruluk Otel Odaları ve Olanaklar Testi (A - D Şıkları)",
                    questions = a2Topic10TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Hotel Services & Procedures (Set 2)",
                    description = "10 Soruluk Otel Hizmetleri ve Giriş-Çıkış Testi (A - D Şıkları)",
                    questions = a2Topic10TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: In a Hotel Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic10TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t11" || unit.id == "cefr_a2_t011" || (unit.grade == 202 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Hobbies and Preferences (Set 1)",
                    description = "10 Soruluk Hobi ve Tercih Kalıpları Testi (A - D Şıkları)",
                    questions = a2Topic11TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Free Time Activities (Set 2)",
                    description = "10 Soruluk Boş Zaman Aktiviteleri Testi (A - D Şıkları)",
                    questions = a2Topic11TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Hobbies Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic11TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t12" || unit.id == "cefr_a2_t012" || (unit.grade == 202 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Speaking Verbs Nuances (Set 1)",
                    description = "10 Soruluk Konuşma ve Seslenme Fiilleri Testi (A - D Şıkları)",
                    questions = a2Topic12TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Verbs in Context (Set 2)",
                    description = "10 Soruluk Cümle İçi Kullanım Testi (A - D Şıkları)",
                    questions = a2Topic12TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Speaking Verbs Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic12TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t13" || unit.id == "cefr_a2_t013" || (unit.grade == 202 && unit.unitNumber == 13)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Directions and Prepositions (Set 1)",
                    description = "10 Soruluk Yol Tarifi ve Konum Edatları Testi (A - D Şıkları)",
                    questions = a2Topic13TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Movement and Turning (Set 2)",
                    description = "10 Soruluk Hareket ve Dönüş Yönergeleri Testi (A - D Şıkları)",
                    questions = a2Topic13TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Giving Directions Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic13TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t14" || unit.id == "cefr_a2_t014" || (unit.grade == 202 && unit.unitNumber == 14)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Holidays Vocabulary (Set 1)",
                    description = "10 Soruluk Seyahat ve Tatil Terimleri Testi (A - D Şıkları)",
                    questions = a2Topic14TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Vacation Activities (Set 2)",
                    description = "10 Soruluk Tatil Aktiviteleri ve Eylemleri Testi (A - D Şıkları)",
                    questions = a2Topic14TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Holiday Sentences Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic14TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t15" || unit.id == "cefr_a2_t015" || (unit.grade == 202 && unit.unitNumber == 15)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Countryside Features (Set 1)",
                    description = "10 Soruluk Kırsal Alan ve Doğa Terimleri Testi (A - D Şıkları)",
                    questions = a2Topic15TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Landscapes & Nature (Set 2)",
                    description = "10 Soruluk Coğrafi Şekiller ve Yaban Hayatı Testi (A - D Şıkları)",
                    questions = a2Topic15TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Countryside Sentences Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic15TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t16" || unit.id == "cefr_a2_t016" || (unit.grade == 202 && unit.unitNumber == 16)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Containers & Packets (Set 1)",
                    description = "10 Soruluk Kaplar ve Ambalajlar Testi (A - D Şıkları)",
                    questions = a2Topic16TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Quantities & Servings (Set 2)",
                    description = "10 Soruluk Porsiyon ve Miktar İfadeleri Testi (A - D Şıkları)",
                    questions = a2Topic16TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Containers Sentences Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic16TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t17" || unit.id == "cefr_a2_t017" || (unit.grade == 202 && unit.unitNumber == 17)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Hardware & Functions (Set 1)",
                    description = "10 Soruluk Donanım ve Cihaz Testi (A - D Şıkları)",
                    questions = a2Topic17TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Web & Digital Actions (Set 2)",
                    description = "10 Soruluk İnternet ve Eylemler Testi (A - D Şıkları)",
                    questions = a2Topic17TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Technology Context Practice",
                    description = "10 Soruluk Bağlam ve Pekiştirme Testi (A - D Şıkları)",
                    questions = a2Topic17TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_a2_t18" || unit.id == "cefr_a2_t018" || (unit.grade == 202 && unit.unitNumber == 18)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Problems & Solutions (Set 1)",
                    description = "10 Soruluk Günlük Sorunlar ve Çözümler Testi (A - D Şıkları)",
                    questions = a2Topic18TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Situations & Feelings (Set 2)",
                    description = "10 Soruluk Durumlar ve Duygular Testi (A - D Şıkları)",
                    questions = a2Topic18TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Context Practice",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = a2Topic18TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t01" || unit.id == "cefr_b1_t1" || (unit.grade == 203 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Morning & Daily Routines (Set 1)",
                    description = "10 Soruluk Sabah ve Gündelik Rutinler Testi (A - D Şıkları)",
                    questions = b1Topic1TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Work, Errands & Nighttime (Set 2)",
                    description = "10 Soruluk İş, Ayak İşleri ve Gece Rutinleri Testi (A - D Şıkları)",
                    questions = b1Topic1TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Daily Routines Practice (Set 3)",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = b1Topic1TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t02" || unit.id == "cefr_b1_t2" || (unit.grade == 203 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Roles & Relationship Terms (Set 1)",
                    description = "10 Soruluk Roller ve İlişki Terimleri Testi (A - D Şıkları)",
                    questions = b1Topic2TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Dating, Romance & Actions (Set 2)",
                    description = "10 Soruluk Flört, Romantizm ve Eylemler Testi (A - D Şıkları)",
                    questions = b1Topic2TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Relationship Scenarios Practice (Set 3)",
                    description = "10 Soruluk Pekiştirme ve Bağlam Testi (A - D Şıkları)",
                    questions = b1Topic2TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t03" || unit.id == "cefr_b1_t3" || (unit.grade == 203 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Academic Actions & Exams (Set 1)",
                    description = "10 Soruluk Akademik Eylemler ve Sınavlar Testi (A - D Şıkları)",
                    questions = b1Topic3TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: School Systems & Degrees (Set 2)",
                    description = "10 Soruluk Okul Sistemleri ve Dereceler Testi (A - D Şıkları)",
                    questions = b1Topic3TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Education Context Practice (Set 3)",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = b1Topic3TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t04" || unit.id == "cefr_b1_t4" || (unit.grade == 203 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Banking & Finance Terms (Set 1)",
                    description = "10 Soruluk Bankacılık ve Finans Terimleri Testi (A - D Şıkları)",
                    questions = b1Topic4TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Spending & Financial Plans (Set 2)",
                    description = "10 Soruluk Harcama ve Bütçe Planları Testi (A - D Şıkları)",
                    questions = b1Topic4TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Money Scenarios Practice (Set 3)",
                    description = "10 Soruluk Pekiştirme ve Günlük Durumlar Testi (A - D Şıkları)",
                    questions = b1Topic4TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t05" || unit.id == "cefr_b1_t5" || (unit.grade == 203 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Employment Terms & Contracts (Set 1)",
                    description = "10 Soruluk İstihdam ve Sözleşme Terimleri Testi (A - D Şıkları)",
                    questions = b1Topic5TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Career Changes & Workplaces (Set 2)",
                    description = "10 Soruluk Kariyer Değişiklikleri ve İş Yerleri Testi (A - D Şıkları)",
                    questions = b1Topic5TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Workplace Practice & Scenarios (Set 3)",
                    description = "10 Soruluk Pekiştirme ve İş Hayatı Testi (A - D Şıkları)",
                    questions = b1Topic5TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t06" || unit.id == "cefr_b1_t6" || (unit.grade == 203 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Seafood, Meat & Cooking Methods (Set 1)",
                    description = "10 Soruluk Deniz Ürünleri, Et ve Pişirme Testi (A - D Şıkları)",
                    questions = b1Topic6TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Fruits, Veggies & Diet Terms (Set 2)",
                    description = "10 Soruluk Meyve, Sebze ve Diyet Kalıpları Testi (A - D Şıkları)",
                    questions = b1Topic6TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Food Context & Preferences (Set 3)",
                    description = "10 Soruluk Pekiştirme ve Cümle Testi (A - D Şıkları)",
                    questions = b1Topic6TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t07" || unit.id == "cefr_b1_t7" || (unit.grade == 203 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Accommodation Types & Amenities (Set 1)",
                    description = "10 Soruluk Konaklama Türleri ve Temel Nitelikler Testi (A - D Şıkları)",
                    questions = b1Topic7TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Hotel Services, Cleanliness & Value (Set 2)",
                    description = "10 Soruluk Hizmet, Temizlik ve Fiyatlandırma Testi (A - D Şıkları)",
                    questions = b1Topic7TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Hotel Reviews & Practical Context (Set 3)",
                    description = "10 Soruluk Otel İncelemeleri ve Pekiştirme Testi (A - D Şıkları)",
                    questions = b1Topic7TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t08" || unit.id == "cefr_b1_t8" || (unit.grade == 203 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Public Transit, Road & Rail (Set 1)",
                    description = "10 Soruluk Taşıtlar ve Yol Terimleri Testi (A - D Şıkları)",
                    questions = b1Topic8TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Commuting, Boarding & Travel Verbs (Set 2)",
                    description = "10 Soruluk Seyahat Fiilleri ve Kalıpları Testi (A - D Şıkları)",
                    questions = b1Topic8TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Traffic Scenarios & Practical Situations (Set 3)",
                    description = "10 Soruluk Trafik ve Ulaşım Pekiştirme Testi (A - D Şıkları)",
                    questions = b1Topic8TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t09" || unit.id == "cefr_b1_t9" || (unit.grade == 203 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: House Rooms & Functional Spaces (Set 1)",
                    description = "10 Soruluk Evin Bölümleri ve Alanları Testi (A - D Şıkları)",
                    questions = b1Topic9TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: House Features, Condition & Renovation (Set 2)",
                    description = "10 Soruluk Ev Durumu, Özellikleri ve Tadilat Testi (A - D Şıkları)",
                    questions = b1Topic9TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Home Improvement & Practical Living (Set 3)",
                    description = "10 Soruluk Ev Bakımı ve Pratik Yaşam Testi (A - D Şıkları)",
                    questions = b1Topic9TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t10" || (unit.grade == 203 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Going Out, Socialising & Fitness (Set 1)",
                    description = "10 Soruluk Sosyalleşme, Spor ve Hobiler Testi (A - D Şıkları)",
                    questions = b1Topic10TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Leisure Outings, Arts & Digital Fun (Set 2)",
                    description = "10 Soruluk Sanat, Kültür ve Eğlence Testi (A - D Şıkları)",
                    questions = b1Topic10TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Free Time Colloquial Phrases (Set 3)",
                    description = "10 Soruluk Boş Zaman Kalıpları ve Pekiştirme Testi (A - D Şıkları)",
                    questions = b1Topic10TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t11" || (unit.grade == 203 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: People, Venues & Action Verbs (Set 1)",
                    description = "10 Soruluk Spor Kişileri, Tesisler ve Fiiller Testi (A - D Şıkları)",
                    questions = b1Topic11TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Officials, Grounds, Records & Rules (Set 2)",
                    description = "10 Soruluk Hakemler, Pistler, Sahalar ve Rekorlar Testi (A - D Şıkları)",
                    questions = b1Topic11TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Comprehensive Sports Mastery (Set 3)",
                    description = "10 Soruluk Kapsamlı Spor Dünyası ve Hareket Fiilleri Testi (A - D Şıkları)",
                    questions = b1Topic11TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t12" || (unit.grade == 203 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Body Parts, Joints & Anatomy (Set 1)",
                    description = "10 Soruluk Vücut Bölümleri ve Organlar Testi (A - D Şıkları)",
                    questions = b1Topic12TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Bodily Actions, Senses & Sounds (Set 2)",
                    description = "10 Soruluk Bedensel Hareketler ve Eylemler Testi (A - D Şıkları)",
                    questions = b1Topic12TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Body Idioms & Daily Reactions (Set 3)",
                    description = "10 Soruluk Bağlamsal Vücut Eylemleri Testi (A - D Şıkları)",
                    questions = b1Topic12TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t13" || (unit.grade == 203 && unit.unitNumber == 13)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Print, Broadcast & Media Roles (Set 1)",
                    description = "10 Soruluk Basılı Medya, Yayınlar ve Roller Testi (A - D Şıkları)",
                    questions = b1Topic13TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Press Channels, Headlines & Audience (Set 2)",
                    description = "10 Soruluk Basın, Kanallar, Manşetler ve Kitle Testi (A - D Şıkları)",
                    questions = b1Topic13TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Media Terminology & Contextual Usage (Set 3)",
                    description = "10 Soruluk Kapsamlı Medya ve Haber Dünyası Testi (A - D Şıkları)",
                    questions = b1Topic13TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t14" || (unit.grade == 203 && unit.unitNumber == 14)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Animals, Body Anatomy & Habits (Set 1)",
                    description = "10 Soruluk Hayvanlar ve Vücut Bölümleri Testi (A - D Şıkları)",
                    questions = b1Topic14TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Sounds, Features & Animal Instincts (Set 2)",
                    description = "10 Soruluk Hayvan Sesleri ve Karakteristik Özellikler Testi (A - D Şıkları)",
                    questions = b1Topic14TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Animal Traits & Mastery (Set 3)",
                    description = "10 Soruluk Kapsamlı Hayvanlar Dünyası ve Sesler Testi (A - D Şıkları)",
                    questions = b1Topic14TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t15" || (unit.grade == 203 && unit.unitNumber == 15)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Movie Genres & Cinematic Styles (Set 1)",
                    description = "10 Soruluk Film Türleri ve Sinematik Tarzlar Testi (A - D Şıkları)",
                    questions = b1Topic15TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Television Shows & Broadcast Formats (Set 2)",
                    description = "10 Soruluk Televizyon Şovları ve Yayın Formatları Testi (A - D Şıkları)",
                    questions = b1Topic15TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Comprehensive Entertainment & Screen Media (Set 3)",
                    description = "10 Soruluk Kapsamlı Ekran ve Eğlence Medyası Testi (A - D Şıkları)",
                    questions = b1Topic15TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t16" || (unit.grade == 203 && unit.unitNumber == 16)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Devices, Network & Call Systems (Set 1)",
                    description = "10 Soruluk Cihazlar, Şebeke ve Sistemler Testi (A - D Şıkları)",
                    questions = b1Topic16TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Call Handling, Idioms & Verbs (Set 2)",
                    description = "10 Soruluk Arama İfadeleri ve Telefon Kalıpları Testi (A - D Şıkları)",
                    questions = b1Topic16TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Real-World Phone Situations & Phrasal Verbs (Set 3)",
                    description = "10 Soruluk Günlük Telefon İletişimi ve Deyimsel Fiiller Testi (A - D Şıkları)",
                    questions = b1Topic16TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t17" || (unit.grade == 203 && unit.unitNumber == 17)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Age Brackets & Developmental Stages (Set 1)",
                    description = "10 Soruluk Yaş Grupları ve Gelişim Evreleri Testi (A - D Şıkları)",
                    questions = b1Topic17TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Life Periods, Careers & Maturity (Set 2)",
                    description = "10 Soruluk Hayat Evreleri, Kariyer ve Olgunluk Testi (A - D Şıkları)",
                    questions = b1Topic17TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Lifespan Contexts & Milestones (Set 3)",
                    description = "10 Soruluk Yaşam Süresi ve Dönüm Noktaları Testi (A - D Şıkları)",
                    questions = b1Topic17TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1_t18" || (unit.grade == 203 && unit.unitNumber == 18)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Pollution Types, Waste & Environmental Hazards (Set 1)",
                    description = "10 Soruluk Kirlilik Türleri ve Çevresel Hasarlar Testi (A - D Şıkları)",
                    questions = b1Topic18TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Green Solutions, Recycling & Renewable Energy (Set 2)",
                    description = "10 Soruluk Çevre Koruma Çözümleri ve Sürdürülebilirlik Testi (A - D Şıkları)",
                    questions = b1Topic18TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Conservation Actions & Clean Future (Set 3)",
                    description = "10 Soruluk Kapsamlı Doğa Koruma ve Ekolojik Terimler Testi (A - D Şıkları)",
                    questions = b1Topic18TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t01" || (unit.grade == 204 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Severe Weather, Cyclones & Disasters (Set 1)",
                    description = "10 Soruluk Şiddetli Hava Olayları ve Doğal Felaketler Testi (A - D Şıkları)",
                    questions = b1pTopic1TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Atmospheric Systems, Moisture & Earthquakes (Set 2)",
                    description = "10 Soruluk Atmosferik Olaylar, Nem ve Depremler Testi (A - D Şıkları)",
                    questions = b1pTopic1TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Idiomatic Climate Expressions & Real-World Weather (Set 3)",
                    description = "10 Soruluk Günlük Hava Durumu ve İklim İfadeleri Testi (A - D Şıkları)",
                    questions = b1pTopic1TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t02" || (unit.grade == 204 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Illnesses, Symptoms & Physical Injuries (Set 1)",
                    description = "10 Soruluk Hastalıklar, Belirtiler ve Fiziksel Yaralanmalar Testi (A - D Şıkları)",
                    questions = b1pTopic2TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Medical Actions, Surgery & Pharmaceuticals (Set 2)",
                    description = "10 Soruluk Tıbbi Eylemler, Ameliyat ve İlaç Tedavileri Testi (A - D Şıkları)",
                    questions = b1pTopic2TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Real-World Clinical Scenarios & Recovery (Set 3)",
                    description = "10 Soruluk Klinik Durumlar, Tanı ve İyileşme Testi (A - D Şıkları)",
                    questions = b1pTopic2TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t03" || (unit.grade == 204 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Airport Facilities & Departure Procedures (Set 1)",
                    description = "10 Soruluk Havalimanı Tesisleri ve Uçuş İşlemleri Testi (A - D Şıkları)",
                    questions = b1pTopic3TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Onboard Safety, Aircraft Amenities & Regulations (Set 2)",
                    description = "10 Soruluk Uçak İçi Güvenlik, Donanım ve Kurallar Testi (A - D Şıkları)",
                    questions = b1pTopic3TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Flight Scenarios & Travel Experiences (Set 3)",
                    description = "10 Soruluk Seyahat Deneyimleri ve Havalimanı Durumları Testi (A - D Şıkları)",
                    questions = b1pTopic3TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t04" || (unit.grade == 204 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Criminal Procedures & Forensic Evidence (Set 1)",
                    description = "10 Soruluk Ceza Muhakemesi ve Adli Deliller Testi (A - D Şıkları)",
                    questions = b1pTopic4TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Judicial Actors, Rights & Court Determinations (Set 2)",
                    description = "10 Soruluk Yargı Mensupları, Haklar ve Mahkeme Kararları Testi (A - D Şıkları)",
                    questions = b1pTopic4TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Legal Cases & Courtroom Testimonies (Set 3)",
                    description = "10 Soruluk Duruşma Olayları ve Ceza Hukuku Uygulamaları Testi (A - D Şıkları)",
                    questions = b1pTopic4TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t05" || (unit.grade == 204 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Violent & Property Crimes and Perpetrators (Set 1)",
                    description = "10 Soruluk Şiddet, Hırsızlık ve Mala Karşı Suçlar Testi (A - D Şıkları)",
                    questions = b1pTopic5TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Financial, Cyber & Organized Transgressions (Set 2)",
                    description = "10 Soruluk Mali, Siber ve Organize Suçlar Testi (A - D Şıkları)",
                    questions = b1pTopic5TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Criminology Scenarios & Offender Identification (Set 3)",
                    description = "10 Soruluk Gerçek Olaylar ve Suçlu Teşhisi Testi (A - D Şıkları)",
                    questions = b1pTopic5TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t06" || (unit.grade == 204 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Patterns, Fabrics & Dressing Habits (Set 1)",
                    description = "10 Soruluk Kumaşlar, Desenler ve Giyim Terimleri Testi (A - D Şıkları)",
                    questions = b1pTopic6TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Garment Actions, Care & Fit Descriptions (Set 2)",
                    description = "10 Soruluk Kıyafet Fiilleri, Bakım ve Kalıp Testi (A - D Şıkları)",
                    questions = b1pTopic6TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Wardrobe & Styling Scenarios (Set 3)",
                    description = "10 Soruluk Günlük Gardırop ve Kombin Durumları Testi (A - D Şıkları)",
                    questions = b1pTopic6TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t07" || (unit.grade == 204 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Servers, Infrastructure & Digital Concepts (Set 1)",
                    description = "10 Soruluk Sunucu, Altyapı ve Temel Bilişim Kavramları Testi (A - D Şıkları)",
                    questions = b1pTopic7TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Providers, Security & Digital Actions (Set 2)",
                    description = "10 Soruluk İnternet Sağlayıcıları, Güvenlik ve Dijital Eylemler Testi (A - D Şıkları)",
                    questions = b1pTopic7TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Devices, Connectivity & Real-World Tech (Set 3)",
                    description = "10 Soruluk Akıllı Cihazlar, Bağlantı ve Günlük Teknoloji Testi (A - D Şıkları)",
                    questions = b1pTopic7TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t08" || (unit.grade == 204 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Traits, Wisdom & Social Habits (Set 1)",
                    description = "10 Soruluk Temel Karakter Özellikleri ve Sosyal Tutumlar Testi (A - D Şıkları)",
                    questions = b1pTopic8TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Temperament, Resoluteness & Negative Attitudes (Set 2)",
                    description = "10 Soruluk Mizaç, Kararlılık ve Olumsuz Davranışlar Testi (A - D Şıkları)",
                    questions = b1pTopic8TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Real-World Behavior Scenarios (Set 3)",
                    description = "10 Soruluk Gerçek Yaşam Davranış ve Kişilik Durumları Testi (A - D Şıkları)",
                    questions = b1pTopic8TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t09" || (unit.grade == 204 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Financial Terminology, Shares & Margins (Set 1)",
                    description = "10 Soruluk Finans, Hisse Senetleri ve Kâr Marjları Testi (A - D Şıkları)",
                    questions = b1pTopic9TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Corporate Entities, Deals & Labor Actions (Set 2)",
                    description = "10 Soruluk Şirket Yapıları, Anlaşmalar ve İstihdam Testi (A - D Şıkları)",
                    questions = b1pTopic9TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Commercial Operations & Strategic Scenarios (Set 3)",
                    description = "10 Soruluk Ticari Operasyonlar ve Stratejik Durumlar Testi (A - D Şıkları)",
                    questions = b1pTopic9TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t10" || (unit.grade == 204 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Residential Types, Property Actors & Maintenance (Set 1)",
                    description = "10 Soruluk Konut Çeşitleri, Emlak Rolleri ve Bakım Sorunları Testi (A - D Şıkları)",
                    questions = b1pTopic10TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Housing Economics, Tenancy & Environmental Factors (Set 2)",
                    description = "10 Soruluk Konut Ekonomisi, Kiracılık ve Çevresel Faktörler Testi (A - D Şıkları)",
                    questions = b1pTopic10TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Property Transactions & Living Experiences (Set 3)",
                    description = "10 Soruluk Günlük Emlak İşlemleri ve Yaşam Deneyimleri Testi (A - D Şıkları)",
                    questions = b1pTopic10TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t11" || (unit.grade == 204 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Fears, Phobias & Somatic Reactions (Set 1)",
                    description = "10 Soruluk Temel Korkular, Fobiler ve Bedensel Tepkiler Testi (A - D Şıkları)",
                    questions = b1pTopic11TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Anticipatory Dread, Behavioral Panic & Idioms (Set 2)",
                    description = "10 Soruluk Beklenti Korkusu, Panik ve Korku Deyimleri Testi (A - D Şıkları)",
                    questions = b1pTopic11TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts, Phobia Coping & Experiences (Set 3)",
                    description = "10 Soruluk Gerçek Yaşam Korku Senaryoları ve Başa Çıkma Testi (A - D Şıkları)",
                    questions = b1pTopic11TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t12" || (unit.grade == 204 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Animal Classification, Roles & Sanctuary Care (Set 1)",
                    description = "10 Soruluk Hayvan Sınıfları, Roller ve Koruma Alanları Testi (A - D Şıkları)",
                    questions = b1pTopic12TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Ecological Threats, Habitats & Wildlife Verbs (Set 2)",
                    description = "10 Soruluk Ekolojik Tehditler, Yaşam Alanları ve Fiiller Testi (A - D Şıkları)",
                    questions = b1pTopic12TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Species Vulnerability, Captivity & Real Scenarios (Set 3)",
                    description = "10 Soruluk Türlerin Durumu, Esaret ve Gerçek Yaşam Senaryoları Testi (A - D Şıkları)",
                    questions = b1pTopic12TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t13" || (unit.grade == 204 && unit.unitNumber == 13)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Book Ratings, Plot Twists & Reading Traits (Set 1)",
                    description = "10 Soruluk Kitap Özellikleri, Olay Örgüsü ve Okur Tipleri Testi (A - D Şıkları)",
                    questions = b1pTopic13TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Literary Structure, Tone & Narrative Dynamics (Set 2)",
                    description = "10 Soruluk Edebi Yapı, Ton ve Anlatı Gelişimi Testi (A - D Şıkları)",
                    questions = b1pTopic13TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Book Reviews & Reading Experiences (Set 3)",
                    description = "10 Soruluk Kitap İncelemeleri ve Okuma Deneyimleri Testi (A - D Şıkları)",
                    questions = b1pTopic13TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t14" || (unit.grade == 204 && unit.unitNumber == 14)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Word Pairs, Dualities & Daily Life (Set 1)",
                    description = "10 Soruluk Temel İkilemeler, Zıtlıklar ve Günlük Yaşam Testi (A - D Şıkları)",
                    questions = b1pTopic14TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Adversity, Methods, Decisions & Idioms (Set 2)",
                    description = "10 Soruluk Zorluklar, Yöntemler, Kararlar ve Deyimler Testi (A - D Şıkları)",
                    questions = b1pTopic14TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts, Relationships & Generalizations (Set 3)",
                    description = "10 Soruluk Günlük Diyaloglar, İlişkiler ve Genel Değerlendirmeler Testi (A - D Şıkları)",
                    questions = b1pTopic14TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t15" || (unit.grade == 204 && unit.unitNumber == 15)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Travel Formats, Destinations & Sea/Air Journeys (Set 1)",
                    description = "10 Soruluk Seyahat Türleri, Varış Noktaları ve Yolculuklar Testi (A - D Şıkları)",
                    questions = b1pTopic15TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Excursions, Routes, Retreats & Travel Verbs (Set 2)",
                    description = "10 Soruluk Geziler, Rotalar, Dinlenme Kaçamakları ve Seyahat Kavramları Testi (A - D Şıkları)",
                    questions = b1pTopic15TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Travel Scenarios & City/Wilderness Itineraries (Set 3)",
                    description = "10 Soruluk Günlük Seyahat Durumları ve Gezi Senaryoları Testi (A - D Şıkları)",
                    questions = b1pTopic15TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t16" || (unit.grade == 204 && unit.unitNumber == 16)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Electrical, Plumbing & Mechanical Hazards (Set 1)",
                    description = "10 Soruluk Elektrik, Tesisat ve Mekanik Arızalar Testi (A - D Şıkları)",
                    questions = b1pTopic16TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Lockouts, Stains, Spills & Muscle Injuries (Set 2)",
                    description = "10 Soruluk Kapıda Kalma, Lekeler ve Fiziksel Sakatlıklar Testi (A - D Şıkları)",
                    questions = b1pTopic16TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts & Everyday Mishaps (Set 3)",
                    description = "10 Soruluk Günlük Hayattaki Aksilikler ve Deneyimler Testi (A - D Şıkları)",
                    questions = b1pTopic16TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t17" || (unit.grade == 204 && unit.unitNumber == 17)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Feeds, Tags, Requests, DMs & Going Viral (Set 1)",
                    description = "10 Soruluk Akış, Etiketleme, Arkadaşlık İstekleri ve Özel Mesajlar Testi (A - D Şıkları)",
                    questions = b1pTopic17TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Stories, Unfollowing, Swiping & Flagging Content (Set 2)",
                    description = "10 Soruluk Hikâyeler, Takipten Çıkma, Sağa/Sola Kaydırma ve Şikâyet Testi (A - D Şıkları)",
                    questions = b1pTopic17TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Social Media Dialogues & Digital Interactions (Set 3)",
                    description = "10 Soruluk Sosyal Medya Diyalogları ve Günlük Dijital İletişim Testi (A - D Şıkları)",
                    questions = b1pTopic17TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b1p_t18" || (unit.grade == 204 && unit.unitNumber == 18)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Phrasal Verbs - Strategy, Reactions & Recovery (Set 1)",
                    description = "10 Soruluk Temel Deyimsel Fiiller Testi (A - D Şıkları)",
                    questions = b1pTopic18TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Advanced Contexts - Compensation, Outshining & Analysis (Set 2)",
                    description = "10 Soruluk İleri Düzey Deyimsel Fiil Kullanımları Testi (A - D Şıkları)",
                    questions = b1pTopic18TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Everyday Scenarios & Authentic Idiomatic Usage (Set 3)",
                    description = "10 Soruluk Günlük Konuşma ve Karşılaştırmalı Kullanım Testi (A - D Şıkları)",
                    questions = b1pTopic18TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t01" || (unit.grade == 205 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Attraction, Romance, Dating & Infidelity (Set 1)",
                    description = "10 Soruluk Romantik İlgi, Çıkma ve Sadakat Testi (A - D Şıkları)",
                    questions = b2Topic1TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Breakups, Reconciliation, Admiration & Shared Bonds (Set 2)",
                    description = "10 Soruluk Ayrılık, Barışma, Saygı ve Ortak Yönler Testi (A - D Şıkları)",
                    questions = b2Topic1TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts, Idiomatic Mastery & Conflict Resolution (Set 3)",
                    description = "10 Soruluk Günlük Diyaloglar ve İleri Düzey Deyimsel Kullanım Testi (A - D Şıkları)",
                    questions = b2Topic1TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t02" || (unit.grade == 205 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Emotional Spectrum & Core Psychological States (Set 1)",
                    description = "10 Soruluk Duygusal Yelpaze ve Temel Psikolojik Durumlar Testi (A - D Şıkları)",
                    questions = b2Topic2TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Complex, Intense & Neutral Reactions (Set 2)",
                    description = "10 Soruluk Karmaşık, Yoğun ve Nötr Tepkiler Testi (A - D Şıkları)",
                    questions = b2Topic2TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Dialogues & Authentic Real-Life Scenarios (Set 3)",
                    description = "10 Soruluk Bağlamsal Diyaloglar ve Gerçek Yaşam Senaryoları Testi (A - D Şıkları)",
                    questions = b2Topic2TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t03" || (unit.grade == 205 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Television, Radio & Press Terminology (Set 1)",
                    description = "10 Soruluk Televizyon, Radyo ve Basın Terimleri Testi (A - D Şıkları)",
                    questions = b2Topic3TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Journalism Standards, Formats & Metrics (Set 2)",
                    description = "10 Soruluk Gazetecilik Standartları, Formatlar ve Ölçümler Testi (A - D Şıkları)",
                    questions = b2Topic3TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts & Authentic Media Scenarios (Set 3)",
                    description = "10 Soruluk Gerçek Medya Senaryoları ve Pratik Kullanım Testi (A - D Şıkları)",
                    questions = b2Topic3TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t04" || (unit.grade == 205 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Conflict Resolution, Treaties & Humanitarian Aid (Set 1)",
                    description = "10 Soruluk Çatışma Çözümü, Barış Antlaşmaları ve İnsani Yardım Testi (A - D Şıkları)",
                    questions = b2Topic4TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Military Tactical Operations, Combat & Retreat (Set 2)",
                    description = "10 Soruluk Askerî Taktik Operasyonlar, Çatışma ve Geri Çekilme Testi (A - D Şıkları)",
                    questions = b2Topic4TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Historical Events & Applied Defense Scenarios (Set 3)",
                    description = "10 Soruluk Tarihsel Olaylar ve Uygulamalı Savunma Senaryoları Testi (A - D Şıkları)",
                    questions = b2Topic4TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t05" || (unit.grade == 205 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Sights, Attractions & Exploration (Set 1)",
                    description = "10 Soruluk Turistik Yerler ve Keşif Terimleri Testi (A - D Şıkları)",
                    questions = b2Topic5TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Travel Descriptors, Relaxation & Local Culture (Set 2)",
                    description = "10 Soruluk Seyahat Sıfatları ve Dinlenme Terimleri Testi (A - D Şıkları)",
                    questions = b2Topic5TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Travel Dialogues & Real-World Scenarios (Set 3)",
                    description = "10 Soruluk Gerçek Seyahat Senaryoları ve Pratik Kullanım Testi (A - D Şıkları)",
                    questions = b2Topic5TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t06" || (unit.grade == 205 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Environmental Crisis, Emissions & Ecological Footprint (Set 1)",
                    description = "10 Soruluk Çevre Krizi, Emisyonlar ve Ekolojik Ayak İzi Testi (A - D Şıkları)",
                    questions = b2Topic6TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Green Energy, Conservation & Sustainable Practices (Set 2)",
                    description = "10 Soruluk Yeşil Enerji, Koruma ve Sürdürülebilir Uygulamalar Testi (A - D Şıkları)",
                    questions = b2Topic6TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Environmental Action & Real-World Solutions (Set 3)",
                    description = "10 Soruluk Pratik Çevre Eylemleri ve Gerçek Yaşam Çözümleri Testi (A - D Şıkları)",
                    questions = b2Topic6TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t07" || (unit.grade == 205 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Banking, Funding, Mortgages & Insolvency (Set 1)",
                    description = "10 Soruluk Bankacılık, Hibeler, Krediler ve İflas Testi (A - D Şıkları)",
                    questions = b2Topic7TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Living Standards, Investments & Financial Idioms (Set 2)",
                    description = "10 Soruluk Yaşam Standartları, Yatırım ve Finans Deyimleri Testi (A - D Şıkları)",
                    questions = b2Topic7TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Financial Scenarios & Everyday Budgeting (Set 3)",
                    description = "10 Soruluk Pratik Finans Senaryoları ve Günlük Bütçe Testi (A - D Şıkları)",
                    questions = b2Topic7TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t08" || (unit.grade == 205 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Traffic Infrastructure, Speed & Road Safety (Set 1)",
                    description = "10 Soruluk Yol Altyapısı, Hız Kuralları ve Güvenlik Testi (A - D Şıkları)",
                    questions = b2Topic8TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Driving Maneuvers, Intersections & Controls (Set 2)",
                    description = "10 Soruluk Sürüş Manevraları, Kavşaklar ve Araç Kontrolleri Testi (A - D Şıkları)",
                    questions = b2Topic8TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Highway Situations & Road Law Scenarios (Set 3)",
                    description = "10 Soruluk Pratik Otoyol Durumları ve Trafik Hukuku Testi (A - D Şıkları)",
                    questions = b2Topic8TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t09" || (unit.grade == 205 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Healthcare, Pathologies & Clinical States (Set 1)",
                    description = "10 Soruluk Sağlık Hizmetleri, Hastalıklar ve Klinik Durumlar Testi (A - D Şıkları)",
                    questions = b2Topic9TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Wellness, Medical Practices & Recovery Idioms (Set 2)",
                    description = "10 Soruluk Yaşam Kalitesi, Tıbbi Uygulamalar ve İyileşme Deyimleri Testi (A - D Şıkları)",
                    questions = b2Topic9TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Health Dialogues & Clinical Scenarios (Set 3)",
                    description = "10 Soruluk Gerçek Sağlık Senaryoları ve Pratik Kullanım Testi (A - D Şıkları)",
                    questions = b2Topic9TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t10" || (unit.grade == 205 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Workplace Terminology, Rights & Employment Conditions (Set 1)",
                    description = "10 Soruluk İş Terminolojisi, Haklar ve Çalışma Koşulları Testi (A - D Şıkları)",
                    questions = b2Topic10TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Career Transitions, Routines & Professional Roles (Set 2)",
                    description = "10 Soruluk Kariyer Geçişleri, Rutinler ve Mesleki Roller Testi (A - D Şıkları)",
                    questions = b2Topic10TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Authentic Workplace Scenarios & Employment Decisions (Set 3)",
                    description = "10 Soruluk Gerçek İş Senaryoları ve İstihdam Kararları Testi (A - D Şıkları)",
                    questions = b2Topic10TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t11" || (unit.grade == 205 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Academic Roles, Higher Education & Qualifications (Set 1)",
                    description = "10 Soruluk Akademik Roller, Yükseköğrenim ve Diplomalar Testi (A - D Şıkları)",
                    questions = b2Topic11TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Study Habits, Degree Levels & University Coursework (Set 2)",
                    description = "10 Soruluk Çalışma Alışkanlıkları, Dereceler ve Müfredat Testi (A - D Şıkları)",
                    questions = b2Topic11TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: University Life Scenarios & Educational Pathways (Set 3)",
                    description = "10 Soruluk Üniversite Yaşamı ve Eğitim Senaryoları Testi (A - D Şıkları)",
                    questions = b2Topic11TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t12" || (unit.grade == 205 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Ambitions, Resilience & Psychological Drives (Set 1)",
                    description = "10 Soruluk Hedefler, Yılmazlık ve İtici Güçler Testi (A - D Şıkları)",
                    questions = b2Topic12TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Overcoming Hurdles & Striving for Excellence (Set 2)",
                    description = "10 Soruluk Engelleri Aşma ve Mükemmellik Arayışı Testi (A - D Şıkları)",
                    questions = b2Topic12TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Life Challenges & Triumphs (Set 3)",
                    description = "10 Soruluk Yaşam Zorlukları ve Başarı Hikayeleri Testi (A - D Şıkları)",
                    questions = b2Topic12TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t13" || (unit.grade == 205 && unit.unitNumber == 13)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Food Textures, Spoilage & Sensory Characteristics (Set 1)",
                    description = "10 Soruluk Gıda Nitelikleri, Bozulma ve Duyusal Özellikler Testi (A - D Şıkları)",
                    questions = b2Topic13TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Culinary Techniques, Food Categories & Preservation (Set 2)",
                    description = "10 Soruluk Pişirme Teknikleri, Ürün Grupları ve Saklama Yöntemleri Testi (A - D Şıkları)",
                    questions = b2Topic13TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Kitchen Scenarios & Cooking Practice (Set 3)",
                    description = "10 Soruluk Mutfak Senaryoları ve Pratik Pişirme Testi (A - D Şıkları)",
                    questions = b2Topic13TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t14" || (unit.grade == 205 && unit.unitNumber == 14)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Human Voice Nuances & Vocal Expressions (Set 1)",
                    description = "10 Soruluk İnsan Sesi, İfadeler ve Vokal Tepkiler Testi (A - D Şıkları)",
                    questions = b2Topic14TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Emotional Vocalizations & Environmental Acoustic Textures (Set 2)",
                    description = "10 Soruluk Duygusal Sesler ve Çevre Akustiği Testi (A - D Şıkları)",
                    questions = b2Topic14TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Acoustic & Vocal Contexts (Set 3)",
                    description = "10 Soruluk Pratik Akustik ve Günlük Ses Senaryoları Testi (A - D Şıkları)",
                    questions = b2Topic14TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t15" || (unit.grade == 205 && unit.unitNumber == 15)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Parties, Gatherings & Celebratory Customs (Set 1)",
                    description = "10 Soruluk Partiler, Kutlamalar ve Sosyal Gelenekler Testi (A - D Şıkları)",
                    questions = b2Topic15TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Nightlife Activities, Etiquette & Social Traits (Set 2)",
                    description = "10 Soruluk Gece Hayatı, Sosyal Görgü ve Kişilik Tipleri Testi (A - D Şıkları)",
                    questions = b2Topic15TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Socializing Scenarios & Dynamic Situations (Set 3)",
                    description = "10 Soruluk Pratik Sosyalleşme Senaryoları ve Sosyal Durumlar Testi (A - D Şıkları)",
                    questions = b2Topic15TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t16" || (unit.grade == 205 && unit.unitNumber == 16)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Film Production, Box Office & Critical Terminology (Set 1)",
                    description = "10 Soruluk Film Yapımı, Gişe ve Eleştiri Terimleri Testi (A - D Şıkları)",
                    questions = b2Topic16TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Cinema Formats, Set Concepts & Movie Elements (Set 2)",
                    description = "10 Soruluk Sinema Formatları, Set Kavramları ve Film Unsurları Testi (A - D Şıkları)",
                    questions = b2Topic16TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Cinematic Discussion & Script Analysis (Set 3)",
                    description = "10 Soruluk Pratik Sinema Sohbetleri ve Senaryo Analizi Testi (A - D Şıkları)",
                    questions = b2Topic16TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t17" || (unit.grade == 205 && unit.unitNumber == 17)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Storage Optimization, Cloud & System Operations (Set 1)",
                    description = "10 Soruluk Depolama Optimizasyonu, Bulut ve Sistem İşlemleri Testi (A - D Şıkları)",
                    questions = b2Topic17TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Device Health, Hardware & Troubleshooting (Set 2)",
                    description = "10 Soruluk Cihaz Sağlığı, Donanım ve Sorun Giderme Testi (A - D Şıkları)",
                    questions = b2Topic17TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Technical Diagnostics & Maintenance (Set 3)",
                    description = "10 Soruluk Pratik Teknik Teşhis ve Cihaz Bakımı Testi (A - D Şıkları)",
                    questions = b2Topic17TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t18" || (unit.grade == 205 && unit.unitNumber == 18)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Phrasal Verbs & Action Dynamics (Set 1)",
                    description = "10 Soruluk Temel Deyimsel Fiiller ve Eylem Dinamikleri Testi (A - D Şıkları)",
                    questions = b2Topic18TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Contextual Meanings & Daily Communication (Set 2)",
                    description = "10 Soruluk Bağlamsal Anlamlar ve Günlük İletişim Testi (A - D Şıkları)",
                    questions = b2Topic18TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Situational Usage & Idiomatic Expressions (Set 3)",
                    description = "10 Soruluk Durumsal Kullanım ve İleri Düzey İfadeler Testi (A - D Şıkları)",
                    questions = b2Topic18TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_b2_t19" || (unit.grade == 205 && unit.unitNumber == 19)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Communication, Emotions & Disclosure (Set 1)",
                    description = "10 Soruluk İletişim, Duygular ve Bilgi Açıklama Testi (A - D Şıkları)",
                    questions = b2Topic19TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Behavioral Attitudes, Reactions & Endurance (Set 2)",
                    description = "10 Soruluk Davranışsal Tutumlar, Tepkiler ve Dayanıklılık Testi (A - D Şıkları)",
                    questions = b2Topic19TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts & Idiomatic Mastery (Set 3)",
                    description = "10 Soruluk Pratik Bağlamlar ve Deyimsel Yetkinlik Testi (A - D Şıkları)",
                    questions = b2Topic19TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t01" || unit.id == "cefr_c1_t1" || (unit.grade == 206 && unit.unitNumber == 1)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Spontaneous Reactions, Joy & Embarrassment (Set 1)",
                    description = "10 Soruluk Ani Tepkiler, Sevinç ve Mahcubiyet Testi (A - D Şıkları)",
                    questions = c1Topic1TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Frustration, Grief, Anxiety & Surprise (Set 2)",
                    description = "10 Soruluk Öfke, Keder, Kaygı ve Şaşkınlık Testi (A - D Şıkları)",
                    questions = c1Topic1TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Situational Emotional Nuances & Idioms (Set 3)",
                    description = "10 Soruluk Durumsal Duygusal İfadeler ve Deyimler Testi (A - D Şıkları)",
                    questions = c1Topic1TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t02" || unit.id == "cefr_c1_t2" || (unit.grade == 206 && unit.unitNumber == 2)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Tired, Clumsy & Relaxed Gaits (Set 1)",
                    description = "10 Soruluk Yorgun, Dengesiz ve Aheste Yürüyüş Biçimleri Testi (A - D Şıkları)",
                    questions = c1Topic2TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Confident Strides, Thrusts & Animal Movements (Set 2)",
                    description = "10 Soruluk Kararlı Adımlar, Hamleler ve Hareket Biçimleri Testi (A - D Şıkları)",
                    questions = c1Topic2TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts & Movement Analysis (Set 3)",
                    description = "10 Soruluk Pratik Bağlamlar ve Yürüyüş Analizi Testi (A - D Şıkları)",
                    questions = c1Topic2TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t03" || unit.id == "cefr_c1_t3" || (unit.grade == 206 && unit.unitNumber == 3)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Approximations & Formal Scales (Set 1)",
                    description = "10 Soruluk Yaklaşık İfadeler ve Resmî Ölçekler Testi (A - D Şıkları)",
                    questions = c1Topic3TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Limits, Suffixes & Decade Ranges (Set 2)",
                    description = "10 Soruluk Sınırlar, Ekler ve Yaş Aralıkları Testi (A - D Şıkları)",
                    questions = c1Topic3TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Usage Nuances (Set 3)",
                    description = "10 Soruluk Bağlamsal Kullanım ve Nüans Testi (A - D Şıkları)",
                    questions = c1Topic3TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t04" || unit.id == "cefr_c1_t4" || (unit.grade == 206 && unit.unitNumber == 4)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Rephrasing, Stance & Directness (Set 1)",
                    description = "10 Soruluk Yeniden İfade, Görüş ve Doğrudanlık Testi (A - D Şıkları)",
                    questions = c1Topic4TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Aggravations, Summaries & Examples (Set 2)",
                    description = "10 Soruluk Kötüleşen Durumlar, Özet ve Örnek Testi (A - D Şıkları)",
                    questions = c1Topic4TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Practical Contexts & Nuance Discrimination (Set 3)",
                    description = "10 Soruluk Pratik Bağlamlar ve Nüans Ayrımı Testi (A - D Şıkları)",
                    questions = c1Topic4TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t05" || unit.id == "cefr_c1_t5" || (unit.grade == 206 && unit.unitNumber == 5)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Collocation Meanings (Set 1)",
                    description = "10 Soruluk Eşdizim Anlamları ve Tanımları Testi (A - D Şıkları)",
                    questions = c1Topic5TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Advanced Collocations & Impact (Set 2)",
                    description = "10 Soruluk İleri Eşdizimler ve Etki Bildiren İfadeler Testi (A - D Şıkları)",
                    questions = c1Topic5TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Natural Collocations (Set 3)",
                    description = "10 Soruluk Doğal Eşdizimler ve Bağlamsal Kullanım Testi (A - D Şıkları)",
                    questions = c1Topic5TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t06" || unit.id == "cefr_c1_t6" || (unit.grade == 206 && unit.unitNumber == 6)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Eating & Drinking Actions (Set 1)",
                    description = "10 Soruluk Yeme ve İçme Eylemleri Testi (A - D Şıkları)",
                    questions = c1Topic6TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Food Qualities, Diets & Idioms (Set 2)",
                    description = "10 Soruluk Gıda Özellikleri, Diyet ve İfadeler Testi (A - D Şıkları)",
                    questions = c1Topic6TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Nuance Discrimination (Set 3)",
                    description = "10 Soruluk Bağlam ve Anlam Ayrımı Testi (A - D Şıkları)",
                    questions = c1Topic6TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t07" || unit.id == "cefr_c1_t7" || (unit.grade == 206 && unit.unitNumber == 7)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Spatial & Location Idioms (Set 1)",
                    description = "10 Soruluk Mekan ve Konum Deyimleri Testi (A - D Şıkları)",
                    questions = c1Topic7TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Time & Temporal Idioms (Set 2)",
                    description = "10 Soruluk Zaman Deyimleri Testi (A - D Şıkları)",
                    questions = c1Topic7TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Discrimination (Set 3)",
                    description = "10 Soruluk Bağlamsal Anlam Ayrımı Testi (A - D Şıkları)",
                    questions = c1Topic7TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t08" || unit.id == "cefr_c1_t8" || (unit.grade == 206 && unit.unitNumber == 8)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Governance & Power Distribution (Set 1)",
                    description = "10 Soruluk Yönetim ve Güç Dağılımı Testi (A - D Şıkları)",
                    questions = c1Topic8TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Law-Making & Public Administration (Set 2)",
                    description = "10 Soruluk Yasa Yapımı ve Kamu Yönetimi Testi (A - D Şıkları)",
                    questions = c1Topic8TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Politics (Set 3)",
                    description = "10 Soruluk Bağlamsal Kullanım ve Siyasi Terimler Testi (A - D Şıkları)",
                    questions = c1Topic8TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t09" || unit.id == "cefr_c1_t9" || (unit.grade == 206 && unit.unitNumber == 9)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Cause-and-Effect Verbs (Set 1)",
                    description = "10 Soruluk Neden-Sonuç Fiilleri Testi (A - D Şıkları)",
                    questions = c1Topic9TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Collocations & Expressions (Set 2)",
                    description = "10 Soruluk Eşdizimler ve İfadeler Testi (A - D Şıkları)",
                    questions = c1Topic9TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Nuance (Set 3)",
                    description = "10 Soruluk Bağlamsal Kullanım ve Nüans Testi (A - D Şıkları)",
                    questions = c1Topic9TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t10" || (unit.grade == 206 && unit.unitNumber == 10)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Quantities, Ratios & Statistics (Set 1)",
                    description = "10 Soruluk Sayılar, Oranlar ve İstatistikler Testi (A - D Şıkları)",
                    questions = c1Topic10TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Trends, Disparities & Movements (Set 2)",
                    description = "10 Soruluk Eğilimler, Uçurumlar ve İstatistiksel Değişimler Testi (A - D Şıkları)",
                    questions = c1Topic10TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Data Interpretation (Set 3)",
                    description = "10 Soruluk Bağlamsal Veri Yorumlama ve İstatistik Testi (A - D Şıkları)",
                    questions = c1Topic10TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t11" || (unit.grade == 206 && unit.unitNumber == 11)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Core Terms & Definitions (Set 1)",
                    description = "10 Soruluk Avantaj, Dezavantaj ve Taviz Terimleri Testi (A - D Şıkları)",
                    questions = c1Topic11TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Collocations, Idioms & Assessment (Set 2)",
                    description = "10 Soruluk Eşdizimler, Deyimler ve Değerlendirme Testi (A - D Şıkları)",
                    questions = c1Topic11TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Trade-offs (Set 3)",
                    description = "10 Soruluk Bağlamsal Kullanım ve Ödünleşim Testi (A - D Şıkları)",
                    questions = c1Topic11TestQuestions3
                )
            )
        }
        if (unit.id == "cefr_c1_t12" || (unit.grade == 206 && unit.unitNumber == 12)) {
            return listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1: Argument Formulation & Nuance (Set 1)",
                    description = "10 Soruluk Argüman İleri Sürme ve Nüans Testi (A - D Şıkları)",
                    questions = c1Topic12TestQuestions1
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2: Evidence, Challenge & Refutation (Set 2)",
                    description = "10 Soruluk Kanıtlama, Meydan Okuma ve Çürütme Testi (A - D Şıkları)",
                    questions = c1Topic12TestQuestions2
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3: Contextual Application & Debate Logic (Set 3)",
                    description = "10 Soruluk Bağlamsal Kullanım ve Münazara Mantığı Testi (A - D Şıkları)",
                    questions = c1Topic12TestQuestions3
                )
            )
        }
        // Fallback procedural single test for other CEFR units until topic-specific info is added
        val testQuestions = unit.words.take(10).mapIndexed { idx, word ->
            val otherWords = unit.words.filter { it.english != word.english }.shuffled()
            val distA = otherWords.getOrNull(0)?.english ?: "pen"
            val distB = otherWords.getOrNull(1)?.english ?: "book"
            val distC = otherWords.getOrNull(2)?.english ?: "bag"
            val distD = otherWords.getOrNull(3)?.english ?: "key"
            val options = listOf(word.english, distA, distB, distC, distD).shuffled()
            val correctIdx = options.indexOf(word.english)
            val correctLetter = when (correctIdx) {
                0 -> "A"
                1 -> "B"
                2 -> "C"
                3 -> "D"
                else -> "E"
            }
            Grade8TestQuestion(
                id = "${unit.id}_tq_${idx + 1}",
                unitTitle = unit.title,
                questionText = "${idx + 1}. What is the English word for \"${word.turkish}\"?",
                optionA = options[0],
                optionB = options[1],
                optionC = options[2],
                optionD = options[3],
                optionE = options[4],
                correctOption = correctLetter,
                explanation = "\"${word.turkish}\" kelimesinin İngilizce karşılığı \"${word.english}\" sözcüğüdür.",
                illustrationEmoji = ""
            )
        }
        return listOf(
            Grade8Test(
                testNumber = 1,
                title = "Test 1: ${unit.title}",
                description = "10 Soruluk Konu Testi",
                questions = testQuestions
            )
        )
    }
}
