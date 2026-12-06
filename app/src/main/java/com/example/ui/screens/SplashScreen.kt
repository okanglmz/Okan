package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Grade
import com.example.data.model.UserStats
import com.example.data.repository.CurriculumRepository
import com.example.data.repository.ExtracurricularCurriculum
import com.example.data.repository.ExtracurricularLevelInfo
import com.example.ui.components.AppGameHeader
import com.example.ui.components.MascotMood
import com.example.ui.components.MascotOwl
import com.example.ui.theme.CheerfulOrange
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow

@Composable
fun SplashScreen(
    onStartClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF3B82F6),
                        Color(0xFF1D4ED8),
                        Color(0xFF1E1B4B)
                    )
                )
            )
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(28.dp)
        ) {
            // Owl mascot container with smooth floating animation (0px -> -10px -> 0px, 3s ease-in-out infinite alternate)
            val floatTransition = rememberInfiniteTransition(label = "owl_float_transition")
            val floatOffsetY by floatTransition.animateFloat(
                initialValue = 0f,
                targetValue = -10f,
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = 1500,
                        easing = CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f)
                    ),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "owl_float_y"
            )

            Box(
                modifier = Modifier
                    .graphicsLayer {
                        translationY = floatOffsetY * density
                    }
                    .padding(vertical = 12.dp)
                    .testTag("splash_owl_container"),
                contentAlignment = Alignment.Center
            ) {
                MascotOwl(
                    mood = MascotMood.HAPPY,
                    size = 150,
                    enableInternalBounce = false
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "English Quest",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                fontSize = 38.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(36.dp))

            Button(
                onClick = onStartClick,
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SunnyYellow,
                    contentColor = Color(0xFF1E293B)
                ),
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .heightIn(min = 56.dp)
                    .testTag("splash_start_button")
            ) {
                Text(
                    text = "Öğrenmeye Başla! 🚀",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun GradeSelectScreen(
    stats: UserStats,
    onGradeSelected: (Int, Int) -> Unit,
    onCefrLevelSelected: (com.example.data.cefr.CefrLevelCode) -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = com.example.ui.theme.LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    // 0: Sınıf (2-12) [Default / Active], 1: Seviye (1-10), 2: CEFR (A1-C1)
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = "English Quest",
            subtitle = when (selectedTab) {
                0 -> "Sınıfını Seç & Başla"
                1 -> "Müfredat Dışı • Seviyeler & 51 Konu"
                else -> "CEFR Seviyeleri • 102 Konu"
            },
            stats = stats,
            onBadgesClick = onBadgesClick,
            onToggleTheme = onToggleTheme
        )

        // Top Segmented Tab Switcher: 3 Options (Order: Sınıf (2-12), Seviye (1-10), CEFR (A1-C1))
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                // Tab 0: School Curriculum (2-12) [Default / Active]
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (selectedTab == 0) (if (isDark) Color.White else PrimaryBlue) else Color.Transparent,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = 0 }
                        .testTag("tab_school_curriculum")
                ) {
                    Text(
                        text = "🏫 Sınıf (2-12)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.5.sp,
                        color = if (selectedTab == 0) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp)
                    )
                }

                // Tab 1: Extracurricular Level 1-10
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (selectedTab == 1) (if (isDark) Color.White else PrimaryBlue) else Color.Transparent,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = 1 }
                        .testTag("tab_extracurricular")
                ) {
                    Text(
                        text = "🌟 Seviye (1-10)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.5.sp,
                        color = if (selectedTab == 1) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp)
                    )
                }

                // Tab 2: CEFR (A1-C1)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (selectedTab == 2) (if (isDark) Color.White else PrimaryBlue) else Color.Transparent,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedTab = 2 }
                        .testTag("tab_cefr_levels")
                ) {
                    Text(
                        text = "🇪🇺 CEFR (A1-C1)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.5.sp,
                        color = if (selectedTab == 2) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp)
                    )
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
            if (selectedTab == 0) {
                // SCHOOL CURRICULUM TRACK: Grades 2 - 12
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFEEF2FF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MascotOwl(mood = MascotMood.HAPPY, size = 64)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "MEB Okul Müfredatı! 🏫",
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color.White else PrimaryBlue,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "Hangi sınıftasın? 1. Kitap ve 2. Kitap seçenekleriyle hemen okul ünitelerine başla!",
                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "İlkokul (Primary School)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        modifier = Modifier.padding(start = 4.dp, top = 8.dp)
                    )
                }

                val primaryGrades = CurriculumRepository.grades.filter { it.isPrimary }
                items(primaryGrades) { grade ->
                    val hasMultipleBooks = CurriculumRepository.getAvailableBooksForGrade(grade.id).size > 1
                    GradeCard(
                        grade = grade,
                        isFeatured = grade.id == 2 || grade.id == 3,
                        onClick = { onGradeSelected(grade.id, 1) },
                        onBookClick = if (hasMultipleBooks) { book -> onGradeSelected(grade.id, book) } else null
                    )
                }

                item {
                    Text(
                        text = "Ortaokul (Secondary School)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        modifier = Modifier.padding(start = 4.dp, top = 12.dp)
                    )
                }

                val secondaryGrades = CurriculumRepository.grades.filter { !it.isPrimary && it.id in 5..8 }
                items(secondaryGrades) { grade ->
                    val hasMultipleBooks = CurriculumRepository.getAvailableBooksForGrade(grade.id).size > 1
                    GradeCard(
                        grade = grade,
                        isFeatured = true,
                        onClick = { onGradeSelected(grade.id, 1) },
                        onBookClick = if (hasMultipleBooks) { book -> onGradeSelected(grade.id, book) } else null
                    )
                }

                item {
                    Text(
                        text = "Lise (High School • Maarif Modeli & Klasik)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        modifier = Modifier.padding(start = 4.dp, top = 12.dp)
                    )
                }

                val highSchoolGrades = CurriculumRepository.grades.filter { it.id in 9..12 }
                items(highSchoolGrades) { grade ->
                    GradeCard(
                        grade = grade,
                        isFeatured = true,
                        onClick = { onGradeSelected(grade.id, 1) },
                        onBookClick = null
                    )
                }
            } else if (selectedTab == 1) {
                // EXTRACURRICULAR TRACK: Level-by-Level Format (Levels 1 - 10)
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFECFDF5),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF333333) else Color(0xFFA7F3D0)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MascotOwl(mood = MascotMood.CELEBRATING, size = 64)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Müfredat Dışı Seviye Eğitimi! 🌍",
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color.White else Color(0xFF065F46),
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "Level 1'den Level 10'a kadar 51 zengin konu başlığı ve akademik temalarla temelden YDS'ye kadar İngilizceyi keşfet!",
                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF047857),
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Seviye Basamakları (Extracurricular Levels)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                    )
                }

                items(ExtracurricularCurriculum.levels) { level ->
                    ExtracurricularLevelCard(
                        level = level,
                        onClick = {
                            // Map Level 1..4 to gradeId 101..104
                            val targetGradeId = 100 + level.levelNumber
                            onGradeSelected(targetGradeId, 1)
                        }
                    )
                }
            } else {
                // CEFR LEVELS TRACK: 6 Standard Bands (A1 - C1, 102 Topics)
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFEEF2FF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF374151) else Color(0xFFC7D2FE)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MascotOwl(mood = MascotMood.CELEBRATING, size = 64)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "CEFR Seviyeleri (A1 - C1) 🇪🇺",
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color.White else PrimaryBlue,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "Avrupa Ortak Dil Çerçevesi standartlarında 6 seviye, modüler öğrenme ve 102 konu başlığı ile İngilizceyi keşfet!",
                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                                    fontSize = 12.sp,
                                    lineHeight = 17.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "CEFR Seviye Basamakları (6 Seviye)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                    )
                }

                items(com.example.data.cefr.CefrRepository.allLevels) { level ->
                    CefrLevelCard(
                        level = level,
                        onClick = {
                            onCefrLevelSelected(level.info)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ExtracurricularLevelCard(
    level: ExtracurricularLevelInfo,
    onClick: () -> Unit
) {
    val isDark = com.example.ui.theme.LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val titleColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
    val accentColor = Color(level.colorHex)

    val sampleTopics = when (level.levelNumber) {
        1 -> "Colours & Numbers • School Objects • Toys & Games • Family • Body Parts • Animals • Food • Feelings"
        2 -> "Days & Dates • Time • House & Rooms • Prepositions • Vegetables & Drinks • Clothes • Weather • Verbs • Ordinals • Hobbies"
        3 -> "Daily Routines • City & Directions • Jobs • Transport • Wild / Sea Animals • Appearance • Health • Sports • Parties"
        4 -> "Countries & Languages • Adjectives • House Chores & Rules • Shopping & Money • Holiday • Environment • Tech • Space & Science"
        5 -> "Synonyms & Antonyms • Context Sentences • Advanced Tenses • 12 Kapsamlı Test (120 Soru)"
        9 -> "Recreation & Fun • Nature & Environment • Wellness & Healing • History • Culture & Tourism • Art • Society • Science"
        10 -> "YKS Çıkmış Sorular (70 Test • 700 Soru) • Özgün Sınav Denemeleri (60 Test • 900+ Soru)"
        else -> ""
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("level_card_${level.levelNumber}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Emoji Icon Container
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isDark) Color(0xFF27272A) else accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = level.emoji, fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = level.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = titleColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accentColor.copy(alpha = if (isDark) 0.3f else 0.18f)
                        ) {
                            Text(
                                text = level.levelCode,
                                color = if (isDark) Color.White else accentColor,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = level.subtitle,
                        color = subColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Text(
                        text = "${level.topicsCount} Konu Bölümü • ${level.topicRangeText}",
                        color = if (isDark) Color.White else PrimaryBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Başla",
                    tint = if (isDark) Color.White else PrimaryBlue,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Quick Topics Preview Pill
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFF8FAFC),
                border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF2E2E2E) else Color(0xFFE2E8F0)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "📚 $sampleTopics",
                    fontSize = 11.sp,
                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                    lineHeight = 15.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun GradeCard(
    grade: Grade,
    isFeatured: Boolean,
    onClick: () -> Unit,
    onBookClick: ((Int) -> Unit)? = null
) {
    val isDark = com.example.ui.theme.LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else if (isFeatured) Color(0xFFEFF6FF) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val titleColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("grade_card_${grade.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else if (isFeatured) 3.dp else 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Emoji / Icon container
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(if (isDark) Color(0xFF27272A) else if (isFeatured) SunnyYellow else Color(0xFFF1F5F9)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = grade.iconEmoji, fontSize = 26.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = grade.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = titleColor
                        )
                        if (isFeatured) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isDark) Color.White else PlayfulGreen
                            ) {
                                Text(
                                    text = when (grade.id) {
                                        2, 3 -> "2 Kitap Ayrık"
                                        8 -> "LGS 10 Ünite + Testler"
                                        5, 6 -> "2 Kitap (10 Ünite + 8 Tema)"
                                        7 -> "10 Ünite Tam Liste"
                                        9 -> "Maarif Modeli • B1.1"
                                        10 -> "Maarif Modeli • B1.2"
                                        11 -> "Maarif Modeli • B1.3"
                                        12 -> "Klasik Müfredat • B2.1"
                                        else -> "Tüm Etkinlikler"
                                    },
                                    color = if (isDark) Color.Black else Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = grade.subtitle,
                        color = subColor,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "${grade.totalUnits} Ünite • Testler & Oyunlar",
                        color = if (isDark) Color.White else PrimaryBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Aç",
                    tint = if (isDark) Color.White else if (isFeatured) PrimaryBlue else Color(0xFF94A3B8),
                    modifier = Modifier.size(28.dp)
                )
            }

            // Separate Book 1 and Book 2 Action buttons if grade has both books
            val books = CurriculumRepository.getAvailableBooksForGrade(grade.id)
            if (books.size > 1 && onBookClick != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFDBEAFE),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF404040) else Color(0xFFBFDBFE)),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onBookClick(1) }
                            .testTag("grade_${grade.id}_book_1")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "📘 1. Kitap (10 Ünite)",
                                color = if (isDark) Color.White else Color(0xFF1D4ED8),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFDCFCE7),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF404040) else Color(0xFFBBF7D0)),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onBookClick(2) }
                            .testTag("grade_${grade.id}_book_2")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "📗 2. Kitap (${if (grade.id in listOf(5, 6)) "8 Tema" else "6 Tema"})",
                                color = if (isDark) Color.White else Color(0xFF15803D),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
