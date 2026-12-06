package com.example.data.model

data class Grade(
    val id: Int,
    val title: String,
    val subtitle: String,
    val iconEmoji: String,
    val isPrimary: Boolean, // true = İlkokul (2-4), false = Ortaokul (5-8)
    val totalUnits: Int
)

data class VocabWord(
    val english: String,
    val turkish: String,
    val partOfSpeech: String = "",
    val exampleSentence: String = "",
    val emoji: String = "✨"
)

data class EnglishUnit(
    val id: String,
    val grade: Int,
    val unitNumber: Int,
    val title: String,
    val turkishTitle: String,
    val emoji: String,
    val description: String,
    val words: List<VocabWord>,
    val book: Int = 1 // 1 = 1. Kitap, 2 = 2. Kitap
)

enum class ActivityType(
    val titleTr: String,
    val titleEn: String,
    val iconEmoji: String,
    val description: String
) {
    VOCAB_QUIZ(
        titleTr = "Kelimeler & Test",
        titleEn = "Vocab Quiz",
        iconEmoji = "🎯",
        description = "Resimli kelime kartları ve sesli 4 şıklı test"
    ),
    MATCH_PAIRS(
        titleTr = "Eşleştirme Oyunu",
        titleEn = "Match the Pairs",
        iconEmoji = "🧩",
        description = "İngilizce ve Türkçe kelimeleri birbiriyle eşleştir"
    ),
    PICTURE_WORD(
        titleTr = "Resim - Kelime Eşleştirme",
        titleEn = "Match Word to Picture",
        iconEmoji = "🖼️",
        description = "Görselleri altlarındaki doğru kelime etiketleriyle eşleştir"
    ),
    ODD_ONE_OUT(
        titleTr = "Farklı Olanı Bul",
        titleEn = "Odd One Out",
        iconEmoji = "🔍",
        description = "Gruptaki kurala uymayan farklı kelimeyi işaretle"
    ),
    INLINE_CHOOSER(
        titleTr = "Doğru Kelimeyi Seç",
        titleEn = "Choose Right Word",
        iconEmoji = "✏️",
        description = "Cümledeki doğru kelime kutucuğuna tıkla"
    ),
    FILL_BLANKS(
        titleTr = "Boşluk Doldurma",
        titleEn = "Fill in the Blanks",
        iconEmoji = "📥",
        description = "Kelimeleri kutudan seçip cümledeki yerine yerleştir"
    ),
    TESTS(
        titleTr = "8. Sınıf Testleri",
        titleEn = "Tests (LGS Format)",
        iconEmoji = "📝",
        description = "10 soruluk testler (Test 1, Test 2, Test 3...)"
    ),
    MATCH_DEFINITIONS(
        titleTr = "Kelime Tanımıyla Eşleştirme",
        titleEn = "Match with Definitions",
        iconEmoji = "📖",
        description = "5 kelime ve 5 İngilizce tanımı birbiriyle eşleştir (4 Tur)"
    )
}

data class DefinitionItem(
    val letter: String, // "A", "B", "C", "D", "E"
    val word: String,   // matching word (matchKey)
    val definition: String
)

data class DefinitionMatchRound(
    val roundNumber: Int,
    val words: List<String>,            // 5 words for this round
    val definitions: List<DefinitionItem>, // 5 definitions labeled A..E (shuffled order)
    val wordExplanations: Map<String, String> // Explanation / definition for each word when a mistake is made
)

data class Grade8TestQuestion(
    val id: String,
    val unitTitle: String,
    val promptText: String = "",
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val optionE: String = "",
    val correctOption: String, // "A", "B", "C", "D", or "E"
    val explanation: String = "",
    val illustrationEmoji: String = "📝"
)

data class Grade8Test(
    val testNumber: Int,
    val title: String,
    val description: String,
    val questions: List<Grade8TestQuestion>
)

data class QuizQuestion(
    val word: VocabWord,
    val promptTurkish: String,
    val options: List<String>,
    val correctIndex: Int,
    val imageHintEmoji: String
)

data class MatchPairItem(
    val id: String,
    val text: String,
    val isEnglish: Boolean,
    val matchKey: String
)

data class OddOneExercise(
    val id: String,
    val lineNumber: String,
    val words: List<String>,
    val oddWordIndex: Int,
    val explanation: String
)

data class InlineChoiceItem(
    val prefix: String,
    val optionA: String,
    val optionB: String,
    val correctOption: String,
    val suffix: String,
    val emoji: String = "✏️",
    val promptHint: String = "",
    val translation: String = ""
)

data class BlankFillItem(
    val id: String,
    val label: String,
    val beforeBlank: String,
    val afterBlank: String,
    val correctAnswer: String,
    val hintTr: String = "",
    val emoji: String = "💡"
)

data class PictureWordItem(
    val id: String,
    val word: String,
    val turkish: String,
    val emoji: String,
    val drawableRes: Int? = null
)

data class PictureWordRound(
    val roundNumber: Int,
    val pictureItems: List<PictureWordItem>,
    val wordOptions: List<PictureWordItem>
)

data class UserStats(
    val crowns: Int = 2,
    val stars: Int = 15,
    val streakDays: Int = 3,
    val completedExercisesCount: Int = 8,
    val activityProgress: Map<String, Int> = emptyMap(),
    val unlockedBadges: Set<String> = setOf("FIRST_STEP", "STREAK_3")
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val requiredCrowns: Int,
    val isUnlocked: Boolean
)
