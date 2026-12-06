package com.example.data.highschool

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

/**
 * CEFR and Model tags for High School (Lise) grades:
 * 9. Sınıf  : Maarif Modeli • B1.1 (8 Tema)
 * 10. Sınıf : Maarif Modeli • B1.2 (8 Tema)
 * 11. Sınıf : Maarif Modeli • B1.3 (8 Tema)
 * 12. Sınıf : Klasik Müfredat • B2.1 (10 Ünite)
 */
enum class HighSchoolCefrLevel(
    val code: String,
    val title: String,
    val curriculumModel: String,
    val colorHex: Long
) {
    B1_1("B1.1", "Orta Seviye Başlangıç", "Maarif Modeli", 0xFF0284C7),
    B1_2("B1.2", "Orta Seviye Gelişim", "Maarif Modeli", 0xFF6366F1),
    B1_3("B1.3", "Orta Seviye İleri & YDS", "Maarif Modeli", 0xFF8B5CF6),
    B2_1("B2.1", "İleri Düzey Yetkinlik & YKS", "Klasik Müfredat", 0xFFEC4899)
}

/**
 * Standard 4 modules conforming to the CEFR standard:
 * 1. Vocabulary (Active / In-content stage)
 * 2. Grammar (Coming Soon / Locked badge)
 * 3. Reading (Coming Soon / Locked badge)
 * 4. Listening (Coming Soon / Locked badge)
 * Plus TEST module active for Grades 11 and 12.
 */
enum class HighSchoolModuleType(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val isAvailableByDefault: Boolean,
    val defaultBadge: String
) {
    VOCABULARY(
        id = "hs_vocabulary",
        title = "Vocabulary",
        subtitle = "Tematik kelime kartları, sesli telaffuz ve interaktif oyunlar",
        emoji = "📚",
        isAvailableByDefault = true,
        defaultBadge = "Hazır • Aktif"
    ),
    GRAMMAR(
        id = "hs_grammar",
        title = "Grammar",
        subtitle = "Zamanlar, bağlaçlar, cümle kalıpları ve dilbilgisi testleri",
        emoji = "🧩",
        isAvailableByDefault = false,
        defaultBadge = "Coming Soon"
    ),
    READING(
        id = "hs_reading",
        title = "Reading",
        subtitle = "Okuduğunu anlama metinleri, paragraflar ve analiz soruları",
        emoji = "📖",
        isAvailableByDefault = false,
        defaultBadge = "Coming Soon"
    ),
    LISTENING(
        id = "hs_listening",
        title = "Listening",
        subtitle = "Doğal diyaloglar, aksan çalışmaları ve sesli dinleme testleri",
        emoji = "🎧",
        isAvailableByDefault = false,
        defaultBadge = "Coming Soon"
    ),
    TEST(
        id = "hs_test",
        title = "Test",
        subtitle = "YKS-DİL, YDS ve tema pekiştirme soru bankası",
        emoji = "📝",
        isAvailableByDefault = true,
        defaultBadge = "Aktif • Soru Bankası"
    )
}

data class HighSchoolModuleInfo(
    val type: HighSchoolModuleType,
    val title: String = type.title,
    val subtitle: String = type.subtitle,
    val emoji: String = type.emoji,
    val isAvailable: Boolean = type.isAvailableByDefault,
    val badgeText: String = type.defaultBadge,
    val details: String = ""
)

/**
 * High School Theme Data Schema:
 * Extensible for single-line JSON / TypeScript additions of VocabWord.
 */
data class HighSchoolTheme(
    val id: String,
    val grade: Int,
    val themeNumber: Int,
    val title: String,
    val turkishTitle: String,
    val cefrLevel: HighSchoolCefrLevel,
    val emoji: String,
    val description: String,
    val words: List<VocabWord> = emptyList(),
    val customTestsCount: Int = 0
) {
    fun toEnglishUnit(): EnglishUnit {
        return EnglishUnit(
            id = id,
            grade = grade,
            unitNumber = themeNumber,
            title = "Theme $themeNumber: $title",
            turkishTitle = turkishTitle,
            emoji = emoji,
            description = description,
            words = words,
            book = 1
        )
    }

    /**
     * Standard module list for this theme:
     * Vocabulary, Grammar, Reading, Listening.
     * For Grade 11 and 12, includes the active Test module.
     */
    fun getModules(): List<HighSchoolModuleInfo> {
        val modules = mutableListOf(
            HighSchoolModuleInfo(
                type = HighSchoolModuleType.VOCABULARY,
                isAvailable = true,
                badgeText = if (words.isNotEmpty()) "${words.size} Kelime" else "Aktif • Şablon Hazır",
                details = "Kelime listesi ve 5 farklı interaktif öğrenme oyunu"
            ),
            HighSchoolModuleInfo(
                type = HighSchoolModuleType.GRAMMAR,
                isAvailable = false,
                badgeText = "Coming Soon",
                details = "${cefrLevel.curriculumModel} ${cefrLevel.code} dilbilgisi kuralları ve alıştırmaları yakında aktif olacaktır."
            ),
            HighSchoolModuleInfo(
                type = HighSchoolModuleType.READING,
                isAvailable = false,
                badgeText = "Coming Soon",
                details = "${title} konusuna ait okuma parçaları ve kavrama soruları hazırlanmaktadır."
            ),
            HighSchoolModuleInfo(
                type = HighSchoolModuleType.LISTENING,
                isAvailable = false,
                badgeText = "Coming Soon",
                details = "Orijinal aksanlarla telaffuz diyalogları ve dinleme sınavları yakında eklenecektir."
            )
        )

        if (grade == 11 || grade == 12 || customTestsCount > 0) {
            modules.add(
                HighSchoolModuleInfo(
                    type = HighSchoolModuleType.TEST,
                    isAvailable = true,
                    badgeText = "Aktif • Test",
                    details = "YKS-DİL & YDS soru bankası ve deneme testleri"
                )
            )
        }

        return modules
    }
}
