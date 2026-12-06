package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnglishUnit
import com.example.data.model.QuizQuestion
import com.example.data.model.UserStats
import com.example.data.repository.ActivityDataRepository
import com.example.ui.components.MascotMood
import com.example.ui.components.MascotOwl
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.QuizBlue
import com.example.ui.theme.QuizGreen
import com.example.ui.theme.QuizOrange
import com.example.ui.theme.QuizRed
import com.example.util.TtsHelper
import kotlinx.coroutines.delay

import com.example.ui.theme.LocalIsDarkMode

@Composable
fun VocabQuizScreen(
    unit: EnglishUnit,
    stats: UserStats,
    onFinish: (xp: Int, stars: Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val tts = remember { TtsHelper(context) }
    val isDark = LocalIsDarkMode.current

    val isLevel10OrGrade12 = unit.grade == 109 || unit.grade == 11 || unit.grade == 110 || unit.grade == 12 || unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") || unit.id.startsWith("lvl10_") || unit.id.startsWith("g12_")
    val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.VOCAB_QUIZ, unit)
    val savedStep = stats.activityProgress["${unit.id}_${com.example.data.model.ActivityType.VOCAB_QUIZ.name}"] ?: 0
    val currentStep = (savedStep + 1).coerceIn(1, maxSteps)

    val questions = remember(unit, currentStep) {
        ActivityDataRepository.getQuizQuestions(unit, currentStep)
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var secondsElapsed by remember { mutableIntStateOf(0) }
    var showRewardDialog by remember { mutableStateOf(false) }
    var isSoundMuted by remember { mutableStateOf(false) }

    val screenBg = if (isDark) Color(0xFF000000) else Color.White
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
    val footerBg = if (isDark) Color(0xFF121212) else Color(0xFFF8FAFC)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)

    // Timer
    LaunchedEffect(Unit) {
        while (!showRewardDialog) {
            delay(1000)
            secondsElapsed++
        }
    }

    val currentQuestion = questions.getOrNull(currentIndex)

    // Auto-skip to next question in 3 seconds after correct answer
    LaunchedEffect(currentIndex, selectedOptionIndex) {
        if (selectedOptionIndex != null && currentQuestion != null && selectedOptionIndex == currentQuestion.correctIndex) {
            delay(3000)
            if (currentIndex < questions.size - 1) {
                currentIndex++
                selectedOptionIndex = null
            } else {
                showRewardDialog = true
            }
        }
    }

    if (currentQuestion == null || showRewardDialog) {
        val rewardSubtitle = if (isLevel10OrGrade12) {
            "Adım $currentStep / $maxSteps • ${questions.size} sorudan $correctCount tanesini doğru bildin!"
        } else {
            "${questions.size} sorudan $correctCount tanesini doğru bildin!"
        }

        RewardCelebrationDialog(
            earnedXp = 40,
            earnedStars = 5,
            title = if (currentStep >= maxSteps && isLevel10OrGrade12) "Tebrikler! Altın Taç Kazandın! 👑" else "Test Bitti! Harikasın! 🎉",
            subtitle = rewardSubtitle,
            onContinue = {
                onFinish(40, 5)
            },
            onPlayAgain = {
                currentIndex = 0
                correctCount = 0
                selectedOptionIndex = null
                secondsElapsed = 0
                showRewardDialog = false
            }
        )
    } else {
        // Don't auto-speak the answer before student chooses!
        val buttonColors = listOf(QuizBlue, QuizRed, QuizOrange, QuizGreen)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
        ) {
            // Top Bar: Timer and Correct Score (Picture 7 layout: 0:01 and ✓ 0)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("quiz_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Kapat",
                            tint = if (isDark) Color.White else Color(0xFF64748B)
                        )
                    }

                    if (onToggleTheme != null) {
                        Spacer(modifier = Modifier.width(4.dp))
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                                .testTag("theme_toggle_button")
                        ) {
                            Text(text = if (isDark) "☀️" else "🌙", fontSize = 15.sp)
                        }
                    }

                    if (isLevel10OrGrade12) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDark) Color(0xFF27272A) else Color(0xFFEFF6FF),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isDark) Color(0xFF3F3F46) else Color(0xFFBFDBFE)
                            )
                        ) {
                            Text(
                                text = "🐾 Adım $currentStep / $maxSteps",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else QuizBlue,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                val mins = secondsElapsed / 60
                val secs = secondsElapsed % 60
                Text(
                    text = String.format("%d:%02d", mins, secs),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "✓",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color.White else Color(0xFF16A34A)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$correctCount",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                }
            }

            // Scrollable Content Area: Supports all font sizes and smaller screens without overflow
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Big Turkish Prompt Text
                Text(
                    text = currentQuestion.promptTurkish,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                    color = textColor,
                    softWrap = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                )

                // Mascot or Character Illustration
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    MascotOwl(
                        mood = when {
                            selectedOptionIndex == currentQuestion.correctIndex -> MascotMood.CHEERING
                            selectedOptionIndex != null -> MascotMood.THINKING
                            else -> MascotMood.HAPPY
                        },
                        size = 100
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    // Hide example sentence before answering so answer is not spoiled
                    if (selectedOptionIndex == null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFF1F5F9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder)
                        ) {
                            Text(
                                text = "Doğru şıkkı seç bakalım! 🦉",
                                fontSize = 13.sp,
                                color = subTextColor,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    } else {
                        val isCorrectAnswer = selectedOptionIndex == currentQuestion.correctIndex
                        val bannerBg = if (isDark) {
                            if (isCorrectAnswer) Color(0xFF1B382B) else Color(0xFF3B1212)
                        } else {
                            if (isCorrectAnswer) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
                        }
                        val bannerBorder = if (isDark) {
                            if (isCorrectAnswer) Color.White else AlertRed
                        } else {
                            if (isCorrectAnswer) PlayfulGreen else AlertRed
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = bannerBg,
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, bannerBorder),
                            modifier = Modifier
                                .clickable {
                                    tts.speak(currentQuestion.word.exampleSentence)
                                }
                                .padding(horizontal = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "“${currentQuestion.word.exampleSentence}”",
                                    fontSize = 13.sp,
                                    color = textColor,
                                    fontWeight = FontWeight.Bold,
                                    softWrap = true,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Cümleyi Dinle",
                                    tint = if (isDark) Color.White else QuizBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 4 Large Option Buttons (Flexible auto-sizing, minimum height, soft wrap)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentQuestion.options.forEachIndexed { index, optionText ->
                        val isSelected = selectedOptionIndex == index
                        val isCorrect = index == currentQuestion.correctIndex
                        val baseColor = buttonColors[index % buttonColors.size]

                        val buttonBg = if (isDark) {
                            when {
                                selectedOptionIndex == null -> Color(0xFF141414)
                                isCorrect -> Color.White
                                isSelected -> Color(0xFF27272A)
                                else -> Color(0xFF101010)
                            }
                        } else {
                            when {
                                selectedOptionIndex == null -> baseColor
                                isCorrect -> QuizGreen
                                isSelected -> AlertRed
                                else -> baseColor.copy(alpha = 0.5f)
                            }
                        }

                        val buttonTextColor = if (isDark) {
                            when {
                                selectedOptionIndex != null && isCorrect -> Color.Black
                                else -> Color.White
                            }
                        } else {
                            Color.White
                        }

                        val buttonBorder = if (isDark) {
                            when {
                                selectedOptionIndex != null && isCorrect -> Color.White
                                isSelected -> Color.White
                                else -> Color(0xFF333333)
                            }
                        } else {
                            Color.Transparent
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = buttonBg,
                            border = androidx.compose.foundation.BorderStroke(1.dp, buttonBorder),
                            shadowElevation = if (isDark) 0.dp else 4.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 54.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = selectedOptionIndex == null) {
                                    selectedOptionIndex = index
                                    if (!isSoundMuted) {
                                        tts.speak(optionText)
                                    }
                                    if (isCorrect) {
                                        correctCount++
                                        if (!isSoundMuted) com.example.util.SoundEffectsHelper.playCorrectSound()
                                    } else {
                                        if (!isSoundMuted) com.example.util.SoundEffectsHelper.playWrongSound()
                                    }
                                }
                                .testTag("quiz_option_$index")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = buttonTextColor,
                                    fontSize = 22.sp,
                                    textAlign = TextAlign.Center,
                                    softWrap = true,
                                    modifier = Modifier.weight(1f)
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                IconButton(
                                    onClick = { if (!isSoundMuted) tts.speak(optionText) },
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(if (isDark && isCorrect && selectedOptionIndex != null) Color(0x22000000) else Color(0x33000000))
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Telaffuz et",
                                        tint = buttonTextColor,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Visual Feedback: Prominent distinction between correct & incorrect answers
                if (selectedOptionIndex != null) {
                    val isSelectedCorrect = selectedOptionIndex == currentQuestion.correctIndex
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isDark) {
                            if (isSelectedCorrect) Color(0xFF064E3B) else Color(0xFF450A0A)
                        } else {
                            if (isSelectedCorrect) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)
                        },
                        border = androidx.compose.foundation.BorderStroke(
                            2.dp,
                            if (isSelectedCorrect) (if (isDark) Color(0xFF34D399) else QuizGreen) else AlertRed
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isSelectedCorrect) "✓ Harika! Doğru Kelime: " else "✗ Yanlış! Doğru Kelime: ",
                                color = if (isSelectedCorrect) (if (isDark) Color(0xFF6EE7B7) else Color(0xFF166534)) else (if (isDark) Color(0xFFFCA5A5) else AlertRed),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "${currentQuestion.word.english} (${currentQuestion.word.turkish})" + if (isSelectedCorrect) " • 3 sn ⏳" else "",
                                color = if (isSelectedCorrect) (if (isDark) Color.White else Color(0xFF14532D)) else (if (isDark) Color.White else Color(0xFF991B1B)),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                softWrap = true
                            )
                        }
                    }
                }
            }

            // Bottom Navigation Footer (Respects system navigation bar insets dynamically)
            Surface(
                color = footerBg,
                border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menü",
                            tint = if (isDark) Color.White else Color(0xFF64748B)
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (currentIndex > 0) {
                                    currentIndex--
                                    selectedOptionIndex = null
                                }
                            },
                            enabled = currentIndex > 0
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Önceki",
                                tint = if (currentIndex > 0) (if (isDark) Color.White else Color(0xFF1E293B)) else Color(0xFF555555)
                            )
                        }

                        Text(
                            text = "${currentIndex + 1} of ${questions.size}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        IconButton(
                            onClick = {
                                if (currentIndex < questions.size - 1) {
                                    currentIndex++
                                    selectedOptionIndex = null
                                } else {
                                    showRewardDialog = true
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Sonraki",
                                tint = if (isDark) Color.White else Color(0xFF1E293B)
                            )
                        }
                    }

                    Row {
                        // Sound Toggle (Mute / Unmute)
                        IconButton(
                            onClick = { isSoundMuted = !isSoundMuted },
                            modifier = Modifier.testTag("sound_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (isSoundMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = if (isSoundMuted) "Sesi Aç" else "Sesi Kapat",
                                tint = if (isSoundMuted) Color(0xFF94A3B8) else (if (isDark) Color.White else QuizBlue)
                            )
                        }
                    }
                }
            }
        }
    }
}
