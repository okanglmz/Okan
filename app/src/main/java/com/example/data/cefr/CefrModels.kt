package com.example.data.cefr

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

/**
 * CEFR Level Enums conforming to the 6 official bands requested:
 * A1 Elementary (18 Topics)
 * A2 Pre-intermediate (18 Topics)
 * B1 Intermediate (18 Topics)
 * B1+ Upper-intermediate (18 Topics)
 * B2 Pre-advanced (19 Topics)
 * C1 Advanced (11 Topics)
 */
enum class CefrLevelCode(
    val code: String,
    val title: String,
    val cefrName: String,
    val subtitleTr: String,
    val colorHex: Long,
    val badgeBgHex: Long,
    val emoji: String,
    val topicCount: Int,
    val description: String
) {
    A1(
        code = "A1",
        title = "A1 Elementary",
        cefrName = "Elementary",
        subtitleTr = "Temel Başlangıç Seviyesi",
        colorHex = 0xFF10B981, // Emerald
        badgeBgHex = 0xFFD1FAE5,
        emoji = "🌱",
        topicCount = 18,
        description = "Gündelik temel ihtiyaçlar, sık kullanılan kalıplar ve basit diyaloglar için kelime hazinesi."
    ),
    A2(
        code = "A2",
        title = "A2 Pre-intermediate",
        cefrName = "Pre-intermediate",
        subtitleTr = "Temel Üstü İletişim Seviyesi",
        colorHex = 0xFF0EA5E9, // Sky Blue
        badgeBgHex = 0xFFE0F2FE,
        emoji = "🌿",
        topicCount = 18,
        description = "Seyahat, alışveriş, iş ve çevre konularında kendini rahatça ifade edebilme becerisi."
    ),
    B1(
        code = "B1",
        title = "B1 Intermediate",
        cefrName = "Intermediate",
        subtitleTr = "Orta Seviye • Bağımsız Kullanıcı",
        colorHex = 0xFF6366F1, // Indigo
        badgeBgHex = 0xFFEEF2FF,
        emoji = "⚡",
        topicCount = 18,
        description = "Geniş ilgi alanları, soyut fikirler, iş ve eğitim hayatında bağımsız iletişim."
    ),
    B1_PLUS(
        code = "B1+",
        title = "B1+ Upper-intermediate",
        cefrName = "Upper-intermediate",
        subtitleTr = "Orta İleri • Akıcı İletişim",
        colorHex = 0xFF8B5CF6, // Purple
        badgeBgHex = 0xFFF3E8FF,
        emoji = "🚀",
        topicCount = 18,
        description = "Gelişmiş deyimler, karmaşık metinler, haberler ve tartışmalarda akıcı iletişim."
    ),
    B2(
        code = "B2",
        title = "B2 Pre-advanced",
        cefrName = "Pre-advanced",
        subtitleTr = "İleriye Geçiş • Profesyonel Yetkinlik",
        colorHex = 0xFFEC4899, // Pink
        badgeBgHex = 0xFFFCE7F3,
        emoji = "🎯",
        topicCount = 19,
        description = "Akademik ve profesyonel konularda detaylı argüman üretme ve incelikli kelimeler."
    ),
    C1(
        code = "C1",
        title = "C1 Advanced",
        cefrName = "Advanced",
        subtitleTr = "İleri Düzey • Tam Yetkinlik",
        colorHex = 0xFFF59E0B, // Amber / Gold
        badgeBgHex = 0xFFFEF3C7,
        emoji = "👑",
        topicCount = 11,
        description = "Akademik makaleler, deyimsel kullanımlar, imalar ve üst düzey edebi anlatım."
    );

    companion object {
        fun fromCode(code: String): CefrLevelCode? {
            return entries.find { it.code.equals(code, ignoreCase = true) }
        }
    }
}

/**
 * Extensible modular structure for curriculum sections:
 * Vocabulary is active; Grammar, Reading, and Listening are extensible future modules.
 */
enum class CefrModuleType(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val isAvailable: Boolean,
    val statusText: String,
    val statusBadge: String
) {
    VOCABULARY(
        id = "vocabulary",
        title = "Vocabulary",
        subtitle = "Konu bazlı kelimeler, sesli telaffuz ve interaktif oyunlar",
        emoji = "📚",
        isAvailable = true,
        statusText = "Hazır • Aktif",
        statusBadge = "Ready"
    ),
    GRAMMAR(
        id = "grammar",
        title = "Grammar",
        subtitle = "Zamanlar, bağlaçlar, cümle kalıpları ve dilbilgisi testleri",
        emoji = "🧩",
        isAvailable = false,
        statusText = "Geliştiriliyor",
        statusBadge = "Coming Soon"
    ),
    READING(
        id = "reading",
        title = "Reading",
        subtitle = "Okuduğunu anlama metinleri, paragraflar ve analiz soruları",
        emoji = "📖",
        isAvailable = false,
        statusText = "Geliştiriliyor",
        statusBadge = "Coming Soon"
    ),
    LISTENING(
        id = "listening",
        title = "Listening",
        subtitle = "Doğal diyaloglar, aksan çalışmaları ve dinleme testleri",
        emoji = "🎧",
        isAvailable = false,
        statusText = "Geliştiriliyor",
        statusBadge = "Coming Soon"
    )
}

data class CefrModuleInfo(
    val type: CefrModuleType,
    val title: String = type.title,
    val isAvailable: Boolean = type.isAvailable,
    val badgeText: String = type.statusBadge,
    val description: String = type.subtitle,
    val emoji: String = type.emoji,
    val countLabel: String = ""
)

data class CefrTopic(
    val id: String,
    val levelCode: String,
    val topicNumber: Int,
    val title: String,
    val turkishTitle: String,
    val emoji: String,
    val description: String,
    val words: List<VocabWord> = emptyList()
) {
    fun toEnglishUnit(): EnglishUnit {
        val pseudoGrade = when (levelCode) {
            "A1" -> 201
            "A2" -> 202
            "B1" -> 203
            "B1+" -> 204
            "B2" -> 205
            "C1" -> 206
            else -> 200
        }
        return EnglishUnit(
            id = id,
            grade = pseudoGrade,
            unitNumber = topicNumber,
            title = "$topicNumber. $title",
            turkishTitle = turkishTitle,
            emoji = emoji,
            description = description,
            words = words,
            book = 1
        )
    }
}

data class CefrLevel(
    val info: CefrLevelCode,
    val modules: List<CefrModuleInfo>,
    val topics: List<CefrTopic>
)
