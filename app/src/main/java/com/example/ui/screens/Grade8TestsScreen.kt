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
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.UserStats
import com.example.data.repository.Grade8TestsRepository
import com.example.ui.components.AppGameHeader
import com.example.ui.components.RewardCelebrationDialog
import com.example.ui.theme.AlertRed
import com.example.ui.theme.LocalIsDarkMode
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow
import com.example.util.SoundEffectsHelper
import com.example.util.TtsHelper

@Composable
fun Grade8TestsScreen(
    unit: com.example.data.model.EnglishUnit? = null,
    stats: UserStats,
    progressManager: com.example.data.repository.UserProgressManager? = null,
    onFinish: (xp: Int, stars: Int) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: () -> Unit
) {
    val tests = remember(unit) {
        com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
    }
    var selectedTest by remember { mutableStateOf<Grade8Test?>(null) }

    val isCefrUnit = unit != null && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))

    if (selectedTest == null) {
        TestsListScreen(
            unit = unit,
            tests = tests,
            stats = stats,
            progressManager = progressManager,
            onTestSelected = { selectedTest = it },
            onBackClick = onBackClick,
            onToggleTheme = onToggleTheme
        )
    } else {
        TestRunnerScreen(
            test = selectedTest!!,
            isCefrUnit = isCefrUnit,
            onFinish = { xp, stars ->
                onFinish(xp, stars)
                selectedTest = null
            },
            onSaveScore = { correct, wrong, total ->
                progressManager?.saveTestResult(
                    unitId = unit?.id ?: "g8",
                    testNumber = selectedTest!!.testNumber,
                    correctCount = correct,
                    wrongCount = wrong,
                    totalCount = total,
                    totalTestsInUnit = tests.size
                )
            },
            onBackClick = { selectedTest = null },
            onToggleTheme = onToggleTheme
        )
    }
}

