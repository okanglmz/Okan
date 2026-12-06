package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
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
import com.example.data.model.DefinitionItem
import com.example.data.model.EnglishUnit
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

/**
 * 3. Activity: Kelime Tanımıyla Eşleştirme (Match with Definitions)
 * - 5 words & 5 definitions (A, B, C, D, E) per round.
 * - Tur 0 / 4: 4 rounds total to complete the activity.
 * - Adım 0 / 10 progression tracked by UserProgressManager.
 * - Each adım contains mixed words from the theme's 50 words.
 * - Automatic page advance when all 5 pairs in a round are matched (like Match the Pairs).
 * - Full pedagogical explanation shown whenever a mistake / mismatch occurs.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MatchDefinitionsScreen(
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
    val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(com.example.data.model.ActivityType.MATCH_DEFINITIONS, unit)
    val savedStep = stats.activityProgress["${unit.id}_${com.example.data.model.ActivityType.MATCH_DEFINITIONS.name}"] ?: 0
    val currentStep = (savedStep + 1).coerceIn(1, maxSteps)

    val totalRounds = if (isLevel10OrGrade12) 10 else 4
    val pairsPerRound = 5

    var currentRound by remember { mutableIntStateOf(1) }
    var roundData by remember(unit, currentStep, currentRound) {
        mutableStateOf(ActivityDataRepository.getDefinitionMatchRound(unit, currentStep, currentRound))
    }

    // Interactive Selection State
    // User can select a Word first, then tap a Definition (or select Definition first, then tap Word)
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var selectedDefinitionLetter by remember { mutableStateOf<String?>(null) }

    // Matched words in current round (stores English words)
    val matchedWords = remember { mutableStateListOf<String>() }

    // Mismatch state for visual shake/red highlight and mistake explanation
    var mismatchPair by remember { mutableStateOf<Pair<String, String>?>(null) } // Pair(word, definitionLetter)
    var mistakeExplanation by remember { mutableStateOf<String?>(null) }

    var showRewardDialog by remember { mutableStateOf(false) }

    // Overall progress across 4 rounds (total 20 pairs)
    val totalPairsOverall = totalRounds * pairsPerRound
    val completedOverall = (currentRound - 1) * pairsPerRound + matchedWords.size
    val overallProgress = completedOverall.toFloat() / totalPairsOverall.toFloat()

    // Handle round completion: automatically advance until all 4 rounds are finished
    LaunchedEffect(matchedWords.size) {
        if (matchedWords.size >= pairsPerRound) {
            delay(650)
            if (currentRound < totalRounds) {
                currentRound++
                matchedWords.clear()
                selectedWord = null
                selectedDefinitionLetter = null
                mismatchPair = null
                mistakeExplanation = null
                roundData = ActivityDataRepository.getDefinitionMatchRound(unit, currentStep, currentRound)
            } else {
                showRewardDialog = true
            }
        }
    }

    // Reset mismatch highlight after short delay
    LaunchedEffect(mismatchPair) {
        if (mismatchPair != null) {
            delay(800)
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
            if (currentStep >= maxSteps) "Tebrikler! Altın Taç Kazandın! 👑" else "10 Tur Tamamlandı! 📖"
        } else {
            "4 Tur Tamamlandı! 📖"
        }
        val rewardSubtitle = if (isLevel10OrGrade12) {
            "Adım $currentStep / $maxSteps • Toplamda 50 akademik kelimeyi tanımlarıyla başarıyla eşleştirdin!"
        } else {
            "Harika! Toplamda 20 akademik kelimeyi tanımlarıyla başarıyla eşleştirdin. Adım ilerlemen kaydedildi!"
        }

        RewardCelebrationDialog(
            earnedXp = 60,
            earnedStars = 5,
            title = rewardTitle,
            subtitle = rewardSubtitle,
            onContinue = {
                onFinish(60, 5)
            },
            onPlayAgain = {
                currentRound = 1
                matchedWords.clear()
                selectedWord = null
                selectedDefinitionLetter = null
                mismatchPair = null
                mistakeExplanation = null
                roundData = ActivityDataRepository.getDefinitionMatchRound(unit, currentStep, 1)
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
            // Header with Close, Theme Toggle, Linear Progress, and Round Badge (Tur 0/4)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("match_definitions_back")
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

                // Tur Badge (Tur 1 / 4)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF),
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF3F3F46) else Color(0xFFBFDBFE))
                ) {
                    Text(
                        text = "Tur $currentRound / $totalRounds",
                        color = if (isDark) Color.White else PrimaryBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Adım Badge
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) Color(0xFF2E2207) else Color(0xFFFEF3C7),
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF78350F) else Color(0xFFFDE68A))
                ) {
                    Text(
                        text = "🐾 Adım $currentStep / $maxSteps",
                        color = if (isDark) Color(0xFFFBBF24) else Color(0xFFB45309),
                        fontWeight = FontWeight.ExtraBold,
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
                    text = "Kelimeyi Tanımıyla Eşleştir",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = textColor,
                    fontSize = 19.sp
                )

                Text(
                    text = "${matchedWords.size} / $pairsPerRound Eşleşme",
                    color = if (isDark) Color(0xFFCBD5E1) else PlayfulGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            Text(
                text = "Yukarıdan kelimeyi, aşağıdan uygun tanımı (A-E) seçerek eşleştir:",
                color = headerSubColor,
                fontSize = 13.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 1. TOP WORD BANK: 5 Words pills (Compact Wrap / Flow Row)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isDark) Color(0xFF18181B) else Color(0xFFF8FAFC),
                    border = androidx.compose.foundation.BorderStroke(1.dp, cardDefaultBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 6.dp)
                        ) {
                            Text(text = "🔤", fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Kelime Havuzu (5 Kelime):",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.5.sp,
                                color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)
                            )
                        }

                        // Compact Word Pills in flexible FlowRow with center alignment and 8dp gap
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            roundData.words.forEach { word ->
                                WordPill(
                                    word = word,
                                    isMatched = matchedWords.contains(word),
                                    isSelected = selectedWord == word,
                                    isMismatch = mismatchPair?.first == word,
                                    isDark = isDark,
                                    onClick = {
                                        tts.speak(word)
                                        if (selectedDefinitionLetter != null) {
                                            // A definition is already selected, try to match!
                                            val defItem = roundData.definitions.firstOrNull { it.letter == selectedDefinitionLetter }
                                            if (defItem != null) {
                                                checkMatch(
                                                    word = word,
                                                    defItem = defItem,
                                                    roundData = roundData,
                                                    tts = tts,
                                                    onMatch = {
                                                        matchedWords.add(word)
                                                        selectedWord = null
                                                        selectedDefinitionLetter = null
                                                        mistakeExplanation = null
                                                    },
                                                    onMismatch = { pair, explanation ->
                                                        mismatchPair = pair
                                                        mistakeExplanation = explanation
                                                        selectedWord = null
                                                        selectedDefinitionLetter = null
                                                    }
                                                )
                                            }
                                        } else {
                                            // Toggle selection
                                            selectedWord = if (selectedWord == word) null else word
                                        }
                                    }
                                )
                            }
                        }
                    }
                }

                // 2. MISTAKE EXPLANATION BOX (Pedagogical feedback when there's an error)
                AnimatedVisibility(
                    visible = mistakeExplanation != null,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, AlertRed),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("definition_mistake_explanation")
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = AlertRed,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Yanlış Eşleşme! Doğru Tanım Bilgisi:",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = AlertRed
                                    )
                                }
                                IconButton(
                                    onClick = { mistakeExplanation = null },
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Kapat",
                                        tint = AlertRed,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = mistakeExplanation ?: "",
                                fontSize = 13.sp,
                                color = if (isDark) Color(0xFFFCA5A5) else Color(0xFF991B1B),
                                lineHeight = 19.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // 3. DEFINITIONS LIST: 5 Definitions labeled A, B, C, D, E
                Text(
                    text = "Tanımlar (A - E):",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)
                )

                roundData.definitions.forEach { defItem ->
                    val isMatched = matchedWords.contains(defItem.word)
                    val isSelected = selectedDefinitionLetter == defItem.letter
                    val isMismatch = mismatchPair?.second == defItem.letter

                    val borderColor by animateColorAsState(
                        targetValue = when {
                            isMatched -> if (isDark) Color.White else PlayfulGreen
                            isMismatch -> AlertRed
                            isSelected -> if (isDark) Color.White else PrimaryBlue
                            else -> cardDefaultBorder
                        },
                        label = "defBorder"
                    )

                    val cardBg by animateColorAsState(
                        targetValue = when {
                            isMatched -> if (isDark) Color(0xFF1B2E21) else Color(0xFFF0FDF4)
                            isMismatch -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2)
                            isSelected -> if (isDark) Color(0xFF1E293B) else Color(0xFFEFF6FF)
                            else -> cardDefaultBg
                        },
                        label = "defBg"
                    )

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = cardBg,
                        border = androidx.compose.foundation.BorderStroke(
                            width = if (isSelected || isMatched || isMismatch) 2.dp else 1.dp,
                            color = borderColor
                        ),
                        shadowElevation = if (isDark || isMatched) 0.dp else 1.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isMatched) {
                                if (selectedWord != null) {
                                    // A word is already selected, try to match!
                                    checkMatch(
                                        word = selectedWord!!,
                                        defItem = defItem,
                                        roundData = roundData,
                                        tts = tts,
                                        onMatch = {
                                            matchedWords.add(selectedWord!!)
                                            selectedWord = null
                                            selectedDefinitionLetter = null
                                            mistakeExplanation = null
                                        },
                                        onMismatch = { pair, explanation ->
                                            mismatchPair = pair
                                            mistakeExplanation = explanation
                                            selectedWord = null
                                            selectedDefinitionLetter = null
                                        }
                                    )
                                } else {
                                    // Select definition
                                    selectedDefinitionLetter = if (selectedDefinitionLetter == defItem.letter) null else defItem.letter
                                    tts.speak(defItem.definition)
                                }
                            }
                            .testTag("definition_card_${defItem.letter}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Letter badge A, B, C, D, E
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isMatched -> if (isDark) Color.White else PlayfulGreen
                                            isMismatch -> AlertRed
                                            isSelected -> if (isDark) Color.White else PrimaryBlue
                                            else -> if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isMatched) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = if (isDark) Color.Black else Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                } else {
                                    Text(
                                        text = defItem.letter,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 16.sp,
                                        color = if (isSelected || isMismatch) Color.White else if (isDark) Color.White else Color(0xFF334155)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = defItem.definition,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (isMatched) {
                                        if (isDark) Color(0xFFA1A1AA) else Color(0xFF15803D)
                                    } else textColor
                                )

                                if (isMatched) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (isDark) Color(0xFF27272A) else Color(0xFFDCFCE7)
                                    ) {
                                        Text(
                                            text = "✓ Eşleşti: ${defItem.word}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D),
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            IconButton(
                                onClick = { tts.speak(defItem.definition) },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Seslendir",
                                    tint = if (isDark) Color(0xFFA1A1AA) else Color(0xFF94A3B8),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun WordPill(
    word: String,
    isMatched: Boolean,
    isSelected: Boolean,
    isMismatch: Boolean,
    isDark: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    // Normal: Light gray / pastel background, rounded 20dp, subtle border
    val normalBg = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
    val normalBorder = if (isDark) Color(0xFF3F3F46) else Color(0xFFE2E8F0)
    val normalTextColor = if (isDark) Color.White else Color(0xFF1E293B)

    val chipBg by animateColorAsState(
        targetValue = when {
            isMatched -> if (isDark) Color(0xFF14532D) else Color(0xFFDCFCE7)
            isMismatch -> if (isDark) Color(0xFF7F1D1D) else Color(0xFFFEE2E2)
            isSelected -> if (isDark) Color.White else PrimaryBlue
            else -> normalBg
        },
        label = "chipBg"
    )

    val chipBorder by animateColorAsState(
        targetValue = when {
            isMatched -> if (isDark) Color(0xFF22C55E) else PlayfulGreen
            isMismatch -> AlertRed
            isSelected -> if (isDark) Color.White else PrimaryBlue
            else -> normalBorder
        },
        label = "chipBorder"
    )

    val chipTextColor by animateColorAsState(
        targetValue = when {
            isMatched -> if (isDark) Color(0xFF86EFAC) else Color(0xFF15803D)
            isMismatch -> AlertRed
            isSelected -> if (isDark) Color.Black else Color.White
            else -> normalTextColor
        },
        label = "chipTextColor"
    )

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = chipBg,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected || isMismatch) 1.5.dp else 1.dp,
            color = chipBorder
        ),
        shadowElevation = if (isSelected) 2.dp else 0.dp,
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(enabled = !isMatched, onClick = onClick)
            .testTag("word_pill_$word")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isMatched) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = chipTextColor,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = word,
                fontSize = 13.5.sp,
                fontWeight = if (isSelected || isMatched) FontWeight.Bold else FontWeight.SemiBold,
                color = chipTextColor,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Checks if the selected word matches the definition item.
 * If correct, plays sound and triggers match.
 * If incorrect, provides explanation:
 *   "X kelimesinin anlamı: [Doğru Tanımı].
 *    Seçtiğin [Letter] şıkkındaki tanım ise Y kelimesine aittir: [Y Tanımı]."
 */
