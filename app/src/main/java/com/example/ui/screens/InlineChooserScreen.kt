package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ActivityType
import com.example.data.model.EnglishUnit
import com.example.data.model.InlineChoiceItem
import com.example.data.model.UserStats
import com.example.data.repository.ActivityDataRepository
import com.example.data.repository.UserProgressManager
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.LocalIsDarkMode
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow
import com.example.util.SoundEffectsHelper
import com.example.util.TtsHelper

@Composable
fun InlineChooserScreen(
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
    val maxSteps = UserProgressManager.getMaxStepsForActivity(ActivityType.INLINE_CHOOSER, unit)
    val savedStep = stats.activityProgress["${unit.id}_${ActivityType.INLINE_CHOOSER.name}"] ?: 0
    val currentStep = (savedStep + 1).coerceIn(1, maxSteps)

    val items = remember(unit, currentStep) {
        ActivityDataRepository.getInlineChoiceItems(unit, currentStep)
    }

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    var currentIndex by remember { mutableIntStateOf(0) }
    // Map of question index -> chosen option
    val userChoices = remember { mutableStateMapOf<Int, String>() }
    var showRewardDialog by remember { mutableStateOf(false) }

    val currentItem = items.getOrNull(currentIndex)
    val totalCount = items.size
    val progress = if (totalCount > 0) (currentIndex + 1).toFloat() / totalCount else 0f

    val correctAnswersCount = userChoices.count { (idx, choice) ->
        items.getOrNull(idx)?.correctOption.equals(choice, ignoreCase = true)
    }

    if (showRewardDialog) {
        val dialogSubtitle = if (isLevel10OrGrade12) {
            "Adım $currentStep / $maxSteps • $totalCount sorudan $correctAnswersCount tanesini doğru bildin!"
        } else {
            "$totalCount sorudan $correctAnswersCount tanesini doğru bildin!"
        }

        RewardCelebrationDialog(
            earnedXp = 40,
            earnedStars = 5,
            title = if (currentStep >= maxSteps && isLevel10OrGrade12) "Tebrikler! Altın Taç Kazandın! 👑" else "Harika Tamamladın! ✏️",
            subtitle = dialogSubtitle,
            onContinue = {
                onFinish(40, 5)
            },
            onPlayAgain = {
                currentIndex = 0
                userChoices.clear()
                showRewardDialog = false
            }
        )
    } else if (currentItem != null) {
        val selectedChoice = userChoices[currentIndex]
        val isAnswered = selectedChoice != null
        val isCorrect = selectedChoice?.equals(currentItem.correctOption, ignoreCase = true) == true

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
        ) {
            // Top Navigation & Progress Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("inline_chooser_back")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Geri",
                        tint = if (isDark) Color.White else Color(0xFF64748B),
                        modifier = Modifier.size(28.dp)
                    )
                }

                if (onToggleTheme != null) {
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
                    Spacer(modifier = Modifier.width(6.dp))
                } else {
                    Spacer(modifier = Modifier.width(6.dp))
                }

                // If Level 10 / Grade 12, show Adım badge
                if (isLevel10OrGrade12) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFEFF6FF),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isDark) Color(0xFF3F3F46) else Color(0xFFBFDBFE)
                        ),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(text = "🐾 ", fontSize = 11.sp)
                            Text(
                                text = "Adım $currentStep / $maxSteps",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else PrimaryBlue
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .weight(1f)
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = if (isDark) Color.White else PrimaryBlue,
                    trackColor = if (isDark) Color(0xFF262626) else Color(0xFFE2E8F0),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.width(10.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                ) {
                    Text(
                        text = "${currentIndex + 1} / $totalCount",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (isDark) Color.White else PrimaryBlue,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Animated Single-Question Slide View
            AnimatedContent(
                targetState = currentIndex,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally { width -> width } togetherWith slideOutHorizontally { width -> -width }
                    } else {
                        slideInHorizontally { width -> -width } togetherWith slideOutHorizontally { width -> width }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                label = "QuestionSlide"
            ) { targetIndex ->
                val slideItem = items[targetIndex]
                val slideChoice = userChoices[targetIndex]

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Center: Question Illustration / Image Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 2.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                        colors = CardDefaults.cardColors(containerColor = cardBg)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    if (isDark) {
                                        Brush.verticalGradient(
                                            colors = listOf(Color(0xFF1C1917), Color(0xFF141414))
                                        )
                                    } else {
                                        Brush.verticalGradient(
                                            colors = listOf(Color(0xFFFEF3C7), Color(0xFFFFFBEB))
                                        )
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = slideItem.emoji.ifBlank { "🎯" },
                                    fontSize = 72.sp,
                                    modifier = Modifier.padding(bottom = 6.dp)
                                )
                            }

                            // Speaker Icon in the top right of the card
                            IconButton(
                                onClick = {
                                    tts.speak("${slideItem.prefix} ${slideItem.correctOption} ${slideItem.suffix}")
                                },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(if (isDark) Color(0xFF27272A) else Color.White)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Dinle",
                                    tint = if (isDark) Color.White else PrimaryBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    // Below Image: Clean Question Sentence (No Overflow!)
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = cardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                        shadowElevation = if (isDark) 0.dp else 1.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Doğru kelimeyi seçerek cümleyi tamamla:",
                                fontSize = 13.sp,
                                color = subTextColor,
                                fontWeight = FontWeight.Medium,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // Formatted sentence
                            val filledWord = slideChoice ?: "______"
                            val sentenceText = if (slideItem.suffix.isBlank()) {
                                "${slideItem.prefix} $filledWord"
                            } else {
                                "${slideItem.prefix} $filledWord ${slideItem.suffix}"
                            }

                            Text(
                                text = sentenceText,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp,
                                color = when {
                                    slideChoice == null -> textColor
                                    slideChoice.equals(slideItem.correctOption, ignoreCase = true) -> if (isDark) Color.White else PlayfulGreen
                                    else -> AlertRed
                                },
                                textAlign = TextAlign.Center,
                                lineHeight = 28.sp
                            )

                            // Sentence Turkish translation: Hidden until answered, released after the answer
                            AnimatedVisibility(visible = isAnswered && slideItem.translation.isNotBlank()) {
                                Column {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFF1F5F9),
                                        border = androidx.compose.foundation.BorderStroke(
                                            1.dp,
                                            if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(text = "🇹🇷", fontSize = 16.sp)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = slideItem.translation,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = if (isDark) Color(0xFFE4E4E7) else Color(0xFF334155),
                                                lineHeight = 18.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Option Buttons: Clean, randomized order per question with zero fixed pattern
                    val options = remember(targetIndex, slideItem.optionA, slideItem.optionB) {
                        listOf(slideItem.optionA, slideItem.optionB).shuffled()
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        options.forEachIndexed { optIndex, optionText ->
                            val isThisSelected = slideChoice == optionText
                            val isThisCorrect = optionText.equals(slideItem.correctOption, ignoreCase = true)

                            val trMeaning = remember(optionText, slideItem) {
                                if (isThisCorrect && slideItem.promptHint.isNotBlank()) {
                                    slideItem.promptHint
                                } else {
                                    val lookup = com.example.data.repository.ThemeInlineSentencesRepository.getWordMeaning(optionText)
                                    if (lookup.isNotBlank()) lookup else com.example.data.repository.ActivityDataRepository.getWordTurkishMeaning(optionText)
                                }
                            }

                            val buttonBg = if (isDark) {
                                when {
                                    isThisSelected && isThisCorrect -> Color.White // inverted high contrast!
                                    isThisSelected && !isThisCorrect -> Color(0xFF3B1212)
                                    isAnswered && isThisCorrect -> Color.White
                                    else -> Color(0xFF141414)
                                }
                            } else {
                                when {
                                    isThisSelected && isThisCorrect -> PlayfulGreen
                                    isThisSelected && !isThisCorrect -> AlertRed
                                    isAnswered && isThisCorrect -> Color(0xFFDCFCE7)
                                    else -> Color.White
                                }
                            }

                            val buttonTextColor = if (isDark) {
                                when {
                                    isThisSelected && isThisCorrect -> Color.Black
                                    isThisSelected && !isThisCorrect -> Color(0xFFFCA5A5)
                                    isAnswered && isThisCorrect -> Color.Black
                                    else -> Color.White
                                }
                            } else {
                                when {
                                    isThisSelected && isThisCorrect -> Color.White
                                    isThisSelected && !isThisCorrect -> Color.White
                                    isAnswered && isThisCorrect -> Color(0xFF15803D)
                                    else -> Color(0xFF1E293B)
                                }
                            }

                            val borderColor = if (isDark) {
                                when {
                                    isThisSelected && isThisCorrect -> Color.White
                                    isThisSelected && !isThisCorrect -> AlertRed
                                    isAnswered && isThisCorrect -> Color.White
                                    else -> Color(0xFF333333)
                                }
                            } else {
                                when {
                                    isThisSelected && isThisCorrect -> PlayfulGreen
                                    isThisSelected && !isThisCorrect -> AlertRed
                                    isAnswered && isThisCorrect -> PlayfulGreen
                                    else -> Color(0xFFCBD5E1)
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = buttonBg,
                                shadowElevation = if (isDark) 0.dp else 2.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 64.dp)
                                    .border(
                                        width = if (isThisSelected || (isAnswered && isThisCorrect)) 2.dp else 1.dp,
                                        color = borderColor,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .clickable {
                                        userChoices[targetIndex] = optionText
                                        tts.speak(optionText)
                                        if (isThisCorrect) {
                                            SoundEffectsHelper.playCorrectSound()
                                        } else {
                                            SoundEffectsHelper.playWrongSound()
                                        }
                                    }
                                    .testTag("inline_option_${targetIndex}_$optIndex")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        if (isThisSelected && isThisCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = buttonTextColor,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                        } else if (isThisSelected && !isThisCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = null,
                                                tint = buttonTextColor,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                        }

                                        Text(
                                            text = optionText,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp,
                                            color = buttonTextColor,
                                            textAlign = TextAlign.Center,
                                            softWrap = true
                                        )
                                    }

                                    if (isAnswered && trMeaning.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "($trMeaning)",
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = buttonTextColor.copy(alpha = 0.85f),
                                            textAlign = TextAlign.Center,
                                            softWrap = true
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Feedback helper with high contrast, prominent target word, and prompt explanation
                    AnimatedVisibility(visible = isAnswered) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isDark) {
                                if (isCorrect) Color(0xFF064E3B) else Color(0xFF450A0A)
                            } else {
                                if (isCorrect) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)
                            },
                            border = androidx.compose.foundation.BorderStroke(
                                2.dp,
                                if (isCorrect) (if (isDark) Color(0xFF34D399) else PlayfulGreen) else AlertRed
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isCorrect) "✓ Harika! Doğru kelime: " else "✗ Yanlış! Doğru kelime: ",
                                        color = if (isCorrect) (if (isDark) Color(0xFF6EE7B7) else Color(0xFF166534)) else (if (isDark) Color(0xFFFCA5A5) else AlertRed),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                    Text(
                                        text = slideItem.correctOption,
                                        color = if (isCorrect) (if (isDark) Color.White else Color(0xFF14532D)) else (if (isDark) Color.White else Color(0xFF991B1B)),
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 16.sp
                                    )
                                }
                                if (slideItem.promptHint.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "💡 Anlamı: ${slideItem.promptHint}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isCorrect) (if (isDark) Color(0xFFA7F3D0) else Color(0xFF15803D)) else (if (isDark) Color(0xFFFECACA) else Color(0xFFB91C1C))
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom: Next Question Button (Clear and Prominent, respects system bottom navigation bar insets)
            Surface(
                color = cardBg,
                border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                shadowElevation = if (isDark) 0.dp else 6.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentIndex > 0) {
                        IconButton(
                            onClick = { currentIndex-- },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Önceki",
                                tint = textColor
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.size(48.dp))
                    }

                    Button(
                        onClick = {
                            if (currentIndex < items.size - 1) {
                                currentIndex++
                            } else {
                                showRewardDialog = true
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .padding(horizontal = 8.dp)
                            .testTag("inline_next_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color.White else if (currentIndex == items.size - 1) SunnyYellow else PrimaryBlue,
                            contentColor = if (isDark) Color.Black else if (currentIndex == items.size - 1) Color(0xFF78350F) else Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = if (currentIndex == items.size - 1) "Tamamla ⭐" else "Sonraki Soru ➡️",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            if (currentIndex < items.size - 1) {
                                currentIndex++
                            } else {
                                showRewardDialog = true
                            }
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Sonraki",
                            tint = textColor
                        )
                    }
                }
            }
        }
    }
}
