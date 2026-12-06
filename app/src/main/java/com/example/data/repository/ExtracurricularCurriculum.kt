package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

data class ExtracurricularLevelInfo(
    val levelNumber: Int,
    val title: String,
    val levelCode: String,
    val subtitle: String,
    val emoji: String,
    val topicsCount: Int,
    val topicRangeText: String,
    val colorHex: Long
)

object ExtracurricularCurriculum {

    val levels: List<ExtracurricularLevelInfo> = listOf(
        ExtracurricularLevelInfo(
            levelNumber = 1,
            title = "Level 1",
            levelCode = "A1.1 Starter",
            subtitle = "Renkler, Sayılar, Aile, Hayvanlar & Temel Sözcükler",
            emoji = "🌱",
            topicsCount = 8,
            topicRangeText = "Konular 1 - 8 (8 Bölüm)",
            colorHex = 0xFF10B981 // Emerald Green
        ),
        ExtracurricularLevelInfo(
            levelNumber = 2,
            title = "Level 2",
            levelCode = "A1.2 Elementary",
            subtitle = "Zaman, Ev, Giysiler, Edatlar, Sebzeler & Eylemler",
            emoji = "🌿",
            topicsCount = 10,
            topicRangeText = "Konular 9 - 18 (10 Bölüm)",
            colorHex = 0xFF3B82F6 // Primary Blue
        ),
        ExtracurricularLevelInfo(
            levelNumber = 3,
            title = "Level 3",
            levelCode = "A2 Pre-Intermediate",
            subtitle = "Rutinler, Şehir, Meslekler, Vahşi Yaşam & Sağlık",
            emoji = "🚀",
            topicsCount = 9,
            topicRangeText = "Konular 19 - 27 (9 Bölüm)",
            colorHex = 0xFF8B5CF6 // Purple
        ),
        ExtracurricularLevelInfo(
            levelNumber = 4,
            title = "Level 4",
            levelCode = "B1 Intermediate",
            subtitle = "Ülkeler, Ev İşleri, Doğa, Teknoloji, Uzay & Bilim",
            emoji = "🏆",
            topicsCount = 8,
            topicRangeText = "Konular 28 - 35 (8 Bölüm)",
            colorHex = 0xFFF59E0B // Amber Gold
        ),
        ExtracurricularLevelInfo(
            levelNumber = 5,
            title = "Level 5",
            levelCode = "B2 Advanced Mastery",
            subtitle = "Zamanlar, Tanımlar, Zıt Anlamlılar & 12 Kapsamlı Test",
            emoji = "👑",
            topicsCount = 8,
            topicRangeText = "Konular 36 - 43 (8 Bölüm)",
            colorHex = 0xFFEC4899 // Pink / Rose
        ),
        ExtracurricularLevelInfo(
            levelNumber = 9,
            title = "Level 9",
            levelCode = "B2/C1 Academic & YDS",
            subtitle = "Recreation, Nature, Wellness, History, Culture, Art, Society, Science",
            emoji = "🏛️",
            topicsCount = 8,
            topicRangeText = "8 Akademik Tema (400 Kelime)",
            colorHex = 0xFF6366F1 // Indigo / Violet
        ),
        ExtracurricularLevelInfo(
            levelNumber = 10,
            title = "Level 10",
            levelCode = "YKS-DİL & YDS Sınav Hazırlık",
            subtitle = "YKS Çıkmış Sorular (70 Test) & Özgün Deneme Sınavları",
            emoji = "📜",
            topicsCount = 2,
            topicRangeText = "Çıkmış Sorular & Özgün Denemeler",
            colorHex = 0xFFDC2626 // Crimson
        )
    )

    fun getUnitsForLevel(levelNumber: Int): List<EnglishUnit> {
        return when (levelNumber) {
            1 -> ExtracurricularLevel1.units
            2 -> ExtracurricularLevel2.units
            3 -> ExtracurricularLevel3.units
            4 -> ExtracurricularLevel4.units
            5 -> ExtracurricularLevel5.units
            9 -> Grade12AndYdsCurriculum.getUnitsForLevel9()
            10 -> Grade12TestsRepository.getLevel10TestUnits()
            else -> ExtracurricularLevel1.units
        }
    }

    val allUnits: List<EnglishUnit> by lazy {
        ExtracurricularLevel1.units +
        ExtracurricularLevel2.units +
        ExtracurricularLevel3.units +
        ExtracurricularLevel4.units +
        ExtracurricularLevel5.units +
        Grade12AndYdsCurriculum.getUnitsForLevel9() +
        Grade12TestsRepository.getLevel10TestUnits()
    }

    fun getUnitByTopicNumber(topicNumber: Int): EnglishUnit? {
        return allUnits.find { it.unitNumber == topicNumber }
    }

    /**
     * Slices vocabulary up to the target topic in the extracurricular track.
     * Prevents future topic words from appearing prematurely.
     */
    fun getAvailableWordsUpToTopic(topicNumber: Int): List<VocabWord> {
        val words = mutableListOf<VocabWord>()
        allUnits.filter { it.unitNumber <= topicNumber }
            .sortedBy { it.unitNumber }
            .forEach { u ->
                words.addAll(u.words)
            }
        return words.distinctBy { it.english.lowercase().trim() }
    }
}
