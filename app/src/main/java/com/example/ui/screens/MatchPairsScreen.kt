package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnglishUnit
import com.example.data.model.MatchPairItem
import com.example.data.model.UserStats
import com.example.data.repository.ActivityDataRepository
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.LocalIsDarkMode
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.util.SoundEffectsHelper
import com.example.util.TtsHelper
import kotlinx.coroutines.delay

@Composable
fun MatchPairsScreen(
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
    val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.MATCH_PAIRS, unit)
    val savedStep = stats.activityProgress["${unit.id}_${com.example.data.model.ActivityType.MATCH_PAIRS.name}"] ?: 0
    val currentStep = (savedStep + 1).coerceIn(1, maxSteps)

    val totalRounds = if (isLevel10OrGrade12) 8 else 4
    val pairsPerRound = 6

    var currentRound by remember { mutableIntStateOf(1) }
    var roundData by remember(unit, currentRound, currentStep) {
        mutableStateOf(ActivityDataRepository.getSplitMatchPairs(unit, pairsPerRound, currentRound, currentStep))
    }

    var selectedItem by remember { mutableStateOf<MatchPairItem?>(null) }
    val matchedKeys = remember { mutableStateListOf<String>() }
    var mismatchPair by remember { mutableStateOf<Pair<String, String>?>(null) }
    var showRewardDialog by remember { mutableStateOf(false) }

    // Overall progress across rounds (total 48 pairs for Level 10, 24 for others)
    val totalPairsOverall = totalRounds * pairsPerRound
    val completedOverall = (currentRound - 1) * pairsPerRound + matchedKeys.size
    val overallProgress = completedOverall.toFloat() / totalPairsOverall.toFloat()

    // Handle round completion: automatically advance until all rounds are finished
    LaunchedEffect(matchedKeys.size) {
        if (matchedKeys.size >= pairsPerRound) {
            delay(500)
            if (currentRound < totalRounds) {
                currentRound++
                matchedKeys.clear()
                selectedItem = null
                mismatchPair = null
                roundData = ActivityDataRepository.getSplitMatchPairs(unit, pairsPerRound, currentRound, currentStep)
            } else {
                showRewardDialog = true
            }
        }
    }

    // Reset mismatch highlight after short delay
    LaunchedEffect(mismatchPair) {
        if (mismatchPair != null) {
            delay(650)
            mismatchPair = null
        }
    }

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFFFFFFF)
    val cardDefaultBg = if (isDark) Color(0xFF141414) else Color(0xFFFFFFFF)
    val cardDefaultBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val headerSubColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    if (showRewardDialog) {
        val rewardTitle = if (isLevel10OrGrade12) {
            if (currentStep >= maxSteps) "Tebrikler! Altın Taç Kazandın! 👑" else "8 Tur Tamamlandı! 🧩"
        } else {
            "4 Tur Tamamlandı! 🧩"
        }
        val rewardSubtitle = if (isLevel10OrGrade12) {
            "Adım $currentStep / $maxSteps • Toplamda 48 kelime çiftini iki sütunda başarıyla eşleştirdin!"
        } else {
            "Toplamda 24 kelime çiftini iki sütunda başarıyla eşleştirdin!"
        }

        RewardCelebrationDialog(
            earnedXp = 50,
            earnedStars = 5,
            title = rewardTitle,
            subtitle = rewardSubtitle,
            onContinue = {
                onFinish(50, 5)
            },
            onPlayAgain = {
                currentRound = 1
                matchedKeys.clear()
                selectedItem = null
                mismatchPair = null
                roundData = ActivityDataRepository.getSplitMatchPairs(unit, pairsPerRound, 1)
                showRewardDialog = false
            }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
                .navigationBarsPadding()
                .padding(bottom = 12.dp)
        ) {
            // Header with Close, Progress Bar, Adım Badge, and Round Badge
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("match_pairs_back")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Kapat",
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

                if (isLevel10OrGrade12) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF3F3F46) else Color(0xFFBFDBFE)),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text(
                            text = "🐾 Adım $currentStep / $maxSteps",
                            color = if (isDark) Color.White else PrimaryBlue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                LinearProgressIndicator(
                    progress = { overallProgress },
                    modifier = Modifier
                        .weight(1f)
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = if (isDark) Color.White else PrimaryBlue,
                    trackColor = if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.width(10.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                ) {
                    Text(
                        text = "Tur $currentRound / $totalRounds",
                        color = if (isDark) Color.White else PrimaryBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Headline & Info
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Kelime Çiftlerini Eşleştir",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = textColor,
                    fontSize = 20.sp
                )

                Text(
                    text = "${matchedKeys.size} / $pairsPerRound Eşleşme",
                    color = if (isDark) Color(0xFFCBD5E1) else PlayfulGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            Text(
                text = "Soldaki Türkçe kelimeyi sağdaki İngilizce karşılığıyla eşleştir (6 Çift):",
                color = headerSubColor,
                fontSize = 13.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Two-Column Content with 6 cards on Left (Turkish) and 6 cards on Right (English)
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Left Column: Turkish Words (6 items)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    roundData.turkishItems.forEach { card ->
                        val isMatched = matchedKeys.contains(card.matchKey)
                        val isSelected = selectedItem?.id == card.id
                        val isMismatch = mismatchPair?.first == card.id || mismatchPair?.second == card.id

                        val borderColor by animateColorAsState(
                            targetValue = when {
                                isMatched -> if (isDark) Color.White else PlayfulGreen
                                isMismatch -> AlertRed
                                isSelected -> if (isDark) Color.White else PrimaryBlue
                                else -> cardDefaultBorder
                            },
                            label = "trBorder"
                        )

                        val cardBg by animateColorAsState(
                            targetValue = when {
                                isMatched -> if (isDark) Color(0xFF262626) else Color(0xFFF0FDF4)
                                isMismatch -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2)
                                isSelected -> if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                                else -> cardDefaultBg
                            },
                            label = "trBg"
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = cardBg,
                            shadowElevation = if (isDark || isMatched) 0.dp else 1.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 60.dp)
                                .border(
                                    width = if (isSelected || isMatched || isMismatch) 2.dp else 1.dp,
                                    color = borderColor,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable(enabled = !isMatched) {
                                    handleCardClick(
                                        card = card,
                                        selectedItem = selectedItem,
                                        tts = tts,
                                        onSelect = { selectedItem = it },
                                        onMatch = { key ->
                                            matchedKeys.add(key)
                                            SoundEffectsHelper.playCorrectSound()
                                            selectedItem = null
                                        },
                                        onMismatch = { pair ->
                                            mismatchPair = pair
                                            SoundEffectsHelper.playWrongSound()
                                            selectedItem = null
                                        }
                                    )
                                }
                                .testTag("match_card_tr_${card.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (isMatched) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = if (isDark) Color.White else PlayfulGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                }
                                Text(
                                    text = card.text,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isMatched) {
                                        if (isDark) Color(0xFFA1A1AA) else PlayfulGreen
                                    } else textColor,
                                    textAlign = TextAlign.Center,
                                    softWrap = true
                                )
                            }
                        }
                    }
                }

                // Right Column: English Words (6 items, shuffled vertically)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    roundData.englishItems.forEach { card ->
                        val isMatched = matchedKeys.contains(card.matchKey)
                        val isSelected = selectedItem?.id == card.id
                        val isMismatch = mismatchPair?.first == card.id || mismatchPair?.second == card.id

                        val borderColor by animateColorAsState(
                            targetValue = when {
                                isMatched -> if (isDark) Color.White else PlayfulGreen
                                isMismatch -> AlertRed
                                isSelected -> if (isDark) Color.White else PrimaryBlue
                                else -> cardDefaultBorder
                            },
                            label = "enBorder"
                        )

                        val cardBg by animateColorAsState(
                            targetValue = when {
                                isMatched -> if (isDark) Color(0xFF262626) else Color(0xFFF0FDF4)
                                isMismatch -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2)
                                isSelected -> if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                                else -> cardDefaultBg
                            },
                            label = "enBg"
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = cardBg,
                            shadowElevation = if (isDark || isMatched) 0.dp else 1.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 60.dp)
                                .border(
                                    width = if (isSelected || isMatched || isMismatch) 2.dp else 1.dp,
                                    color = borderColor,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable(enabled = !isMatched) {
                                    handleCardClick(
                                        card = card,
                                        selectedItem = selectedItem,
                                        tts = tts,
                                        onSelect = { selectedItem = it },
                                        onMatch = { key ->
                                            matchedKeys.add(key)
                                            SoundEffectsHelper.playCorrectSound()
                                            selectedItem = null
                                        },
                                        onMismatch = { pair ->
                                            mismatchPair = pair
                                            SoundEffectsHelper.playWrongSound()
                                            selectedItem = null
                                        }
                                    )
                                }
                                .testTag("match_card_en_${card.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (isMatched) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = if (isDark) Color.White else PlayfulGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                }
                                Text(
                                    text = card.text,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isMatched) {
                                        if (isDark) Color(0xFFA1A1AA) else PlayfulGreen
                                    } else textColor,
                                    textAlign = TextAlign.Center,
                                    softWrap = true
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun handleCardClick(
    card: MatchPairItem,
    selectedItem: MatchPairItem?,
    tts: TtsHelper,
    onSelect: (MatchPairItem?) -> Unit,
    onMatch: (String) -> Unit,
    onMismatch: (Pair<String, String>) -> Unit
) {
    if (card.isEnglish) {
        tts.speak(card.text)
    }

    if (selectedItem == null) {
        onSelect(card)
    } else {
        val first = selectedItem
        if (first.id == card.id) {
            onSelect(null)
        } else if (first.matchKey == card.matchKey && first.isEnglish != card.isEnglish) {
            // Match found!
            if (!first.isEnglish && card.isEnglish) {
                tts.speak(card.text)
            } else if (first.isEnglish) {
                tts.speak(first.text)
            }
            onMatch(card.matchKey)
        } else {
            // Mismatch
            onMismatch(Pair(first.id, card.id))
        }
    }
}
