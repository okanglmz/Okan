package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.ActivityType
import com.example.data.model.BadgeItem
import com.example.data.model.EnglishUnit
import com.example.data.model.UserStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ActivityCompletionResult(
    val newStep: Int,
    val maxSteps: Int = 5,
    val earnedCrown: Boolean,
    val totalCrowns: Int,
    val streakDays: Int
)

class UserProgressManager(context: Context) {
    companion object {
        fun getMaxStepsForActivity(activity: ActivityType, unit: EnglishUnit? = null, unitId: String? = null): Int {
            val isCefrUnit = (unit != null && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))) ||
                    (unitId != null && (unitId.startsWith("cefr_")))
            if (isCefrUnit) {
                if (activity == ActivityType.TESTS) {
                    val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
                    return tests.size.coerceAtLeast(1)
                }
                if (activity == ActivityType.FILL_BLANKS) {
                    val targetUnit = unit ?: if (unitId != null) com.example.data.cefr.CefrRepository.getTopic(unitId)?.toEnglishUnit() else null
                    if (targetUnit != null) {
                        val exercises = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(targetUnit)
                        return exercises.size.coerceAtLeast(1)
                    }
                    return 1
                }
                if (activity == ActivityType.VOCAB_QUIZ ||
                    activity == ActivityType.MATCH_PAIRS ||
                    activity == ActivityType.INLINE_CHOOSER
                ) {
                    if (activity == ActivityType.INLINE_CHOOSER && (
                        unit?.id == "cefr_b2_t18" || unitId == "cefr_b2_t18" || (unit?.grade == 205 && unit?.unitNumber == 18) ||
                        unit?.id == "cefr_b2_t19" || unitId == "cefr_b2_t19" || (unit?.grade == 205 && unit?.unitNumber == 19) ||
                        unit?.id == "cefr_c1_t02" || unitId == "cefr_c1_t02" || (unit?.grade == 206 && unit?.unitNumber == 2)
                    )) {
                        return 3
                    }
                    return 2
                }
                return 1
            }
            val isHighSchool = (unit != null && (unit.grade in 9..10)) ||
                    (unitId != null && (unitId.startsWith("g9_") || unitId.startsWith("g10_")))
            if (isHighSchool) {
                if (activity == ActivityType.TESTS) {
                    val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
                    return tests.size.coerceAtLeast(1)
                }
                if (activity == ActivityType.FILL_BLANKS) {
                    val exercises = if (unit != null) com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(unit) else emptyList()
                    return exercises.size.coerceAtLeast(1)
                }
                if (activity == ActivityType.MATCH_DEFINITIONS) {
                    return 4
                }
                if (activity == ActivityType.VOCAB_QUIZ ||
                    activity == ActivityType.MATCH_PAIRS ||
                    activity == ActivityType.INLINE_CHOOSER
                ) {
                    return 2
                }
                return 1
            }
            val isYksPastExams = (unit != null && (unit.id.contains("yks_past") || unit.id.contains("cikmis"))) ||
                    (unitId != null && (unitId.contains("yks_past") || unitId.contains("cikmis")))
            if (isYksPastExams) {
                if (activity == ActivityType.TESTS) {
                    val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
                    return tests.size.coerceAtLeast(1)
                }
                return 1
            }
            val isNewLevel10OrGrade12 = (unit != null && (unit.grade == 110 || unit.grade == 12 || unit.id.startsWith("lvl10_tests") || unit.id.startsWith("g12_tests"))) ||
                    (unitId != null && (unitId.startsWith("lvl10_tests") || unitId.startsWith("g12_tests")))
            if (isNewLevel10OrGrade12) {
                if (activity == ActivityType.TESTS) {
                    val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
                    return tests.size.coerceAtLeast(1)
                }
                return 1
            }
            val isAcademicThemes = (unit != null && (unit.grade == 109 || unit.grade == 11 || unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") || unit.id.startsWith("lvl10_t") || unit.id.startsWith("g12_t"))) ||
                    (unitId != null && (unitId.startsWith("lvl9_") || unitId.startsWith("g11_") || unitId.startsWith("lvl10_t") || unitId.startsWith("g12_t")))
            if (isAcademicThemes) {
                if (activity == ActivityType.VOCAB_QUIZ ||
                    activity == ActivityType.MATCH_PAIRS
                ) {
                    return 10
                }
                if (activity == ActivityType.MATCH_DEFINITIONS ||
                    activity == ActivityType.INLINE_CHOOSER
                ) {
                    return 3
                }
                if (activity == ActivityType.TESTS) {
                    val tests = ExtracurricularTestsRepository.getTestsForUnit(unit)
                    return tests.size.coerceAtLeast(1)
                }
            }
            return when (activity) {
                ActivityType.PICTURE_WORD -> 2
                ActivityType.ODD_ONE_OUT -> 2
                ActivityType.INLINE_CHOOSER -> 2
                ActivityType.FILL_BLANKS -> 1
                ActivityType.VOCAB_QUIZ -> 5
                ActivityType.MATCH_PAIRS -> 5
                ActivityType.MATCH_DEFINITIONS -> 10
                ActivityType.TESTS -> {
                    if (unit != null) {
                        when (unit.grade) {
                            101, 102, 103 -> 3
                            105 -> 12
                            8 -> 10
                            else -> 3
                        }
                    } else {
                        3
                    }
                }
            }
        }
    }
    private val prefs: SharedPreferences =
        context.getSharedPreferences("english_quest_progress", Context.MODE_PRIVATE)

