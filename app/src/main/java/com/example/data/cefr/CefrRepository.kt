package com.example.data.cefr

import com.example.data.model.EnglishUnit

/**
 * High-level repository providing access to the CEFR levels, their extensible modules,
 * and all 102 curriculum topics.
 */
object CefrRepository {

    private val a1Level = CefrLevel(
        info = CefrLevelCode.A1,
        modules = createDefaultModules(CefrLevelCode.A1.topicCount),
        topics = CefrA1Topics.topics
    )

    private val a2Level = CefrLevel(
        info = CefrLevelCode.A2,
        modules = createDefaultModules(CefrLevelCode.A2.topicCount),
        topics = CefrA2Topics.topics
    )

    private val b1Level = CefrLevel(
        info = CefrLevelCode.B1,
        modules = createDefaultModules(CefrLevelCode.B1.topicCount),
        topics = CefrB1Topics.topics
    )

    private val b1PlusLevel = CefrLevel(
        info = CefrLevelCode.B1_PLUS,
        modules = createDefaultModules(CefrLevelCode.B1_PLUS.topicCount),
        topics = CefrB1PlusTopics.topics
    )

    private val b2Level = CefrLevel(
        info = CefrLevelCode.B2,
        modules = createDefaultModules(CefrLevelCode.B2.topicCount),
        topics = CefrB2Topics.topics
    )

    private val c1Level = CefrLevel(
        info = CefrLevelCode.C1,
        modules = createDefaultModules(CefrLevelCode.C1.topicCount),
        topics = CefrC1Topics.topics
    )

    val allLevels: List<CefrLevel> = listOf(
        a1Level,
        a2Level,
        b1Level,
        b1PlusLevel,
        b2Level,
        c1Level
    )

    private fun createDefaultModules(vocabTopicCount: Int): List<CefrModuleInfo> {
        return listOf(
            CefrModuleInfo(
                type = CefrModuleType.VOCABULARY,
                countLabel = "$vocabTopicCount Topics",
                isAvailable = true,
                badgeText = "Ready"
            ),
            CefrModuleInfo(
                type = CefrModuleType.GRAMMAR,
                countLabel = "Rules & Drills",
                isAvailable = false,
                badgeText = "Coming Soon"
            ),
            CefrModuleInfo(
                type = CefrModuleType.READING,
                countLabel = "Passages & Analysis",
                isAvailable = false,
                badgeText = "Coming Soon"
            ),
            CefrModuleInfo(
                type = CefrModuleType.LISTENING,
                countLabel = "Audio Dialogues",
                isAvailable = false,
                badgeText = "Coming Soon"
            )
        )
    }

    fun getLevel(code: CefrLevelCode): CefrLevel {
        return allLevels.firstOrNull { it.info == code } ?: a1Level
    }

    fun getLevelByCode(code: String): CefrLevel? {
        val parsed = CefrLevelCode.fromCode(code) ?: return null
        return getLevel(parsed)
    }

    fun getTopicsForLevel(code: CefrLevelCode): List<CefrTopic> {
        return getLevel(code).topics
    }

    fun getTopic(topicId: String): CefrTopic? {
        for (level in allLevels) {
            val found = level.topics.find { it.id == topicId }
            if (found != null) return found
        }
        return null
    }

    fun getAllTopics(): List<CefrTopic> {
        return allLevels.flatMap { it.topics }
    }

    fun getAllAsEnglishUnits(): List<EnglishUnit> {
        return getAllTopics().map { it.toEnglishUnit() }
    }

    fun getEnglishUnitForTopic(topicId: String): EnglishUnit? {
        return getTopic(topicId)?.toEnglishUnit()
    }

    /**
     * Builds and returns the complete JSON/JavaScript object data model
     * representing the 6 CEFR levels, modules, and all 102 curriculum topics.
     */
    fun getCurriculumJson(): String {
        val builder = java.lang.StringBuilder()
        builder.append("{\n")
        builder.append("  \"framework\": \"CEFR English Curriculum\",\n")
        builder.append("  \"version\": \"1.0.0\",\n")
        builder.append("  \"totalLevels\": ${allLevels.size},\n")
        builder.append("  \"totalTopics\": ${getAllTopics().size},\n")
        builder.append("  \"levels\": [\n")

        allLevels.forEachIndexed { lvlIndex, lvl ->
            builder.append("    {\n")
            builder.append("      \"code\": \"${lvl.info.code}\",\n")
            builder.append("      \"title\": \"${lvl.info.title}\",\n")
            builder.append("      \"cefrName\": \"${lvl.info.cefrName}\",\n")
            builder.append("      \"subtitleTr\": \"${lvl.info.subtitleTr}\",\n")
            builder.append("      \"topicCount\": ${lvl.topics.size},\n")
            builder.append("      \"modules\": [\n")
            lvl.modules.forEachIndexed { modIndex, mod ->
                builder.append("        {\n")
                builder.append("          \"id\": \"${mod.type.id}\",\n")
                builder.append("          \"title\": \"${mod.title}\",\n")
                builder.append("          \"isAvailable\": ${mod.isAvailable},\n")
                builder.append("          \"statusBadge\": \"${mod.badgeText}\",\n")
                builder.append("          \"description\": \"${mod.description}\"\n")
                builder.append("        }${if (modIndex < lvl.modules.size - 1) "," else ""}\n")
            }
            builder.append("      ],\n")
            builder.append("      \"topics\": [\n")
            lvl.topics.forEachIndexed { topIndex, top ->
                builder.append("        {\n")
                builder.append("          \"id\": \"${top.id}\",\n")
                builder.append("          \"topicNumber\": ${top.topicNumber},\n")
                builder.append("          \"title\": \"${escapeJson(top.title)}\",\n")
                builder.append("          \"turkishTitle\": \"${escapeJson(top.turkishTitle)}\",\n")
                builder.append("          \"emoji\": \"${top.emoji}\",\n")
                builder.append("          \"description\": \"${escapeJson(top.description)}\",\n")
                builder.append("          \"wordCount\": ${top.words.size}\n")
                builder.append("        }${if (topIndex < lvl.topics.size - 1) "," else ""}\n")
            }
            builder.append("      ]\n")
            builder.append("    }${if (lvlIndex < allLevels.size - 1) "," else ""}\n")
        }

        builder.append("  ]\n")
        builder.append("}\n")
        return builder.toString()
    }

    private fun escapeJson(input: String): String {
        return input.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
    }
}