private fun checkMatch(
    word: String,
    defItem: DefinitionItem,
    roundData: com.example.data.model.DefinitionMatchRound,
    tts: TtsHelper,
    onMatch: () -> Unit,
    onMismatch: (pair: Pair<String, String>, explanation: String) -> Unit
) {
    if (defItem.word.equals(word, ignoreCase = true)) {
        // Correct match!
        SoundEffectsHelper.playCorrectSound()
        tts.speak(word)
        onMatch()
    } else {
        // Mismatch!
        SoundEffectsHelper.playWrongSound()
        val correctDefForWord = roundData.definitions.firstOrNull { it.word.equals(word, ignoreCase = true) }
        val correctWordForChosenDef = defItem.word

        val wordExp = roundData.wordExplanations[word] ?: "\"$word\": ${correctDefForWord?.definition ?: ""}"
        val chosenExp = roundData.wordExplanations[correctWordForChosenDef] ?: "\"$correctWordForChosenDef\": ${defItem.definition}"

        val fullExplanation = buildString {
            append("• $wordExp\n")
            append("• Seçilen ${defItem.letter} şıkkı ise \"$correctWordForChosenDef\" kelimesinin tanımıdır:\n  ${defItem.definition}")
        }

        onMismatch(Pair(word, defItem.letter), fullExplanation)
    }
}