    private val _stats = MutableStateFlow(loadStats())
    val stats: StateFlow<UserStats> = _stats.asStateFlow()

    private val _isDarkMode = MutableStateFlow(prefs.getBoolean("key_dark_mode", false))
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    fun toggleDarkMode() {
        val next = !_isDarkMode.value
        prefs.edit().putBoolean("key_dark_mode", next).apply()
        _isDarkMode.value = next
    }

    private fun loadStats(): UserStats {
        val crowns = prefs.getInt("key_crowns", 2)
        val stars = prefs.getInt("key_stars", 12)
        val streak = checkAndUpdateStreakOnLoad()
        val completed = prefs.getInt("key_completed", 6)
        val badges = prefs.getStringSet("key_badges", setOf("FIRST_STEP", "CROWN_1")) ?: setOf("FIRST_STEP")

        // Load all activity steps
        val progressMap = mutableMapOf<String, Int>()
        prefs.all.forEach { (k, v) ->
            if (k.startsWith("act_step_") && v is Int) {
                val actKey = k.removePrefix("act_step_")
                progressMap[actKey] = v
            }
        }

        return UserStats(
            crowns = crowns,
            stars = stars,
            streakDays = streak,
            completedExercisesCount = completed,
            activityProgress = progressMap,
            unlockedBadges = badges
        )
    }

    private fun checkAndUpdateStreakOnLoad(): Int {
        val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val lastActiveDay = prefs.getString("key_last_active_date", "") ?: ""
        var currentStreak = prefs.getInt("key_streak", 1)

        if (lastActiveDay.isBlank()) {
            return currentStreak
        }
        if (lastActiveDay == todayStr) {
            return currentStreak
        }

        try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val lastDate = sdf.parse(lastActiveDay)
            val todayDate = sdf.parse(todayStr)
            if (lastDate != null && todayDate != null) {
                val diffDays = (todayDate.time - lastDate.time) / (1000 * 60 * 60 * 24)
                if (diffDays > 1) {
                    // Missed more than 1 day, reset streak to 1
                    currentStreak = 1
                    prefs.edit().putInt("key_streak", 1).apply()
                }
            }
        } catch (_: Exception) {
            // Ignore format parse exceptions
        }

