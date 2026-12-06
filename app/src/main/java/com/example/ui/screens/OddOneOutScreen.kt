package com.example.ui.screens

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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnglishUnit
import com.example.data.model.OddOneExercise
import com.example.data.model.UserStats
import com.example.data.repository.ActivityDataRepository
import com.example.ui.components.AppGameHeader
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.util.TtsHelper

import com.example.ui.theme.LocalIsDarkMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OddOneOutScreen(
    unit: EnglishUnit,
    stats: UserStats,
    onFinish: (xp: Int, stars: Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val tts = remember { TtsHelper(context) }
    val isDark = LocalIsDarkMode.current

    val exercises = remember(unit) {
        ActivityDataRepository.getOddOneOutExercises(unit)
    }

    val screenBg = if (isDark) Color(0xFF000000) else Color.White
    val cardBg = if (isDark) Color(0xFF141414) else Color(0xFFFBFDFF)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    // User selections map: exerciseId -> selectedWordIndex
    val userSelections = remember { mutableStateMapOf<String, Int>() }
    var showRewardDialog by remember { mutableStateOf(false) }

    val completedCount = userSelections.filter { entry ->
        val ex = exercises.find { it.id == entry.key }
        ex != null && ex.oddWordIndex == entry.value
    }.size

    if (showRewardDialog) {
        RewardCelebrationDialog(
            earnedXp = 40,
            earnedStars = 5,
            title = "Harika İnceleme! 🔍",
            subtitle = "$completedCount / ${exercises.size} soruda farklı kelimeyi doğru tespit ettin!",
            onContinue = {
                onFinish(40, 5)
            },
            onPlayAgain = {
                userSelections.clear()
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
            val oddStep = stats.activityProgress["${unit.id}_ODD_ONE_OUT"] ?: 0
            AppGameHeader(
                title = "Circle the Odd One",
                subtitle = "Farklı Olan Kelimeyi Bul • Adım $oddStep/2",
                stats = stats,
                onBackClick = onBackClick,
                onToggleTheme = onToggleTheme
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Banner matching Picture 2: "3 Circle the odd one."
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isDark) Color(0xFF1E1E1E) else Color(0xFF00A0E9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "3",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 18.sp,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Circle the odd one.",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                itemsIndexed(exercises) { index, exercise ->
                    OddOneCard(
                        exercise = exercise,
                        selectedIndex = userSelections[exercise.id],
                        onSelect = { wordIdx, wordText ->
                            userSelections[exercise.id] = wordIdx
                            tts.speak(wordText)
                            if (wordIdx == exercise.oddWordIndex) {
                                com.example.util.SoundEffectsHelper.playCorrectSound()
                            } else {
                                com.example.util.SoundEffectsHelper.playWrongSound()
                            }
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { showRewardDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("odd_one_finish_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color.White else PlayfulGreen,
                            contentColor = if (isDark) Color.Black else Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "Sonuçları Gör ve Yıldızları Topla ⭐",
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OddOneCard(
    exercise: OddOneExercise,
    selectedIndex: Int?,
    onSelect: (Int, String) -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color(0xFFFBFDFF)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val isCorrect = selectedIndex == exercise.oddWordIndex
    val isAnswered = selectedIndex != null

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Line Number
                Text(
                    text = "${exercise.lineNumber}.",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = if (isDark) Color.White else Color(0xFFD946EF),
                    modifier = Modifier.padding(end = 10.dp)
                )

                // The 4 word chips
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    exercise.words.forEachIndexed { idx, word ->
                        val isThisWordSelected = selectedIndex == idx
                        val isThisTheOddOne = idx == exercise.oddWordIndex

                        val chipBg = if (isDark) {
                            when {
                                isThisWordSelected && isThisTheOddOne -> Color.White // inverted high-contrast
                                isThisWordSelected && !isThisTheOddOne -> Color(0xFF3B1212)
                                else -> Color(0xFF27272A)
                            }
                        } else {
                            when {
                                isThisWordSelected && isThisTheOddOne -> Color(0xFFDCFCE7)
                                isThisWordSelected && !isThisTheOddOne -> Color(0xFFFEE2E2)
                                else -> Color(0xFFFBBF24)
                            }
                        }

                        val chipBorder = if (isDark) {
                            when {
                                isThisWordSelected && isThisTheOddOne -> Color.White
                                isThisWordSelected && !isThisTheOddOne -> AlertRed
                                else -> Color(0xFF404040)
                            }
                        } else {
                            when {
                                isThisWordSelected && isThisTheOddOne -> PlayfulGreen
                                isThisWordSelected && !isThisTheOddOne -> AlertRed
                                else -> Color(0xFFE2E8F0)
                            }
                        }

                        val chipTextColor = if (isDark) {
                            when {
                                isThisWordSelected && isThisTheOddOne -> Color.Black // inverted high-contrast
                                isThisWordSelected && !isThisTheOddOne -> AlertRed
                                else -> Color.White
                            }
                        } else {
                            when {
                                isThisWordSelected && isThisTheOddOne -> Color(0xFF166534)
                                isThisWordSelected && !isThisTheOddOne -> AlertRed
                                else -> Color(0xFF1E293B)
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = chipBg,
                            modifier = Modifier
                                .border(
                                    width = if (isThisWordSelected) 2.5.dp else 1.dp,
                                    color = chipBorder,
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    onSelect(idx, word)
                                }
                                .testTag("odd_chip_${exercise.lineNumber}_$idx")
                        ) {
                            Text(
                                text = word,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = chipTextColor,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // Explanation helper with high contrast and prominent target word
            AnimatedVisibility(visible = isAnswered) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) {
                        if (isCorrect) Color(0xFF064E3B) else Color(0xFF450A0A)
                    } else {
                        if (isCorrect) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)
                    },
                    border = androidx.compose.foundation.BorderStroke(
                        2.dp,
                        if (isCorrect) (if (isDark) Color(0xFF34D399) else PlayfulGreen) else AlertRed
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isCorrect) "✓ Harika! " else "✗ Farklı Kelime: ",
                            fontWeight = FontWeight.Bold,
                            color = if (isCorrect) (if (isDark) Color(0xFF6EE7B7) else Color(0xFF166534)) else (if (isDark) Color(0xFFFCA5A5) else AlertRed),
                            fontSize = 13.sp
                        )
                        Text(
                            text = exercise.explanation,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isCorrect) (if (isDark) Color.White else Color(0xFF14532D)) else (if (isDark) Color.White else Color(0xFF991B1B)),
                            lineHeight = 18.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
