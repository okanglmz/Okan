package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnglishUnit
import com.example.data.model.PictureWordItem
import com.example.data.model.PictureWordRound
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
fun PictureWordMatchScreen(
    unit: EnglishUnit,
    stats: UserStats,
    onFinish: (stars: Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val tts = remember { TtsHelper(context) }
    val isDark = LocalIsDarkMode.current

    val rounds: List<PictureWordRound> = remember(unit) {
        ActivityDataRepository.getPictureWordRounds(unit)
    }

    var currentRoundIndex by remember { mutableIntStateOf(0) }
    val currentRound = rounds.getOrNull(currentRoundIndex)

    // Matched items in current round (identified by PictureWordItem.id)
    val matchedItemIds = remember(currentRoundIndex) { mutableStateListOf<String>() }

    // Selection states
    var selectedPictureId by remember(currentRoundIndex) { mutableStateOf<String?>(null) }
    var selectedWordId by remember(currentRoundIndex) { mutableStateOf<String?>(null) }
    var mismatchPair by remember(currentRoundIndex) { mutableStateOf<Pair<String, String>?>(null) }

    var showRewardDialog by remember { mutableStateOf(false) }

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardDefaultBg = if (isDark) Color(0xFF141414) else Color.White
    val cardDefaultBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    // Clear mismatch highlighting after 600ms
    LaunchedEffect(mismatchPair) {
        if (mismatchPair != null) {
            delay(600)
            mismatchPair = null
        }
    }

    // Check if current round completed
    val isRoundComplete = currentRound != null && matchedItemIds.size == currentRound.pictureItems.size

    if (showRewardDialog) {
        RewardCelebrationDialog(
            earnedXp = 0,
            earnedStars = 5,
            title = "Harikasın! Tebrikler! 🎉",
            subtitle = "${rounds.size} turun tamamını başarıyla eşleştirdin!",
            onContinue = {
                onFinish(5)
            },
            onPlayAgain = {
                currentRoundIndex = 0
                matchedItemIds.clear()
                selectedPictureId = null
                selectedWordId = null
                showRewardDialog = false
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        // Top Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = if (isDark) Color(0xFF121212) else Color.White,
            shadowElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("picture_word_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Kapat",
                            tint = if (isDark) Color.White else Color(0xFF1E293B)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(
                            text = "Resim - Kelime Eşleştirme",
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = textColor
                        )
                        Text(
                            text = "Görseli altındaki doğru kelimeyle eşleştir",
                            fontSize = 12.sp,
                            color = subTextColor
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (onToggleTheme != null) {
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                                .testTag("picture_word_theme_toggle")
                        ) {
                            Text(text = if (isDark) "☀️" else "🌙", fontSize = 15.sp)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                    }

                    // Round Badge
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = "Tur ${currentRoundIndex + 1} / ${rounds.size}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = if (isDark) Color.White else PrimaryBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        // Progress Bar (dynamic based on rounds.size)
        val roundItemCount = (currentRound?.pictureItems?.size ?: 6).toFloat()
        val overallProgress = if (rounds.isNotEmpty()) {
            (currentRoundIndex.toFloat() + (matchedItemIds.size.toFloat() / roundItemCount)) / rounds.size.toFloat()
        } else 0f
        LinearProgressIndicator(
            progress = { overallProgress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp),
            color = if (isDark) Color.White else PlayfulGreen,
            trackColor = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0),
            strokeCap = StrokeCap.Round
        )

        if (currentRound != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Round Title & Status
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "1. Yukarıdan bir resim seçin:",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = textColor
                    )
                    Text(
                        text = "${matchedItemIds.size} / ${currentRound.pictureItems.size} Eşleşti",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (matchedItemIds.size == currentRound.pictureItems.size) PlayfulGreen else subTextColor
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // TOP/CENTER: 6 Picture Cards in flexible rows (Auto-sizing without fixed container height)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentRound.pictureItems.chunked(3).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { picItem ->
                                val isMatched = matchedItemIds.contains(picItem.id)
                                val isSelected = selectedPictureId == picItem.id
                                val isMismatch = mismatchPair?.first == picItem.id || mismatchPair?.second == picItem.id

                                val borderColor by animateColorAsState(
                                    targetValue = when {
                                        isMatched -> if (isDark) Color.White else PlayfulGreen
                                        isMismatch -> AlertRed
                                        isSelected -> if (isDark) Color.White else PrimaryBlue
                                        else -> cardDefaultBorder
                                    },
                                    label = "picBorder"
                                )

                                val cardBg by animateColorAsState(
                                    targetValue = when {
                                        isMatched -> if (isDark) Color(0xFF1E2922) else Color(0xFFF0FDF4)
                                        isMismatch -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2)
                                        isSelected -> if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                                        else -> cardDefaultBg
                                    },
                                    label = "picBg"
                                )

                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 96.dp)
                                        .border(
                                            width = if (isSelected || isMatched || isMismatch) 2.5.dp else 1.dp,
                                            color = borderColor,
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .clickable(enabled = !isMatched) {
                                            if (selectedWordId != null) {
                                                if (selectedWordId == picItem.id) {
                                                    matchedItemIds.add(picItem.id)
                                                    SoundEffectsHelper.playCorrectSound()
                                                    tts.speak(picItem.word)
                                                    selectedWordId = null
                                                    selectedPictureId = null
                                                } else {
                                                    SoundEffectsHelper.playWrongSound()
                                                    mismatchPair = Pair(picItem.id, selectedWordId!!)
                                                    selectedWordId = null
                                                    selectedPictureId = null
                                                }
                                            } else {
                                                selectedPictureId = if (selectedPictureId == picItem.id) null else picItem.id
                                            }
                                        }
                                        .testTag("picture_card_${picItem.id}"),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = cardBg),
                                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark || isMatched) 0.dp else 2.dp)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 4.dp, vertical = 8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        if (picItem.drawableRes != null && picItem.drawableRes != 0) {
                                            Image(
                                                painter = painterResource(id = picItem.drawableRes),
                                                contentDescription = picItem.word,
                                                modifier = Modifier.size(38.dp)
                                            )
                                        } else {
                                            Text(
                                                text = picItem.emoji,
                                                fontSize = 34.sp,
                                                textAlign = TextAlign.Center
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(4.dp))

                                        if (isMatched) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.Center
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = null,
                                                    tint = if (isDark) Color.White else PlayfulGreen,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                                Spacer(modifier = Modifier.width(2.dp))
                                                Text(
                                                    text = picItem.word,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 11.sp,
                                                    color = if (isDark) Color.White else PlayfulGreen,
                                                    softWrap = true,
                                                    textAlign = TextAlign.Center
                                                )
                                            }
                                        } else {
                                            Text(
                                                text = "?",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 12.sp,
                                                color = if (isSelected) (if (isDark) Color.White else PrimaryBlue) else subTextColor
                                            )
                                        }
                                    }
                                }
                            }
                            if (rowItems.size < 3) {
                                for (i in 0 until (3 - rowItems.size)) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // BOTTOM: Word Labels below in flexible chunked rows (No rigid 190dp height)
                Text(
                    text = "2. Eşleşen kelime etiketine tıklayın:",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = textColor,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentRound.wordOptions.chunked(2).forEach { rowWords ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowWords.forEach { wordItem ->
                                val isMatched = matchedItemIds.contains(wordItem.id)
                                val isSelected = selectedWordId == wordItem.id
                                val isMismatch = mismatchPair?.first == wordItem.id || mismatchPair?.second == wordItem.id

                                val borderColor by animateColorAsState(
                                    targetValue = when {
                                        isMatched -> if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
                                        isMismatch -> AlertRed
                                        isSelected -> if (isDark) Color.White else PrimaryBlue
                                        else -> cardDefaultBorder
                                    },
                                    label = "wordBorder"
                                )

                                val wordBg by animateColorAsState(
                                    targetValue = when {
                                        isMatched -> if (isDark) Color(0xFF18181B) else Color(0xFFF1F5F9)
                                        isMismatch -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEF2F2)
                                        isSelected -> if (isDark) Color(0xFF262626) else Color(0xFFEFF6FF)
                                        else -> cardDefaultBg
                                    },
                                    label = "wordBg"
                                )

                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 50.dp)
                                        .border(
                                            width = if (isSelected || isMismatch) 2.5.dp else 1.dp,
                                            color = borderColor,
                                            shape = RoundedCornerShape(14.dp)
                                        )
                                        .clickable(enabled = !isMatched) {
                                            tts.speak(wordItem.word)
                                            if (selectedPictureId != null) {
                                                if (selectedPictureId == wordItem.id) {
                                                    matchedItemIds.add(wordItem.id)
                                                    SoundEffectsHelper.playCorrectSound()
                                                    selectedPictureId = null
                                                    selectedWordId = null
                                                } else {
                                                    SoundEffectsHelper.playWrongSound()
                                                    mismatchPair = Pair(selectedPictureId!!, wordItem.id)
                                                    selectedPictureId = null
                                                    selectedWordId = null
                                                }
                                            } else {
                                                selectedWordId = if (selectedWordId == wordItem.id) null else wordItem.id
                                            }
                                        }
                                        .testTag("word_label_${wordItem.id}"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = wordBg,
                                    shadowElevation = if (isDark || isMatched) 0.dp else 1.dp
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        if (isMatched) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8),
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                        }

                                        Text(
                                            text = wordItem.word,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = if (isMatched) {
                                                if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                            } else if (isSelected) {
                                                if (isDark) Color.White else PrimaryBlue
                                            } else textColor,
                                            textAlign = TextAlign.Center,
                                            softWrap = true
                                        )
                                    }
                                }
                            }
                            if (rowWords.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bottom Action Button when round is complete (Flexible height and wrapped text)
                if (isRoundComplete) {
                    Button(
                        onClick = {
                            if (currentRoundIndex < rounds.size - 1) {
                                currentRoundIndex++
                            } else {
                                showRewardDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("picture_word_next_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color.White else PlayfulGreen,
                            contentColor = if (isDark) Color.Black else Color.White
                        )
                    ) {
                        Text(
                            text = if (currentRoundIndex < rounds.size - 1) "Harika! Sonraki Tura Geç (${currentRoundIndex + 2}/${rounds.size}) →" else "Tebrikler! Etkinliği Bitir 🎉",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            softWrap = true,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