        return currentStreak
    }

    fun getActivityStep(unitId: String, activity: ActivityType): Int {
        val key = "${unitId}_${activity.name}"
        return _stats.value.activityProgress[key] ?: prefs.getInt("act_step_$key", 0)
    }

    private fun getStorageUnitId(unitId: String): String {
        return if (unitId.contains("yks_past") || unitId.contains("cikmis")) "yks_past_exams" else unitId
    }

    /**
     * Saves score for an individual test and updates overall activity progress for TESTS.
     */
    fun saveTestResult(
        unitId: String,
        testNumber: Int,
        correctCount: Int,
        wrongCount: Int,
        totalCount: Int,
        totalTestsInUnit: Int
    ): ActivityCompletionResult {
        val sId = getStorageUnitId(unitId)
        val keyCorrect = "test_res_${sId}_${testNumber}_c"
        val keyWrong = "test_res_${sId}_${testNumber}_w"
        val keyTotal = "test_res_${sId}_${testNumber}_t"

        prefs.edit()
            .putInt(keyCorrect, correctCount)
            .putInt(keyWrong, wrongCount)
            .putInt(keyTotal, totalCount)
            .apply()

        // Count how many distinct tests in this unit are completed
        var completedCount = 0
        for (i in 1..totalTestsInUnit) {
            if (prefs.contains("test_res_${sId}_${i}_c")) {
                completedCount++
            }
        }

        val current = _stats.value
        val actKey = "${sId}_${ActivityType.TESTS.name}"
        val oldStep = current.activityProgress[actKey] ?: prefs.getInt("act_step_$actKey", 0)
        val maxSteps = totalTestsInUnit

        val newStep = completedCount.coerceAtMost(maxSteps)
        val earnedCrown = (oldStep < maxSteps && newStep == maxSteps)
        val newCrowns = if (earnedCrown) current.crowns + 1 else current.crowns
        val newStars = current.stars + correctCount.coerceAtLeast(1)
        val newCompleted = current.completedExercisesCount + 1

        val updatedProgress = current.activityProgress.toMutableMap()
        updatedProgress[actKey] = newStep
        if (sId != unitId) {
            updatedProgress["${unitId}_${ActivityType.TESTS.name}"] = newStep
        }

        val updatedBadges = current.unlockedBadges.toMutableSet()
        updatedBadges.add("FIRST_STEP")
        if (newCrowns >= 1) updatedBadges.add("CROWN_1")
        if (newCrowns >= 5) updatedBadges.add("CROWN_5")
        if (newCrowns >= 10) updatedBadges.add("CROWN_10")

        prefs.edit()
            .putInt("key_crowns", newCrowns)
            .putInt("key_stars", newStars)
            .putInt("key_completed", newCompleted)
            .putInt("act_step_$actKey", newStep)
            .putStringSet("key_badges", updatedBadges)
            .apply()

        val newStats = current.copy(
            crowns = newCrowns,
            stars = newStars,
            completedExercisesCount = newCompleted,
            activityProgress = updatedProgress,
            unlockedBadges = updatedBadges
        )
        _stats.value = newStats

        return ActivityCompletionResult(
            newStep = newStep,
            maxSteps = maxSteps,
            earnedCrown = earnedCrown,
            totalCrowns = newCrowns,
            streakDays = current.streakDays
        )
    }

    fun getTestResult(unitId: String, testNumber: Int): Pair<Int, Int>? {
        val sId = getStorageUnitId(unitId)
        val keyCorrect = "test_res_${sId}_${testNumber}_c"
        if (!prefs.contains(keyCorrect)) return null
        val c = prefs.getInt(keyCorrect, 0)
        val w = prefs.getInt("test_res_${sId}_${testNumber}_w", 0)
        return Pair(c, w)
    }

    /**
     * Aggregates completed test statistics for a given unit: (completedCount, totalCorrect, totalWrong)
     */
    fun getUnitTestsSummary(unitId: String, totalTests: Int): Triple<Int, Int, Int> {
        val sId = getStorageUnitId(unitId)
        var completed = 0
        var totalCorrect = 0
        var totalWrong = 0
        for (i in 1..totalTests) {
            val res = getTestResult(sId, i)
            if (res != null) {
                completed++
                totalCorrect += res.first
                totalWrong += res.second
            }
        }
        return Triple(completed, totalCorrect, totalWrong)
    }

    /**
     * Saves score for an individual blank-fill exercise and updates activity progress for FILL_BLANKS.
     */
    fun saveBlankFillResult(
        unitId: String,
        exerciseIndex: Int,
        correctCount: Int,
        totalCount: Int,
        totalExercisesInUnit: Int
    ): ActivityCompletionResult {
        val keyCorrect = "bf_res_${unitId}_${exerciseIndex}_c"
        val keyTotal = "bf_res_${unitId}_${exerciseIndex}_t"

        prefs.edit()
            .putInt(keyCorrect, correctCount)
            .putInt(keyTotal, totalCount)
            .apply()

        var completedCount = 0
        for (i in 0 until totalExercisesInUnit) {
            if (prefs.contains("bf_res_${unitId}_${i}_c")) {
                completedCount++
            }
        }

        val current = _stats.value
        val actKey = "${unitId}_${ActivityType.FILL_BLANKS.name}"
        val oldStep = current.activityProgress[actKey] ?: prefs.getInt("act_step_$actKey", 0)
        val maxSteps = totalExercisesInUnit

        val newStep = completedCount.coerceAtMost(maxSteps)
        val earnedCrown = (oldStep < maxSteps && newStep == maxSteps)
        val newCrowns = if (earnedCrown) current.crowns + 1 else current.crowns
        val newStars = current.stars + (correctCount / 2).coerceAtLeast(1)
        val newCompleted = current.completedExercisesCount + 1

        val updatedProgress = current.activityProgress.toMutableMap()
        updatedProgress[actKey] = newStep

        val updatedBadges = current.unlockedBadges.toMutableSet()
        updatedBadges.add("FIRST_STEP")
        if (newCrowns >= 1) updatedBadges.add("CROWN_1")
        if (newCrowns >= 5) updatedBadges.add("CROWN_5")
        if (newCrowns >= 10) updatedBadges.add("CROWN_10")

        prefs.edit()
            .putInt("key_crowns", newCrowns)
            .putInt("key_stars", newStars)
            .putInt("key_completed", newCompleted)
            .putInt("act_step_$actKey", newStep)
            .putStringSet("key_badges", updatedBadges)
            .apply()

        val newStats = current.copy(
            crowns = newCrowns,
            stars = newStars,
            completedExercisesCount = newCompleted,
            activityProgress = updatedProgress,
            unlockedBadges = updatedBadges
        )
        _stats.value = newStats

        return ActivityCompletionResult(
            newStep = newStep,
            maxSteps = maxSteps,
            earnedCrown = earnedCrown,
            totalCrowns = newCrowns,
            streakDays = current.streakDays
        )
    }

    fun getBlankFillResult(unitId: String, exerciseIndex: Int): Pair<Int, Int>? {
        val keyCorrect = "bf_res_${unitId}_${exerciseIndex}_c"
        if (!prefs.contains(keyCorrect)) return null
        val c = prefs.getInt(keyCorrect, 0)
        val t = prefs.getInt("bf_res_${unitId}_${exerciseIndex}_t", 0)
        return Pair(c, t)
    }

    fun getUnitBlankFillSummary(unitId: String, totalExercises: Int): Triple<Int, Int, Int> {
        var completed = 0
        var totalCorrect = 0
        var totalQuestions = 0
        for (i in 0 until totalExercises) {
            val res = getBlankFillResult(unitId, i)
            if (res != null) {
                completed++
                totalCorrect += res.first
                totalQuestions += res.second
            }
        }
        return Triple(completed, totalCorrect, totalQuestions)
    }

    /**
     * Completes an activity step:
     * - Fills 20% (1/5) of the ring per completion (step 0 to 5)
     * - If reaching step 5 (5/5), awards 1 Gold Crown!
     * - Updates daily streak counter
     */
    fun completeActivity(unitId: String, activity: ActivityType, earnedStars: Int = 3): ActivityCompletionResult {
        val current = _stats.value
        val key = "${unitId}_${activity.name}"
        val currentStep = current.activityProgress[key] ?: prefs.getInt("act_step_$key", 0)
        val maxSteps = getMaxStepsForActivity(activity, unitId = unitId)

        val newStep = if (currentStep < maxSteps) currentStep + 1 else maxSteps
        val earnedCrown = (currentStep < maxSteps && newStep == maxSteps)

        val newCrowns = if (earnedCrown) current.crowns + 1 else current.crowns
        val newStars = current.stars + earnedStars
        val newCompleted = current.completedExercisesCount + 1

        // Update streak if first activity completed today
        val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val lastActiveDay = prefs.getString("key_last_active_date", "") ?: ""
        var updatedStreak = current.streakDays
        if (lastActiveDay != todayStr) {
            if (lastActiveDay.isNotBlank()) {
                try {
                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
                    val lastDate = sdf.parse(lastActiveDay)
                    val todayDate = sdf.parse(todayStr)
                    if (lastDate != null && todayDate != null) {
                        val diffDays = (todayDate.time - lastDate.time) / (1000 * 60 * 60 * 24)
                        updatedStreak = if (diffDays == 1L) current.streakDays + 1 else 1
                    }
                } catch (_: Exception) {
                    updatedStreak = current.streakDays + 1
                }
            } else {
                updatedStreak = maxOf(1, current.streakDays)
            }
        }

        val updatedProgress = current.activityProgress.toMutableMap()
        updatedProgress[key] = newStep

        val updatedBadges = current.unlockedBadges.toMutableSet()
        updatedBadges.add("FIRST_STEP")
        if (newCrowns >= 1) updatedBadges.add("CROWN_1")
        if (newCrowns >= 5) updatedBadges.add("CROWN_5")
        if (newCrowns >= 10) updatedBadges.add("CROWN_10")
        if (updatedStreak >= 3) updatedBadges.add("STREAK_3")
        if (updatedStreak >= 7) updatedBadges.add("STREAK_7")

        val editor = prefs.edit()
            .putInt("key_crowns", newCrowns)
            .putInt("key_stars", newStars)
            .putInt("key_streak", updatedStreak)
            .putString("key_last_active_date", todayStr)
            .putInt("key_completed", newCompleted)
            .putInt("act_step_$key", newStep)
            .putStringSet("key_badges", updatedBadges)
        editor.apply()

        val newStats = current.copy(
            crowns = newCrowns,
            stars = newStars,
            streakDays = updatedStreak,
            completedExercisesCount = newCompleted,
            activityProgress = updatedProgress,
            unlockedBadges = updatedBadges
        )
        _stats.value = newStats

        return ActivityCompletionResult(
            newStep = newStep,
            maxSteps = maxSteps,
            earnedCrown = earnedCrown,
            totalCrowns = newCrowns,
            streakDays = updatedStreak
        )
    }

    fun getAllBadges(): List<BadgeItem> {
        val crowns = _stats.value.crowns
        val streak = _stats.value.streakDays
        val unlocked = _stats.value.unlockedBadges

        return listOf(
            BadgeItem("FIRST_STEP", "İlk Adım", "İlk İngilizce etkinliğini başarıyla bitir", "🌱", 0, true),
            BadgeItem("CROWN_1", "İlk Taç", "İlk etkinliğini 5/5 tamamlayarak 1 Altın Taç kazan", "👑", 1, crowns >= 1),
            BadgeItem("STREAK_3", "Ateşli Seri", "3 günlük çalışma serisine ulaş", "🔥", 2, streak >= 3),
            BadgeItem("CROWN_5", "Taç Koleksiyoncusu", "5 adet Altın Taç kazan", "🏆", 5, crowns >= 5),
            BadgeItem("STREAK_7", "Haftalık Şampiyon", "7 gün üst üste pratik yap", "⚡", 6, streak >= 7),
            BadgeItem("CROWN_10", "İngilizce Ustası", "Toplam 10 Altın Taç topla", "🌟", 10, crowns >= 10)
        )
    }
}
