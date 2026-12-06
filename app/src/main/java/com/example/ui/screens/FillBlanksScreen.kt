package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.cefr.CefrActivitiesRepository.CefrBlankFillExercise
import com.example.data.model.BlankFillItem
import com.example.data.model.EnglishUnit
import com.example.data.model.UserStats
import com.example.data.repository.ActivityDataRepository
import com.example.data.repository.UserProgressManager
import com.example.ui.components.AppGameHeader
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.LocalIsDarkMode
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.util.SoundEffectsHelper
import com.example.util.TtsHelper

@Composable
fun FillBlanksScreen(
    unit: EnglishUnit,
    stats: UserStats,
    progressManager: UserProgressManager? = null,
    onFinish: (xp: Int, stars: Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isCefrUnit = unit.grade in 201..206 || unit.id.startsWith("cefr_")
    val isHighSchoolTheme = unit.grade in 9..12

    val multiExercises = remember(unit) {
        if (isCefrUnit) {
            com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercises(unit)
        } else if (isHighSchoolTheme) {
            com.example.data.highschool.HighSchoolActivitiesRepository.getBlankFillExercises(unit)
        } else emptyList()
    }

    var selectedExerciseIndex by remember(unit) { mutableStateOf<Int?>(null) }

    if (multiExercises.isNotEmpty()) {
        if (selectedExerciseIndex == null) {
            ExercisesListScreen(
                unit = unit,
                exercises = multiExercises,
                stats = stats,
                progressManager = progressManager,
                onExerciseSelected = { selectedExerciseIndex = it },
                onBackClick = onBackClick,
                onToggleTheme = onToggleTheme
            )
        } else {
            val exIndex = selectedExerciseIndex!!
            val exercise = multiExercises[exIndex.coerceIn(0, multiExercises.size - 1)]

            BackHandler {
                selectedExerciseIndex = null
            }

            ExerciseRunnerScreen(
                unit = unit,
                exerciseTitle = exercise.title,
                exerciseIndex = exIndex,
                totalExercises = multiExercises.size,
                wordBank = exercise.wordBank,
                sentences = exercise.sentences,
                stats = stats,
                isCefrUnit = true,
                onExerciseCompleted = { correct, total ->
                    progressManager?.saveBlankFillResult(
                        unitId = unit.id,
                        exerciseIndex = exIndex,
                        correctCount = correct,
                        totalCount = total,
                        totalExercisesInUnit = multiExercises.size
                    )
                },
                onContinueAfterReward = {
                    selectedExerciseIndex = null
                },
                onBackClick = { selectedExerciseIndex = null },
                onToggleTheme = onToggleTheme
            )
        }
    } else {
        // Fallback for non-CEFR standard curriculum
        val (fallbackWordBank, fallbackSentences) = remember(unit) {
            ActivityDataRepository.getBlankFillExercise(unit)
        }

        ExerciseRunnerScreen(
            unit = unit,
            exerciseTitle = "Cümle Tamamlama",
            exerciseIndex = 0,
            totalExercises = 1,
            wordBank = fallbackWordBank,
            sentences = fallbackSentences,
            stats = stats,
            isCefrUnit = false,
            onExerciseCompleted = { _, _ ->
                onFinish(40, 5)
            },
            onContinueAfterReward = {
                onFinish(40, 5)
            },
            onBackClick = onBackClick,
            onToggleTheme = onToggleTheme
        )
    }
}

/**
 * Exercise list screen similar to TestsListScreen:
 * Displays Egzersiz 1, Egzersiz 2, Egzersiz 3... with completion status,
 * eliminating the horizontal tabs inside 0 / 1.
 */
@Composable
private fun ExercisesListScreen(
    unit: EnglishUnit,
    exercises: List<CefrBlankFillExercise>,
    stats: UserStats,
    progressManager: UserProgressManager?,
    onExerciseSelected: (Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)?
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBg = if (isDark) Color(0xFF141414) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = "Fill in the Blanks",
            subtitle = "Exercises • ${exercises.size} Egzersiz (${exercises.size * 10} Cümle)",
            stats = stats,
            onBackClick = onBackClick,
            onToggleTheme = onToggleTheme
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (isDark) Color(0xFF1E293B) else Color(0xFFEFF6FF),
                    border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "✏️", fontSize = 30.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "${unit.title} Egzersizleri",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else PrimaryBlue,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "Her egzersizde 10 cümledeki boşlukları doğru kelimelerle doldurarak pratik yap!",
                                color = if (isDark) Color(0xFFA1A1AA) else subTextColor,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            itemsIndexed(exercises) { idx, exercise ->
                val result = remember(idx, stats) {
                    progressManager?.getBlankFillResult(unit.id, idx)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onExerciseSelected(idx) }
                        .testTag("exercise_item_$idx"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (result != null) 1.5.dp else 1.dp,
                        color = if (result != null) PlayfulGreen.copy(alpha = 0.6f) else cardBorder
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (result != null) {
                                            if (isDark) Color(0xFF14532D) else Color(0xFFDCFCE7)
                                        } else {
                                            if (isDark) Color(0xFF27272A) else Color(0xFFEEF2F6)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (result != null) {
                                    Text(
                                        text = "✓",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 20.sp,
                                        color = if (isDark) Color(0xFF4ADE80) else Color(0xFF16A34A)
                                    )
                                } else {
                                    Text(
                                        text = "${idx + 1}",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 18.sp,
                                        color = if (isDark) Color.White else PrimaryBlue
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.padding(end = 8.dp)) {
                                Text(
                                    text = "Egzersiz ${idx + 1}",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = textColor
                                )
                                Text(
                                    text = exercise.title,
                                    fontSize = 13.sp,
                                    color = subTextColor,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "${exercise.sentences.size} Cümle",
                                        fontSize = 11.sp,
                                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                                    )
                                    if (result != null) {
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "• ✓ Tamamlandı (${result.first}/${exercise.sentences.size})",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFF4ADE80) else Color(0xFF16A34A)
                                        )
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = { onExerciseSelected(idx) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (result != null) {
                                    if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                } else {
                                    if (isDark) Color.White else PrimaryBlue
                                },
                                contentColor = if (result != null) {
                                    if (isDark) Color.White else Color(0xFF334155)
                                } else {
                                    if (isDark) Color.Black else Color.White
                                }
                            ),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            if (result != null) {
                                Text(
                                    text = "Tekrar Çöz",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Başla",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Runner for a single exercise. Has NO horizontal tabs inside.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExerciseRunnerScreen(
    unit: EnglishUnit,
    exerciseTitle: String,
    exerciseIndex: Int,
    totalExercises: Int,
    wordBank: List<String>,
    sentences: List<BlankFillItem>,
    stats: UserStats,
    isCefrUnit: Boolean,
    onExerciseCompleted: (correct: Int, total: Int) -> Unit,
    onContinueAfterReward: () -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)?
) {
    val context = LocalContext.current
    val tts = remember { TtsHelper(context) }
    val isDark = LocalIsDarkMode.current

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF0FDF4)
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)

    val filledAnswers = remember(exerciseIndex) { mutableStateMapOf<String, String>() }
    fun getFilledAnswer(sentenceId: String): String? = filledAnswers[sentenceId]
    fun setFilledAnswer(sentenceId: String, word: String) {
        filledAnswers[sentenceId] = word
    }
    fun removeFilledAnswer(sentenceId: String) {
        filledAnswers.remove(sentenceId)
    }

    var selectedBankWordIndex by remember(exerciseIndex) { mutableStateOf<Int?>(null) }
    var showRewardDialog by remember { mutableStateOf(false) }

    val correctCount = sentences.count { item ->
        val ans = getFilledAnswer(item.id)
        ans != null && item.correctAnswer.equals(ans, ignoreCase = true)
    }

    if (showRewardDialog) {
        RewardCelebrationDialog(
            earnedXp = 40,
            earnedStars = 5,
            title = if (isCefrUnit) "Tebrikler! Egzersiz ${exerciseIndex + 1} Tamamlandı! 🎉" else "1 Altın Taç Kazandın! 👑",
            subtitle = "${sentences.size} cümlenin tamamını başarıyla tamamladın!",
            onContinue = {
                onExerciseCompleted(correctCount, sentences.size)
                showRewardDialog = false
                onContinueAfterReward()
            },
            onPlayAgain = {
                sentences.forEach { removeFilledAnswer(it.id) }
                selectedBankWordIndex = null
                showRewardDialog = false
            }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
                .navigationBarsPadding()
        ) {
            val headerSubtitle = if (isCefrUnit) {
                "Egzersiz ${exerciseIndex + 1}: $exerciseTitle • Doğru: $correctCount/${sentences.size}"
            } else {
                "Kelimeleri Cümlelere Yerleştir • Doğru: $correctCount/${sentences.size}"
            }

            AppGameHeader(
                title = if (isCefrUnit) "Fill in the Blanks" else "Drag & Drop into Blanks",
                subtitle = headerSubtitle,
                stats = stats,
                onBackClick = onBackClick,
                onToggleTheme = onToggleTheme
            )

            // Top Ribbon Word Bank
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFC7EBB3),
                border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "Kelime Havuzu (Seçmek için tıkla):",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color.White else Color(0xFF1B4314),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        wordBank.forEachIndexed { chipIdx, word ->
                            val occurrenceIndex = wordBank.take(chipIdx + 1).count { it.equals(word, ignoreCase = true) }
                            val timesUsed = sentences.count { item ->
                                getFilledAnswer(item.id)?.equals(word, ignoreCase = true) == true
                            }
                            val isUsed = occurrenceIndex <= timesUsed
                            val isSelected = selectedBankWordIndex == chipIdx

                            val chipBg = if (isDark) {
                                when {
                                    isSelected -> Color.White
                                    isUsed -> Color(0xFF1E1E1E)
                                    else -> Color(0xFF27272A)
                                }
                            } else {
                                when {
                                    isSelected -> Color(0xFF15803D)
                                    isUsed -> Color(0x66B0D89B)
                                    else -> Color.White
                                }
                            }

                            val chipTextColor = if (isDark) {
                                when {
                                    isSelected -> Color.Black
                                    isUsed -> Color(0xFF555555)
                                    else -> Color.White
                                }
                            } else {
                                when {
                                    isSelected -> Color.White
                                    isUsed -> Color(0xFF6B8A5B)
                                    else -> Color(0xFF0F172A)
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = chipBg,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isDark) (if (isSelected) Color.White else Color(0xFF404040)) else Color.Transparent
                                ),
                                modifier = Modifier
                                    .clickable(enabled = !isUsed) {
                                        selectedBankWordIndex = if (isSelected) null else chipIdx
                                        tts.speak(word)
                                    }
                                    .testTag("word_bank_${word}_$chipIdx")
                            ) {
                                Text(
                                    text = word,
                                    fontWeight = FontWeight.Bold,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 15.sp,
                                    color = chipTextColor,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Sentences List
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sentences) { item ->
                    val filledWord = getFilledAnswer(item.id)
                    val isCorrect = filledWord?.equals(item.correctAnswer, ignoreCase = true) == true
                    val selectedBankWord = selectedBankWordIndex?.let { wordBank.getOrNull(it) }

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = item.label,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 17.sp,
                                    color = textColor,
                                    modifier = Modifier.padding(end = 8.dp)
                                )

                                Column(modifier = Modifier.weight(1f)) {
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = item.beforeBlank,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 16.sp,
                                            color = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B)
                                        )

                                        val slotBg = if (isDark) {
                                            when {
                                                filledWord == null && selectedBankWord != null -> Color(0xFF27272A)
                                                isCorrect -> Color(0xFF1B382B)
                                                filledWord != null -> Color(0xFF3B1212)
                                                else -> Color(0xFF1E1E1E)
                                            }
                                        } else {
                                            when {
                                                filledWord == null && selectedBankWord != null -> Color(0xFFFEF08A)
                                                isCorrect -> Color(0xFFDCFCE7)
                                                filledWord != null -> Color(0xFFFEE2E2)
                                                else -> Color(0xFFE2E8F0)
                                            }
                                        }

                                        val slotBorder = if (isDark) {
                                            if (filledWord != null) {
                                                if (isCorrect) Color.White else AlertRed
                                            } else if (selectedBankWord != null) Color.White else Color(0xFF555555)
                                        } else {
                                            if (filledWord != null) {
                                                if (isCorrect) PlayfulGreen else AlertRed
                                            } else Color(0xFFC7D2FE)
                                        }

                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = slotBg,
                                            border = androidx.compose.foundation.BorderStroke(
                                                width = 1.5.dp,
                                                color = slotBorder
                                            ),
                                            modifier = Modifier
                                                .clickable {
                                                    if (selectedBankWord != null) {
                                                        val chosen = selectedBankWord
                                                        setFilledAnswer(item.id, chosen)
                                                        tts.speak(chosen)
                                                        selectedBankWordIndex = null
                                                        if (chosen.equals(item.correctAnswer, ignoreCase = true)) {
                                                            SoundEffectsHelper.playCorrectSound()
                                                        } else {
                                                            SoundEffectsHelper.playWrongSound()
                                                        }
                                                    } else if (filledWord != null) {
                                                        removeFilledAnswer(item.id)
                                                    }
                                                }
                                                .padding(horizontal = 2.dp)
                                                .testTag("blank_slot_${item.id}")
                                        ) {
                                            Text(
                                                text = filledWord ?: "....................",
                                                fontWeight = FontWeight.Bold,
                                                fontStyle = if (filledWord != null) FontStyle.Normal else FontStyle.Italic,
                                                fontSize = 15.sp,
                                                color = if (filledWord != null) {
                                                    if (isDark) {
                                                        if (isCorrect) Color.White else AlertRed
                                                    } else {
                                                        if (isCorrect) Color(0xFF166534) else AlertRed
                                                    }
                                                } else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF6366F1)),
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }

                                        Text(
                                            text = item.afterBlank,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 16.sp,
                                            color = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B)
                                        )
                                    }

                                    if (!isCefrUnit && item.hintTr.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = "${item.emoji} İpucu: ",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                                                )
                                                Text(
                                                    text = item.hintTr,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isDark) Color.White else PrimaryBlue
                                                )
                                            }
                                        }
                                    }
                                }

                                IconButton(
                                    onClick = {
                                        val isSolved = filledWord?.equals(item.correctAnswer, ignoreCase = true) == true
                                        val sentenceToSpeak = if (isCefrUnit) {
                                            if (isSolved) {
                                                "${item.beforeBlank} ${item.correctAnswer} ${item.afterBlank}"
                                            } else {
                                                "${item.beforeBlank} ${item.afterBlank}"
                                            }
                                        } else {
                                            "${item.beforeBlank} ${item.correctAnswer} ${item.afterBlank}"
                                        }.replace(Regex("\\s+"), " ").trim()
                                        tts.speak(sentenceToSpeak)
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Cümleyi Dinle",
                                        tint = if (isDark) Color.White else PrimaryBlue
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { showRewardDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("blanks_finish_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color.White else PlayfulGreen,
                            contentColor = if (isDark) Color.Black else Color.White
                        )
                    ) {
                        Text(
                            text = "Boşlukları Tamamla & Puanı Al! 🌟",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