@Composable
private fun TestsListScreen(
    unit: com.example.data.model.EnglishUnit?,
    tests: List<Grade8Test>,
    stats: UserStats,
    progressManager: com.example.data.repository.UserProgressManager?,
    onTestSelected: (Grade8Test) -> Unit,
    onBackClick: () -> Unit,
    onToggleTheme: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBg = if (isDark) Color(0xFF141414) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    val isCefrUnit = unit != null && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))
    val isYksPastExams = unit != null && (unit.id.contains("yks_past") || unit.id.contains("cikmis"))
    val isNewLevel10OrGrade12 = unit != null && (unit.grade == 110 || unit.grade == 12 || unit.id.startsWith("lvl10_tests") || unit.id.startsWith("g12_tests"))
    val isAcademicThemes = unit != null && (unit.grade == 109 || unit.grade == 11 || unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") || unit.id.startsWith("lvl10_t") || unit.id.startsWith("g12_t"))

    var selectedBatchFilter by remember { mutableStateOf("ALL") }

    val filteredTests = remember(tests, selectedBatchFilter) {
        when (selectedBatchFilter) {
            "1-10" -> tests.filter { it.testNumber in 1..10 }
            "11-20" -> tests.filter { it.testNumber in 11..20 }
            "21-30" -> tests.filter { it.testNumber in 21..30 }
            "31-40" -> tests.filter { it.testNumber in 31..40 }
            "41-50" -> tests.filter { it.testNumber in 41..50 }
            "51-60" -> tests.filter { it.testNumber in 51..60 }
            "61-70" -> tests.filter { it.testNumber in 61..70 }
            else -> tests
        }
    }

    val (headerTitle, headerSubtitle, bannerTitle, bannerDesc) = when {
        isCefrUnit -> listOf(
            "Quizzes",
            "Tests • ${tests.size} Test (${tests.size * 10} Soru)",
            "${unit?.title ?: "Topic"} Tests",
            "Her testte 10 soru çözerek konuyu ne kadar iyi öğrendiğini sına!"
        )
        isYksPastExams -> listOf(
            "YKS Past Exam Questions",
            "YKS Çıkmış Sorular • ${tests.size} Test (${tests.size * 10} Soru)",
            "ÖSYM YDT Resmî Çıkmış Sınav Soruları",
            "2018-2023 ve sonrası ÖSYM İngilizce sınavlarında çıkmış soruları 10'ar soruluk testlerle çöz, sınav pratiğini artır!"
        )
        isNewLevel10OrGrade12 -> listOf(
            "YKS-DİL & YDS Sınav Denemeleri",
            "Exam Tests • ${tests.size} Test (${tests.size * 10} Soru)",
            "YKS-DİL & YDS Formatında 10 Soruluk Denemeler",
            "Cloze test, cümle tamamlama, okuma anlama, paragraf tamamlama ve çeviri denemelerini çöz!"
        )
        isAcademicThemes -> listOf(
            "${unit?.title ?: "Tema"} Testleri",
            "Vocabulary Tests • ${tests.size} Test (${tests.size * 10} Soru)",
            "${unit?.title ?: "Tema"} Kelime Testleri",
            "Her testte 10 soru çözerek YDS ve akademik seviye kelime bilginizi test edin!"
        )
        unit?.grade == 101 -> listOf(
            "Level 1 Testleri",
            "Cümle Tamamlama • 3 Test (30 Soru)",
            "Level 1 Cümle Tamamlama Testleri",
            "Her testte 10 soru çözerek temel kelimeleri ve dil yapılarını pekiştir!"
        )
        unit?.grade == 102 -> listOf(
            "Level 2 Testleri",
            "Kelime Tanımları • 3 Test (30 Soru)",
            "Level 2 Kelime Tanımları Testleri",
            "İngilizce tanımları oku, doğru kelime ve kavramı seçerek taç kazan!"
        )
        unit?.grade == 103 -> listOf(
            "Level 3 Testleri",
            "Zıt Anlamlılar (Antonyms) • 3 Test (30 Soru)",
            "Level 3 Zıt Anlamlılar Testleri",
            "Verilen sözcüğün karşıt anlamlısını (opposite/antonym) bul ve kendini geliştir!"
        )
        unit?.grade == 105 -> listOf(
            "Level 5 Testleri",
            "Zıt Anlamlılar, Zamanlar & Tanımlar • 12 Test (120 Soru)",
            "Level 5 Kapsamlı Seviye Testleri",
            "12 farklı denemede 120 soru çözerek İngilizce kelime ve dilbilgisi ustalığına ulaş!"
        )
        else -> listOf(
            "8. Sınıf Testleri",
            "LGS Hazırlık Denemeleri (10 Soru)",
            "LGS Tarzı 10 Soruluk Testler",
            "Ünite ayrımı olmaksızın her testte 10 soru çöz, kendini sına!"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = headerTitle,
            subtitle = headerSubtitle,
            stats = stats,
            onBackClick = onBackClick,
            onToggleTheme = onToggleTheme
        )

        // Filter chips row for large test collections (YKS Past 70 tests, Özgün 60 tests)
        if (tests.size > 10) {
            val filterOptions = if (tests.size > 60) {
                listOf(
                    Pair("ALL", "Tümü (${tests.size})"),
                    Pair("1-10", "Test 1 - 10"),
                    Pair("11-20", "Test 11 - 20"),
                    Pair("21-30", "Test 21 - 30"),
                    Pair("31-40", "Test 31 - 40"),
                    Pair("41-50", "Test 41 - 50"),
                    Pair("51-60", "Test 51 - 60"),
                    Pair("61-70", "Test 61 - 70")
                )
            } else {
                listOf(
                    Pair("ALL", "Tümü (${tests.size})"),
                    Pair("1-10", "Test 1 - 10"),
                    Pair("11-20", "Test 11 - 20"),
                    Pair("21-30", "Test 21 - 30"),
                    Pair("31-40", "Test 31 - 40"),
                    Pair("41-50", "Test 41 - 50"),
                    Pair("51-60", "Test 51 - 60")
                )
            }

            androidx.compose.foundation.lazy.LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filterOptions) { (key, label) ->
                    val isSelected = selectedBatchFilter == key
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) (if (isDark) Color.White else PrimaryBlue) else (if (isDark) Color(0xFF27272A) else Color(0xFFEEF2F6)),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { selectedBatchFilter = key }
                            .testTag("filter_chip_$key")
                    ) {
                        Text(
                            text = label,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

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
                    color = if (isDark) Color(0xFF1F2937) else (if (isYksPastExams) Color(0xFFFEF3C7) else Color(0xFFEFF6FF)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = if (isYksPastExams) "📜" else "📝", fontSize = 30.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = bannerTitle,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else (if (isYksPastExams) Color(0xFF92400E) else PrimaryBlue),
                                fontSize = 15.sp
                            )
                            Text(
                                text = bannerDesc,
                                color = if (isDark) Color(0xFFA1A1AA) else (if (isYksPastExams) Color(0xFF78350F) else subTextColor),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            items(filteredTests, key = { it.testNumber }) { test ->
                val testResult = remember(test.testNumber, stats) {
                    progressManager?.getTestResult(unit?.id ?: "g8", test.testNumber)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onTestSelected(test) }
                        .testTag("test_item_${test.testNumber}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (testResult != null) 1.5.dp else 1.dp,
                        color = if (testResult != null) PlayfulGreen.copy(alpha = 0.6f) else cardBorder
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
                                        if (testResult != null) {
                                            if (isDark) Color(0xFF14532D) else Color(0xFFDCFCE7)
                                        } else {
                                            if (isDark) Color(0xFF27272A) else Color(0xFFEEF2F6)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (testResult != null) {
                                    Text(
                                        text = "✓",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 20.sp,
                                        color = if (isDark) Color(0xFF4ADE80) else Color(0xFF16A34A)
                                    )
                                } else {
                                    Text(
                                        text = "${test.testNumber}",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 18.sp,
                                        color = if (isDark) Color.White else PrimaryBlue
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.padding(end = 8.dp)) {
                                Text(
                                    text = test.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = textColor
                                )
                                Text(
                                    text = test.description,
                                    fontSize = 12.sp,
                                    color = subTextColor
                                )
                                if (testResult != null) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) Color(0xFF14532D).copy(alpha = 0.5f) else Color(0xFFDCFCE7)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "✓",
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 12.sp,
                                                color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "${testResult.first} Doğru • ${testResult.second} Yanlış",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp,
                                                color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = { onTestSelected(test) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (testResult != null) {
                                    if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                } else {
                                    if (isDark) Color.White else PrimaryBlue
                                },
                                contentColor = if (testResult != null) {
                                    if (isDark) Color.White else PrimaryBlue
                                } else {
                                    if (isDark) Color.Black else Color.White
                                }
                            ),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (testResult != null) "Tekrar" else "Başla",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TestRunnerScreen(
    test: Grade8Test,
    isCefrUnit: Boolean = false,
    onFinish: (xp: Int, stars: Int) -> Unit,
    onSaveScore: ((correct: Int, wrong: Int, total: Int) -> Unit)? = null,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val tts = remember { TtsHelper(context) }
    val isDark = LocalIsDarkMode.current

    val questions = test.questions
    val totalCount = questions.size
    var currentIndex by remember { mutableIntStateOf(0) }
    val userAnswers = remember { mutableStateMapOf<Int, String>() }
    var showRewardDialog by remember { mutableStateOf(false) }

    val currentQuestion = questions.getOrNull(currentIndex)
    val progress = if (totalCount > 0) (currentIndex + 1).toFloat() / totalCount else 0f

    val correctCount = userAnswers.count { (idx, chosen) ->
        questions.getOrNull(idx)?.correctOption.equals(chosen, ignoreCase = true)
    }

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFFFFFFF)
    val cardBg = if (isDark) Color(0xFF141414) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    if (showRewardDialog) {
        val wrongCount = totalCount - correctCount
        RewardCelebrationDialog(
            earnedXp = 50,
            earnedStars = 5,
            title = "${test.title} Tamamlandı! 🎯",
            subtitle = "$totalCount sorudan $correctCount tanesini doğru yanıtladın!",
            onContinue = {
                onSaveScore?.invoke(correctCount, wrongCount, totalCount)
                onFinish(50, 5)
            },
            onPlayAgain = {
                onSaveScore?.invoke(correctCount, wrongCount, totalCount)
                currentIndex = 0
                userAnswers.clear()
                showRewardDialog = false
            }
        )
    } else if (currentQuestion != null) {
        val selectedOption = userAnswers[currentIndex]
        val isAnswered = selectedOption != null

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
        ) {
            // Header with Back, Progress Bar, and Question Index
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("test_runner_back")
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
                        text = "${test.title} • ${currentIndex + 1} / $totalCount",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = if (isDark) Color.White else PrimaryBlue,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Horizontally Sliding / Carousel Layout for Question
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
                label = "TestQuestionSlide"
            ) { targetIndex ->
                val q = questions[targetIndex]
                val qSelectedOption = userAnswers[targetIndex]
                val qIsAnswered = qSelectedOption != null

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // UP: Question Illustration / Image Card (Passage / Visual Prompt Card)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isDark) Color(0xFF141414) else Color(0xFFFFFBEB)
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (!isCefrUnit && q.illustrationEmoji.isNotBlank()) {
                                        Text(text = q.illustrationEmoji, fontSize = 24.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) Color(0xFF27272A) else Color(0xFFFEF3C7)
                                    ) {
                                        Text(
                                            text = q.unitTitle,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = if (isDark) Color.White else Color(0xFF92400E),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                IconButton(
                                    onClick = {
                                        val toSpeak = if (q.promptText.isNotBlank()) q.promptText else q.questionText
                                        tts.speak(toSpeak)
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Seslendir",
                                        tint = if (isDark) Color.White else Color(0xFF92400E)
                                    )
                                }
                            }

                            if (q.promptText.isNotBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isDark) Color(0xFF1E1E1E) else Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = q.promptText,
                                        fontSize = 13.sp,
                                        color = textColor,
                                        lineHeight = 19.sp,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }

                    // BELOW IMAGE: Clean Question Text (No Clipping or Overflow!)
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = cardBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = q.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = textColor,
                            lineHeight = 22.sp,
                            modifier = Modifier.padding(14.dp)
                        )
                    }

                    // Option Buttons: A, B, C, D, E (Formatted to avoid text clipping)
                    val options = listOf(
                        Pair("A", q.optionA),
                        Pair("B", q.optionB),
                        Pair("C", q.optionC),
                        Pair("D", q.optionD),
                        Pair("E", q.optionE)
                    ).filter { it.second.isNotBlank() }

                    options.forEach { (letter, text) ->
                        val isChosen = qSelectedOption == letter
                        val isCorrectOption = q.correctOption.equals(letter, ignoreCase = true)

                        val optionBg = when {
                            qIsAnswered && isCorrectOption -> if (isDark) Color(0xFF1B382B) else Color(0xFFDCFCE7)
                            qIsAnswered && isChosen && !isCorrectOption -> if (isDark) Color(0xFF3B1212) else Color(0xFFFEE2E2)
                            else -> cardBg
                        }

                        val optionBorder = when {
                            qIsAnswered && isCorrectOption -> if (isDark) Color.White else PlayfulGreen
                            qIsAnswered && isChosen && !isCorrectOption -> AlertRed
                            isChosen -> if (isDark) Color.White else PrimaryBlue
                            else -> cardBorder
                        }

                        val optionTextColor = when {
                            qIsAnswered && isCorrectOption -> if (isDark) Color.White else Color(0xFF166534)
                            qIsAnswered && isChosen && !isCorrectOption -> AlertRed
                            else -> textColor
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = optionBg,
                            border = androidx.compose.foundation.BorderStroke(
                                width = if (isChosen || (qIsAnswered && isCorrectOption)) 2.dp else 1.dp,
                                color = optionBorder
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .clickable {
                                    userAnswers[targetIndex] = letter
                                    if (letter.equals(q.correctOption, ignoreCase = true)) {
                                        SoundEffectsHelper.playCorrectSound()
                                    } else {
                                        SoundEffectsHelper.playWrongSound()
                                    }
                                }
                                .testTag("test_option_${targetIndex}_$letter")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                qIsAnswered && isCorrectOption -> if (isDark) Color.White else PlayfulGreen
                                                qIsAnswered && isChosen && !isCorrectOption -> AlertRed
                                                else -> if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0)
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = letter,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = when {
                                            qIsAnswered && (isCorrectOption || isChosen) -> if (isDark && isCorrectOption) Color.Black else Color.White
                                            else -> textColor
                                        }
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = text,
                                    fontSize = 14.sp,
                                    fontWeight = if (isChosen) FontWeight.Bold else FontWeight.Medium,
                                    color = optionTextColor,
                                    modifier = Modifier.weight(1f)
                                )

                                if (qIsAnswered && isCorrectOption) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Doğru",
                                        tint = if (isDark) Color.White else PlayfulGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                } else if (qIsAnswered && isChosen && !isCorrectOption) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Yanlış",
                                        tint = AlertRed,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Explanation Feedback
                    AnimatedVisibility(visible = qIsAnswered) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFF1F5F9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (qSelectedOption.equals(q.correctOption, ignoreCase = true)) "✓ Tebrikler, Doğru Cevap!" else "✗ Doğru Cevap: ${q.correctOption}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = if (qSelectedOption.equals(q.correctOption, ignoreCase = true)) {
                                        if (isDark) Color.White else PlayfulGreen
                                    } else AlertRed
                                )
                                if (q.explanation.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = q.explanation,
                                        fontSize = 12.sp,
                                        color = subTextColor,
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // BOTTOM: Clear "Next" Button to advance to the subsequent question
            Surface(
                color = cardBg,
                shadowElevation = 6.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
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
                                .size(46.dp)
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
                        Spacer(modifier = Modifier.size(46.dp))
                    }

                    Button(
                        onClick = {
                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                            } else {
                                showRewardDialog = true
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .padding(horizontal = 8.dp)
                            .testTag("test_next_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) {
                                Color.White
                            } else if (currentIndex == questions.size - 1) {
                                SunnyYellow
                            } else {
                                PrimaryBlue
                            },
                            contentColor = if (isDark) {
                                Color.Black
                            } else if (currentIndex == questions.size - 1) {
                                Color(0xFF78350F)
                            } else {
                                Color.White
                            }
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = if (currentIndex == questions.size - 1) "Testi Tamamla ⭐" else "Sonraki Soru ➡️",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                            } else {
                                showRewardDialog = true
                            }
                        },
                        modifier = Modifier
                            .size(46.dp)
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
