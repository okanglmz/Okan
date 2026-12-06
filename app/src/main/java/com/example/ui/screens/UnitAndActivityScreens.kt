package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.highschool.HighSchoolModuleType
import com.example.data.highschool.HighSchoolCefrLevel
import com.example.data.highschool.HighSchoolCurriculumRepository
import com.example.data.model.ActivityType
import com.example.data.model.EnglishUnit
import com.example.data.model.UserStats
import com.example.data.repository.CurriculumRepository
import com.example.ui.components.AppGameHeader
import com.example.ui.components.MascotBanner
import com.example.ui.components.MascotMood
import com.example.ui.theme.CheerfulOrange
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.style.TextAlign

import com.example.ui.theme.LocalIsDarkMode

@Composable
fun UnitListScreen(
    gradeId: Int,
    initialBook: Int = 1,
    stats: UserStats,
    onUnitSelected: (EnglishUnit) -> Unit,
    onBackClick: () -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = LocalIsDarkMode.current
    val availableBooks = CurriculumRepository.getAvailableBooksForGrade(gradeId)
    var selectedBook by remember(gradeId, initialBook) { mutableIntStateOf(initialBook) }
    var comingSoonDialogModule by remember { mutableStateOf<String?>(null) }
    val isHighSchoolGrade = gradeId in 9..12
    val isCefrStyleHighSchool = gradeId in 9..10 || (gradeId in 11..12 && selectedBook == 1)

    val units = remember(gradeId, selectedBook) {
        CurriculumRepository.getUnitsForGrade(gradeId, selectedBook)
    }

    val isExtracurricular = gradeId in 101..110
    val gradeName = when (gradeId) {
        101 -> "Level 1"
        102 -> "Level 2"
        103 -> "Level 3"
        104 -> "Level 4"
        105 -> "Level 5"
        109 -> "Level 9"
        110 -> "Level 10"
        9 -> "9. Sınıf"
        10 -> "10. Sınıf"
        11 -> "11. Sınıf"
        12 -> "12. Sınıf"
        else -> "$gradeId. Sınıf"
    }
    val headerTitle = if (isExtracurricular) {
        if (gradeId == 110) "Level 10: YKS & Sınav Hazırlık" else "$gradeName Konuları"
    } else if (gradeId in 9..12) {
        when (gradeId) {
            9 -> "9. Sınıf • B1.1 Maarif Modeli"
            10 -> "10. Sınıf • B1.2 Maarif Modeli"
            11 -> if (selectedBook == 1) "11. Sınıf • B1.3 Maarif Modeli" else "11. Sınıf • Akademik & YDS"
            12 -> if (selectedBook == 1) "12. Sınıf • B2.1 MEB Müfredatı" else "12. Sınıf • YKS Sınavları"
            else -> gradeName
        }
    } else {
        "$gradeName Üniteleri"
    }
    val headerSubtitle = if (isExtracurricular) {
        when (gradeId - 100) {
            1 -> "A1.1 Starter • Konular 1 - 8 (8 Bölüm)"
            2 -> "A1.2 Elementary • Konular 9 - 18 (10 Bölüm)"
            3 -> "A2 Pre-Intermediate • Konular 19 - 27 (9 Bölüm)"
            4 -> "B1 Intermediate • Konular 28 - 35 (8 Bölüm)"
            5 -> "B2 Advanced Mastery • Konular 36 - 43 (8 Bölüm)"
            9 -> "B2/C1 Academic & YDS • 8 Akademik Tema (400 Kelime)"
            10 -> "YKS Çıkmış Sorular (70 Test) & Özgün Denemeler (60 Test)"
            else -> "${units.size} Bölüm Mevcut"
        }
    } else if (gradeId == 9) {
        "B1.1 Seviyesi • 8 Tema • 4 Modül (Vocabulary, Grammar, Reading, Listening)"
    } else if (gradeId == 10) {
        "B1.2 Seviyesi • 8 Tema • 4 Modül (Vocabulary, Grammar, Reading, Listening)"
    } else if (gradeId == 11) {
        if (selectedBook == 1) "B1.3 Seviyesi • 8 Tema (Maarif Modeli)" else "Akademik & YDS • 8 Tema (400 Kelime & Testler)"
    } else if (gradeId == 12) {
        if (selectedBook == 1) "B2.1 Seviyesi • 10 Ünite (MEB Müfredatı)" else "YKS Çıkmış Sorular (70 Test) & Özgün Denemeler (60 Test)"
    } else if (availableBooks.size > 1) {
        "${selectedBook}. Kitap • ${units.size} Bölüm"
    } else {
        "${units.size} Ünite Mevcut"
    }

    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)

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
            onBadgesClick = onBadgesClick,
            onToggleTheme = onToggleTheme
        )

        // Book 1 / Book 2 Selector for grades with multiple books
        if (availableBooks.size > 1) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {
                    val book1Title = when (gradeId) {
                        11 -> "📘 1. Kitap (Maarif Modeli)"
                        12 -> "📘 1. Kitap (MEB Müfredatı)"
                        else -> "📘 1. Kitap (10 Ünite)"
                    }
                    val book2Title = when (gradeId) {
                        11 -> "📙 2. Kitap (Akademik & YDS)"
                        12 -> "📜 2. Kitap (YKS Sınavları)"
                        5, 6 -> "📗 2. Kitap (8 Tema)"
                        else -> "📗 2. Kitap (6 Tema)"
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedBook == 1) (if (isDark) Color.White else PrimaryBlue) else Color.Transparent,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedBook = 1 }
                            .testTag("book_tab_1")
                    ) {
                        Text(
                            text = book1Title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.5.sp,
                            color = if (selectedBook == 1) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedBook == 2) (if (isDark) Color.White else PrimaryBlue) else Color.Transparent,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedBook = 2 }
                            .testTag("book_tab_2")
                    ) {
                        Text(
                            text = book2Title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.5.sp,
                            color = if (selectedBook == 2) (if (isDark) Color.Black else Color.White) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                val bannerTitle = when {
                    isCefrStyleHighSchool -> "$gradeName • Modüler Müfredat 🇪🇺"
                    gradeId in 11..12 && selectedBook == 2 -> if (gradeId == 11) "Akademik Temalar & YDS 🏛️" else "YKS-DİL Sınav Hazırlık 📜"
                    isExtracurricular -> "Konu Seç & Başla! 🚀"
                    selectedBook == 2 -> "Tematik Konu Seç! 📗"
                    else -> "Bir Ünite Seç! 🎯"
                }
                val bannerMessage = when {
                    isCefrStyleHighSchool -> "CEFR standardında 4 beceri: Vocabulary klasöründe tüm üniteler aktif; Grammar, Reading ve Listening kilitli modülleri çok yakında aktifleşecektir!"
                    gradeId == 11 && selectedBook == 2 -> "Orijinal 8 akademik tema ve 400 ileri düzey YDS kelimesi ile konu pekiştirme testleri seni bekliyor!"
                    gradeId == 12 && selectedBook == 2 -> "ÖSYM çıkmış 70 sınav testi ve 60 özgün deneme testi (toplam 1600+ soru) ile sınava eksiksiz hazırlan!"
                    isExtracurricular -> "$gradeName konularından birini seç. Her konuda 5 eğlenceli oyun ve test ile kelimeleri öğren!"
                    selectedBook == 2 -> "$gradeName 2. Kitap temalarından birini seç. Her temada 5 farklı eğlenceli oyun seni bekliyor!"
                    else -> "Öğrenmek istediğin konuyu seç. Her ünitede 5 farklı oyun ve test seni bekliyor!"
                }
                MascotBanner(
                    title = bannerTitle,
                    message = bannerMessage,
                    mood = MascotMood.HAPPY
                )
            }

            if (isCefrStyleHighSchool) {
                // 1. VOCABULARY MODULE (Aktif) - Altında tüm üniteler klasör şeklinde
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("module_card_vocabulary"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF141414) else Color.White),
                        border = BorderStroke(1.5.dp, if (isDark) Color(0xFF059669).copy(alpha = 0.5f) else Color(0xFF10B981).copy(alpha = 0.35f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (!isDark) 3.dp else 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            // Module Header Row (Same style as CEFR CefrModuleCard)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(Color(0xFF10B981).copy(alpha = if (isDark) 0.25f else 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("📚", fontSize = 26.sp)
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "Vocabulary",
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color.White else Color(0xFF0F172A)
                                        )

                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (isDark) Color(0xFF064E3B) else Color(0xFFD1FAE5)
                                        ) {
                                            Text(
                                                text = "Hazır • Aktif",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857),
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }

                                    Text(
                                        text = "${units.size} Tematik Ünite • Kelimeler & İnteraktif Alıştırmalar",
                                        fontSize = 12.sp,
                                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // "Ünitelerin hepsini vocabulary klasörünün içine koy"
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isDark) Color(0xFF1C1C22) else Color(0xFFF8FAFC),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF2E2E38) else Color(0xFFE2E8F0)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    ) {
                                        Text("📂", fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "Vocabulary Üniteleri & Temaları (${units.size} Ünite)",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857)
                                        )
                                    }

                                    units.forEach { unit ->
                                        UnitCard(
                                            unit = unit,
                                            onClick = { onUnitSelected(unit) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 2. GRAMMAR MODULE (Coming Soon 🔒)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { comingSoonDialogModule = "Grammar" }
                            .testTag("module_card_grammar"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF141414) else Color.White),
                        border = BorderStroke(1.5.dp, if (isDark) Color(0xFF262626) else Color(0xFFE2E8F0)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🧩", fontSize = 26.sp)
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Grammar",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                    )

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                    ) {
                                        Text(
                                            text = "Coming Soon 🔒",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Text(
                                    text = "Zamanlar, bağlaçlar, cümle kalıpları ve dilbilgisi testleri",
                                    fontSize = 12.sp,
                                    color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Kilitli",
                                tint = if (isDark) Color(0xFF52525B) else Color(0xFF94A3B8),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                // 3. READING MODULE (Coming Soon 🔒)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { comingSoonDialogModule = "Reading" }
                            .testTag("module_card_reading"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF141414) else Color.White),
                        border = BorderStroke(1.5.dp, if (isDark) Color(0xFF262626) else Color(0xFFE2E8F0)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📖", fontSize = 26.sp)
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Reading",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                    )

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                    ) {
                                        Text(
                                            text = "Coming Soon 🔒",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Text(
                                    text = "Okuduğunu anlama metinleri, paragraflar ve analiz soruları",
                                    fontSize = 12.sp,
                                    color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Kilitli",
                                tint = if (isDark) Color(0xFF52525B) else Color(0xFF94A3B8),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                // 4. LISTENING MODULE (Coming Soon 🔒)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { comingSoonDialogModule = "Listening" }
                            .testTag("module_card_listening"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF141414) else Color.White),
                        border = BorderStroke(1.5.dp, if (isDark) Color(0xFF262626) else Color(0xFFE2E8F0)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🎧", fontSize = 26.sp)
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Listening",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                    )

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                                    ) {
                                        Text(
                                            text = "Coming Soon 🔒",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Text(
                                    text = "Doğal diyaloglar, aksan çalışmaları ve sesli dinleme testleri",
                                    fontSize = 12.sp,
                                    color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Kilitli",
                                tint = if (isDark) Color(0xFF52525B) else Color(0xFF94A3B8),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            } else {
                items(units) { unit ->
                    UnitCard(
                        unit = unit,
                        onClick = { onUnitSelected(unit) }
                    )
                }
            }
        }
    }

    // Coming Soon Dialog for Grammar, Reading, and Listening modules
    comingSoonDialogModule?.let { moduleName ->
        Dialog(onDismissRequest = { comingSoonDialogModule = null }) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = if (isDark) Color(0xFF18181B) else Color.White,
                border = BorderStroke(1.dp, if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)),
                shadowElevation = 10.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (moduleName) {
                                "Grammar" -> "🧩"
                                "Reading" -> "📖"
                                "Listening" -> "🎧"
                                else -> "✨"
                            },
                            fontSize = 32.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "$moduleName Modülü",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = if (isDark) Color.White else Color(0xFF0F172A),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isDark) Color(0xFF3F3F46) else Color(0xFFF1F5F9)
                    ) {
                        Text(
                            text = "🚧 Coming Soon 🔒",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) Color(0xFFE4E4E7) else Color(0xFF475569),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = when (moduleName) {
                            "Grammar" -> "Maarif Modeli B1/B2 kazanımlarına uygun zamanlar, bağlaçlar, cümle kalıpları ve kural alıştırmaları içerik aşamasındadır. Çok yakında eklenecektir!"
                            "Reading" -> "Temaya özel okuma parçaları, metin içi kelime vurguları, paragraf tamamlama ve kavrama soruları içerik aşamasındadır. Çok yakında eklenecektir!"
                            "Listening" -> "Native speaker ses kayıtları, tematik diyaloglar, dinlediğini anlama ve telaffuz çalışmaları içerik aşamasındadır. Çok yakında eklenecektir!"
                            else -> "Bu modül yakında aktif olacaktır!"
                        },
                        fontSize = 13.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { comingSoonDialogModule = null },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color(0xFF3B82F6) else PrimaryBlue
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Anladım",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UnitCard(
    unit: EnglishUnit,
    onClick: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val titleColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
    val isYksPastExams = unit.id.contains("yks_past") || unit.id.contains("cikmis")
    val isNewLevel10OrGrade12 = unit.grade == 110 || unit.grade == 12 || unit.id.startsWith("lvl10_") || unit.id.startsWith("g12_")
    val isAcademicThemes = unit.grade == 109 || unit.grade == 11 || unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") || unit.id.startsWith("lvl10_t") || unit.id.startsWith("g12_t")

    val isHighSchoolTheme = unit.grade in 9..12 && !isYksPastExams && unit.id != "g12_tests_unit"
    val highSchoolCefr = when (unit.grade) {
        9 -> "B1.1"
        10 -> "B1.2"
        11 -> "B1.3"
        12 -> "B2.1"
        else -> ""
    }

    if (isHighSchoolTheme) {
        // Sade, kompakt liste kartı (Compact List Tile)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .testTag("unit_card_${unit.unitNumber}"),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = cardBg),
            border = BorderStroke(1.dp, cardBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Sol tarafta ünite ikonu (okul simgesi / emoji)
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isDark) Color(0xFF27272A) else Color(0xFFEFF6FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (unit.emoji.isNotBlank()) unit.emoji else "🏫",
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Hemen yanında başlık ("Theme 1: School Life") ve altında gri alt başlık ("Okul Yaşamı / Maarif Modeli - B1.1")
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    val displayTitle = if (unit.title.startsWith("Theme", ignoreCase = true)) {
                        unit.title
                    } else {
                        "Theme ${unit.unitNumber}: ${unit.title}"
                    }
                    Text(
                        text = displayTitle,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.5.sp,
                        color = titleColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    val modelName = if (unit.grade == 12) "MEB Müfredatı" else "Maarif Modeli"
                    val subtitleText = "${unit.turkishTitle} / $modelName - $highSchoolCefr"
                    Text(
                        text = subtitleText,
                        fontSize = 12.sp,
                        color = subColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // En sağda sadece tek bir tıklama oku (Chevron / >)
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Seç",
                    tint = if (isDark) Color(0xFFA1A1AA) else Color(0xFF94A3B8),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    } else {
        // Diğer sınıflar / Sınav üniteleri için standart kart
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .testTag("unit_card_${unit.unitNumber}"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = cardBg),
            border = BorderStroke(1.dp, cardBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isDark) Color(0xFF27272A)
                            else if (isYksPastExams) Color(0xFFFEF3C7)
                            else Color(0xFFEEF2FF)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = unit.emoji, fontSize = 20.sp)

                        Text(
                            text = when {
                                isYksPastExams -> "YKS"
                                isNewLevel10OrGrade12 -> "Deneme"
                                isAcademicThemes -> "Tema ${unit.unitNumber}"
                                unit.grade in 101..105 -> "Konu ${unit.unitNumber}"
                                else -> "Ünite ${unit.unitNumber}"
                            },
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color.White else (if (isYksPastExams) Color(0xFF92400E) else PrimaryBlue)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = unit.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = titleColor
                    )
                    Text(
                        text = unit.turkishTitle,
                        color = subColor,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium
                    )

                    val hasTests = unit.grade == 8 ||
                        isNewLevel10OrGrade12 ||
                        isAcademicThemes ||
                        (unit.grade == 101 && unit.unitNumber == 8) ||
                        (unit.grade == 102 && unit.unitNumber == 18) ||
                        (unit.grade == 103 && unit.unitNumber == 27) ||
                        (unit.grade == 105 && unit.unitNumber == 43)

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        if (!isNewLevel10OrGrade12) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                            ) {
                                Text(
                                    text = "${unit.words.size} Kelime",
                                    fontSize = 11.sp,
                                    color = if (isDark) Color.White else Color(0xFF475569),
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (hasTests) {
                            if (!isNewLevel10OrGrade12) {
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (isDark) Color(0xFF312E81) else (if (isYksPastExams) Color(0xFFFEF3C7) else Color(0xFFEDE9FE))
                            ) {
                                val badgeText = when {
                                    isYksPastExams -> "📜 70 Çıkmış Test (700 Soru)"
                                    isNewLevel10OrGrade12 -> "📝 60 Özgün Deneme (900+ Soru)"
                                    isAcademicThemes -> "📝 YDS & Kelime Testi"
                                    unit.grade == 8 -> "📝 LGS Testleri"
                                    unit.grade == 105 -> "📝 120 Soru Test"
                                    else -> "📝 30 Soru Test"
                                }
                                Text(
                                    text = badgeText,
                                    fontSize = 11.sp,
                                    color = if (isDark) Color(0xFFA5B4FC) else (if (isYksPastExams) Color(0xFF92400E) else Color(0xFF6366F1)),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "⭐⭐⭐", fontSize = 11.sp)
                    }
                }

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Seç",
                    tint = if (isDark) Color.White else PrimaryBlue,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun ActivitySelectorScreen(
    unit: EnglishUnit,
    stats: UserStats,
    onActivitySelected: (ActivityType) -> Unit,
    onBackClick: () -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)

    var popoverActivity by remember { mutableStateOf<ActivityType?>(null) }

    // Activities for this unit:
    val isCefrUnit = unit.grade in 201..206 || unit.id.startsWith("cefr_")
    val isHighSchoolTheme = unit.grade in 9..12 && !unit.id.contains("yks_past") && unit.id != "g12_tests_unit"
    val isPureTestUnit = unit.grade == 110 || unit.id == "g12_tests_unit" || unit.id.startsWith("yks_past") || unit.id.startsWith("lvl10_")
    val isAcademicThemes = unit.grade == 109 || unit.id.startsWith("lvl9_")
    val isExtracurricular = (unit.grade in 100..199) || unit.id.startsWith("lvl")
    val isLastUnitWithTests = (unit.grade == 101 && unit.unitNumber == 8) ||
                             (unit.grade == 102 && unit.unitNumber == 18) ||
                             (unit.grade == 103 && unit.unitNumber == 27) ||
                             (unit.grade == 105 && unit.unitNumber == 43)

    val unitActivities = remember(unit.grade, unit.id) {
        if (isCefrUnit) {
            listOf(
                ActivityType.VOCAB_QUIZ,
                ActivityType.MATCH_PAIRS,
                ActivityType.INLINE_CHOOSER,
                ActivityType.TESTS,
                ActivityType.FILL_BLANKS
            )
        } else if (isPureTestUnit) {
            listOf(ActivityType.TESTS)
        } else if (isHighSchoolTheme) {
            val hasTests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit).isNotEmpty()
            val list = mutableListOf(
                ActivityType.VOCAB_QUIZ,
                ActivityType.MATCH_PAIRS,
                ActivityType.MATCH_DEFINITIONS,
                ActivityType.INLINE_CHOOSER
            )
            if (hasTests) {
                list.add(ActivityType.TESTS)
            }
            list.add(ActivityType.FILL_BLANKS)
            list
        } else if (isAcademicThemes) {
            listOf(
                ActivityType.VOCAB_QUIZ,
                ActivityType.MATCH_PAIRS,
                ActivityType.MATCH_DEFINITIONS,
                ActivityType.INLINE_CHOOSER,
                ActivityType.TESTS
            )
        } else if (isExtracurricular) {
            if (isLastUnitWithTests) {
                listOf(
                    ActivityType.VOCAB_QUIZ,
                    ActivityType.MATCH_PAIRS,
                    ActivityType.PICTURE_WORD,
                    ActivityType.TESTS
                )
            } else {
                listOf(
                    ActivityType.VOCAB_QUIZ,
                    ActivityType.MATCH_PAIRS,
                    ActivityType.PICTURE_WORD
                )
            }
        } else if (unit.grade == 8) {
            ActivityType.values().filter { it != ActivityType.MATCH_DEFINITIONS }
        } else {
            ActivityType.values().filter { it != ActivityType.TESTS && it != ActivityType.MATCH_DEFINITIONS }
        }
    }

    val effectiveUnit = remember(unit) {
        if (unit.words.isEmpty() && isHighSchoolTheme) {
            unit.copy(words = HighSchoolCurriculumRepository.getSampleWordsForTheme(unit.grade, unit.unitNumber))
        } else {
            unit
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = if (isPureTestUnit || isAcademicThemes || isHighSchoolTheme) unit.title else "Ünite ${unit.unitNumber}: ${unit.title}",
            subtitle = unit.turkishTitle,
            stats = stats,
            onBackClick = onBackClick,
            onBadgesClick = onBadgesClick,
            onToggleTheme = onToggleTheme
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 14.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (isHighSchoolTheme) {
                item {
                    val levelBadge = when (unit.grade) {
                        9 -> "Maarif Modeli • B1.1 • 9. Sınıf"
                        10 -> "Maarif Modeli • B1.2 • 10. Sınıf"
                        11 -> "Maarif Modeli • B1.3 • 11. Sınıf"
                        12 -> "Klasik Müfredat • B2.1 • 12. Sınıf"
                        else -> "B1 Seviyesi"
                    }
                    val isMaarif = unit.grade in 9..11

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isDark) Color(0xFF1E1E24) else Color(0xFFFFFFFF)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isMaarif) {
                                        if (isDark) Color(0xFF1E1B4B) else Color(0xFFEEF2FF)
                                    } else {
                                        if (isDark) Color(0xFF451A03) else Color(0xFFFEF3C7)
                                    }
                                ) {
                                    Text(
                                        text = levelBadge,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isMaarif) {
                                            if (isDark) Color(0xFFA5B4FC) else Color(0xFF4F46E5)
                                        } else {
                                            if (isDark) Color(0xFFFBBF24) else Color(0xFFB45309)
                                        },
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }

                                Text(
                                    text = unit.emoji,
                                    fontSize = 26.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = unit.title,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isDark) Color.White else Color(0xFF0F172A)
                            )
                            Text(
                                text = unit.turkishTitle,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                            )

                            if (unit.description.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = unit.description,
                                    fontSize = 12.5.sp,
                                    color = if (isDark) Color(0xFFD4D4D8) else Color(0xFF475569),
                                    lineHeight = 17.sp
                                )
                            }
                        }
                    }
                }
            } else {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFFEF3C7),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "👑", fontSize = 28.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Etkinlikleri Tamamla, Altın Taç Kazan!",
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color.White else Color(0xFF78350F),
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "Etkinlik adımlarını tamamlayarak Altın Taç kazanabilirsin.",
                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF92400E),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }

            items(unitActivities) { activity ->
                val key = "${effectiveUnit.id}_${activity.name}"
                val step = stats.activityProgress[key] ?: 0

                ActivityNodeCard(
                    activity = activity,
                    unit = effectiveUnit,
                    step = step,
                    onClick = {
                        popoverActivity = activity
                    }
                )
            }
        }
    }

    // Popover Dialog on tapping a node
    popoverActivity?.let { activity ->
        val context = LocalContext.current
        val key = "${unit.id}_${activity.name}"
        val step = stats.activityProgress[key] ?: 0
        val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(activity, unit)
        val isMastered = step >= maxSteps
        val (popoverTitleTr, popoverTitleEn, popoverDesc) = getActivityDynamicInfo(activity, unit)
        val testsSummary = remember(unit, step) {
            if (activity == ActivityType.TESTS) {
                com.example.data.repository.UserProgressManager(context).getUnitTestsSummary(unit.id, maxSteps)
            } else null
        }

        Dialog(onDismissRequest = { popoverActivity = null }) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = if (isDark) Color(0xFF18181B) else Color.White,
                border = androidx.compose.foundation.BorderStroke(
                    width = if (isMastered) 2.dp else 1.dp,
                    color = if (isMastered) Color(0xFFF59E0B) else (if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0))
                ),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("activity_popover_${activity.name}")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Header Close Button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(
                            onClick = { popoverActivity = null },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Kapat",
                                tint = if (isDark) Color.White else Color(0xFF64748B)
                            )
                        }
                    }

                    // Node Icon / Crown
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(
                                if (isMastered) {
                                    Brush.linearGradient(
                                        listOf(Color(0xFFFFDF00), Color(0xFFF59E0B), Color(0xFFD97706))
                                    )
                                } else if (isDark) {
                                    Brush.linearGradient(listOf(Color(0xFF27272A), Color(0xFF3F3F46)))
                                } else {
                                    Brush.linearGradient(listOf(Color(0xFFEFF6FF), Color(0xFFDBEAFE)))
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isMastered) "👑" else activity.iconEmoji,
                            fontSize = if (isMastered) 38.sp else 34.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = popoverTitleTr,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 19.sp,
                        color = if (isDark) Color.White else Color(0xFF0F172A),
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = popoverTitleEn,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else PrimaryBlue,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = popoverDesc,
                        fontSize = 13.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Progress Indicator
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isMastered) {
                            if (isDark) Color(0xFF2E2207) else Color(0xFFFEF3C7)
                        } else {
                            if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isMastered) "Ustalık Seviyesi: Tamamlandı!" else "İlerleme Durumu",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isMastered) Color(0xFFD97706) else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B))
                                )
                                val isFillBlanksCefr = activity == ActivityType.FILL_BLANKS && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))
                                val progressText = if (activity == ActivityType.TESTS) {
                                    if (isMastered) "👑 $maxSteps/$maxSteps Test" else "$step / $maxSteps Test"
                                } else if (isFillBlanksCefr) {
                                    if (isMastered) "👑 $maxSteps/$maxSteps Egzersiz" else "$step / $maxSteps Egzersiz"
                                } else {
                                    if (isMastered) "👑 1 Altın Taç" else "Adım $step / $maxSteps"
                                }
                                Text(
                                    text = progressText,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isMastered) Color(0xFFD97706) else (if (isDark) Color.White else PrimaryBlue)
                                )
                            }

                            if (activity == ActivityType.TESTS && testsSummary != null && testsSummary.first > 0) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "✓",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.sp,
                                        color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${testsSummary.second} Doğru • ${testsSummary.third} Yanlış",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Visual Step Indicators (1..maxSteps)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                for (i in 1..maxSteps) {
                                    val isFilled = i <= step
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(
                                                if (isMastered) {
                                                    Color(0xFFF59E0B)
                                                } else if (isFilled) {
                                                    if (isDark) Color.White else PrimaryBlue
                                                } else {
                                                    if (isDark) Color(0xFF3F3F46) else Color(0xFFCBD5E1)
                                                }
                                            )
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // A straightforward "Start" button
                    Button(
                        onClick = {
                            val act = popoverActivity
                            popoverActivity = null
                            if (act != null) {
                                onActivitySelected(act)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("popover_start_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isMastered) Color(0xFFF59E0B) else (if (isDark) Color.White else PrimaryBlue),
                            contentColor = if (isMastered) Color.White else (if (isDark) Color.Black else Color.White)
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isMastered) "Tekrar Oyna / Practice" else "Başla / Start",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                softWrap = true
                            )
                        }
                    }
                }
            }
        }
    }
}

fun getActivityDynamicInfo(activity: ActivityType, unit: EnglishUnit?): Triple<String, String, String> {
    val isCefr = unit != null && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))
    val isHighSchoolTheme = unit != null && (unit.grade in 9..12 && !unit.id.contains("yks_past") && unit.id != "g12_tests_unit" && !unit.id.startsWith("lvl9_") && !unit.id.startsWith("g11_t"))
    if (isCefr || isHighSchoolTheme) {
        return when (activity) {
            ActivityType.VOCAB_QUIZ -> Triple(
                "Vocab Quiz",
                "Kelimeler & Test",
                "Kelimeleri öğren ve 4 şıklı test sorularını çöz"
            )
            ActivityType.MATCH_PAIRS -> Triple(
                "Match the Pairs",
                "Kelime Eşleştirme",
                "İngilizce ve Türkçe kelimeleri birbiriyle eşleştir"
            )
            ActivityType.MATCH_DEFINITIONS -> Triple(
                "Match the Definitions",
                "Tanım Eşleştirme",
                "5 kelime ve 5 İngilizce tanımı birbiriyle eşleştir"
            )
            ActivityType.INLINE_CHOOSER -> Triple(
                "Choose Right Word",
                "Doğru Kelimeyi Seç",
                "Cümledeki doğru kelime kutucuğuna tıkla"
            )
            ActivityType.TESTS -> {
                val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                val count = if (tests.isNotEmpty()) tests.size else 10
                Triple(
                    "Quizzes",
                    "Tests • $count Test (${count * 10} Soru)",
                    "10 soruluk testler ile konuyu pekiştir"
                )
            }
            ActivityType.FILL_BLANKS -> {
                Triple(
                    "Fill in the Blanks",
                    "Boşluk Doldurma",
                    "Kelimeleri kutudan seçip cümledeki yerine yerleştir"
                )
            }
            else -> Triple(activity.titleTr, activity.titleEn, activity.description)
        }
    }

    if (activity == ActivityType.TESTS && unit != null) {
        return when (unit.grade) {
            101 -> Triple(
                "Level 1 Testleri (Cümle Tamamlama)",
                "Sentence Completion • 3 Tests (30 Qs)",
                "Her biri 10 soruluk 3 cümle tamamlama testi (Toplam 30 Soru)"
            )
            102 -> Triple(
                "Level 2 Testleri (Kelime Tanımları)",
                "Word Definitions • 3 Tests (30 Qs)",
                "Her biri 10 soruluk 3 kelime tanımı testi (Toplam 30 Soru)"
            )
            103 -> Triple(
                "Level 3 Testleri (Zıt Anlamlılar)",
                "Antonyms & Opposites • 3 Tests (30 Qs)",
                "Her biri 10 soruluk 3 zıt anlamlı kelime testi (Toplam 30 Soru)"
            )
            105 -> Triple(
                "Level 5 Testleri (12 Kapsamlı Test)",
                "Comprehensive Tests • 12 Tests (120 Qs)",
                "Zıt anlamlılar, zamanlar ve tanımlar içeren 12 test (Toplam 120 Soru)"
            )
            110, 12 -> {
                val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                if (unit.id.contains("yks_past") || unit.id.contains("cikmis")) {
                    Triple(
                        "YKS Past Exam Questions",
                        "YKS Çıkmış Sorular • ${tests.size} Test (${tests.size * 10} Soru)",
                        "ÖSYM YDT İngilizce sınavlarında çıkmış sorulardan derlenen ${tests.size} resmî test"
                    )
                } else if (unit.id.startsWith("hs_g12_")) {
                    Triple(
                        "${unit.title} Testleri",
                        "Theme Tests • ${tests.size} Test (${tests.size * 10} Soru)",
                        "12. Sınıf ${unit.turkishTitle} konusunu pekiştiren ${tests.size} kapsamlı test"
                    )
                } else {
                    Triple(
                        "YKS-DİL & YDS Sınav Testleri",
                        "Exam Tests • ${tests.size} Test (${tests.size * 10} Soru)",
                        "Her biri 10 soruluk ${tests.size} kapsamlı deneme testi"
                    )
                }
            }
            109, 11 -> {
                val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                Triple(
                    "${unit.title} Testleri",
                    "Vocabulary Tests • ${tests.size} Test (${tests.size * 10} Soru)",
                    "Her biri 10 soruluk ${tests.size} kelime testi (Toplam ${tests.size * 10} Soru)"
                )
            }
            else -> {
                if (unit.id.contains("yks_past") || unit.id.contains("cikmis")) {
                    val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                    Triple(
                        "YKS Past Exam Questions",
                        "YKS Çıkmış Sorular • ${tests.size} Test (${tests.size * 10} Soru)",
                        "ÖSYM YDT İngilizce sınavlarında çıkmış sorulardan derlenen ${tests.size} resmî test"
                    )
                } else if (unit.id.startsWith("lvl10_") || unit.id.startsWith("g12_")) {
                    val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                    Triple(
                        "YKS-DİL & YDS Sınav Testleri",
                        "Exam Tests • ${tests.size} Test (${tests.size * 10} Soru)",
                        "Her biri 10 soruluk ${tests.size} kapsamlı deneme testi"
                    )
                } else if (unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_")) {
                    val tests = com.example.data.repository.ExtracurricularTestsRepository.getTestsForUnit(unit)
                    Triple(
                        "${unit.title} Testleri",
                        "Vocabulary Tests • ${tests.size} Test (${tests.size * 10} Soru)",
                        "Her biri 10 soruluk ${tests.size} kelime testi (Toplam ${tests.size * 10} Soru)"
                    )
                } else {
                    Triple(activity.titleTr, activity.titleEn, activity.description)
                }
            }
        }
    }
    val isAcademicThemes = unit != null && (unit.grade == 109 || unit.grade == 11 || unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") || unit.id.startsWith("lvl10_t") || unit.id.startsWith("g12_t"))
    if (isAcademicThemes) {
        when (activity) {
            ActivityType.VOCAB_QUIZ -> return Triple(
                "Kelime Testi (50 Soru)",
                "Vocab Quiz • 50 Questions (3 Adım)",
                "Ünitedeki tüm 50 kelimeyi tek seferde içeren kapsamlı test (3 Adım)"
            )
            ActivityType.MATCH_PAIRS -> return Triple(
                "Kelime Çiftlerini Eşleştir (8 Tur)",
                "Match the Pairs • 8 Rounds (3 Adım)",
                "8 turda toplam 48 kelimeyi iki sütunda eşleştir (3 Adım)"
            )
            ActivityType.MATCH_DEFINITIONS -> return Triple(
                "Tanımlarla Eşleştir (10 Tur)",
                "Match with Definitions • 10 Rounds (3 Adım)",
                "10 turda toplam 50 kelime tanımını eşleştir (3 Adım)"
            )
            ActivityType.INLINE_CHOOSER -> return Triple(
                "Doğru Kelimeyi Seç",
                "Choose Right Word • 3 Adım",
                "Cümledeki doğru kelime kutucuğuna tıkla (3 Adım • Toplam 30 Cümle)"
            )
            else -> {}
        }
    }
    return Triple(activity.titleTr, activity.titleEn, activity.description)
}

/**
 * 5-Step Circular Progress Ring Node Card:
 * Wraps each activity node in an outer circular Canvas progress bar inspired by Duolingo.
 * Every completion fills 20% (1/5) of the ring.
 * When mastered (5/5), the activity circle transforms into a vibrant shiny Gold Theme with a Gold Crown icon.
 */
@Composable
fun ActivityNodeCard(
    activity: ActivityType,
    unit: EnglishUnit? = null,
    step: Int,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val isDark = LocalIsDarkMode.current
    val maxSteps = com.example.data.repository.UserProgressManager.getMaxStepsForActivity(activity, unit)
    val isMastered = step >= maxSteps
    val (nodeTitleTr, nodeTitleEn, _) = getActivityDynamicInfo(activity, unit)
    val testsSummary = remember(unit, step) {
        if (activity == ActivityType.TESTS && unit != null) {
            com.example.data.repository.UserProgressManager(context).getUnitTestsSummary(unit.id, maxSteps)
        } else null
    }

    val cardBg = if (isMastered) {
        if (isDark) Color(0xFF261D07) else Color(0xFFFFFBEB)
    } else {
        if (isDark) Color(0xFF141414) else Color.White
    }

    val cardBorder = if (isMastered) {
        Color(0xFFF59E0B)
    } else {
        if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    }

    val titleColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("activity_card_${activity.name}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isMastered) 1.8.dp else 1.dp,
            color = cardBorder
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Circular Progress Ring around the Node
            Box(
                modifier = Modifier
                    .size(76.dp),
                contentAlignment = Alignment.Center
            ) {
                // Outer Canvas Progress Ring
                val sweepAngle = (step.coerceIn(0, maxSteps).toFloat() / maxSteps.toFloat()) * 360f
                val ringTrackColor = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0)
                val ringProgressColor = if (isMastered) Color(0xFFF59E0B) else (if (isDark) Color.White else PrimaryBlue)

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val strokeWidth = 5.5.dp.toPx()
                    val inset = strokeWidth / 2f
                    val arcSize = androidx.compose.ui.geometry.Size(
                        size.width - strokeWidth,
                        size.height - strokeWidth
                    )

                    // Background track ring
                    drawArc(
                        color = ringTrackColor,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
                        size = arcSize,
                        style = Stroke(width = strokeWidth)
                    )

                    // Active progress sweep (20% per step)
                    if (sweepAngle > 0f) {
                        drawArc(
                            color = ringProgressColor,
                            startAngle = -90f,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                }

                // Inner Circle Button
                val innerBrush = if (isMastered) {
                    Brush.linearGradient(
                        listOf(Color(0xFFFFDF00), Color(0xFFF59E0B), Color(0xFFD97706))
                    )
                } else if (isDark) {
                    Brush.linearGradient(listOf(Color(0xFF27272A), Color(0xFF3F3F46)))
                } else {
                    SolidColor(
                        when (activity) {
                            ActivityType.VOCAB_QUIZ -> Color(0xFFEFF6FF)
                            ActivityType.MATCH_PAIRS -> Color(0xFFF0FDF4)
                            ActivityType.PICTURE_WORD -> Color(0xFFFEF3C7)
                            ActivityType.ODD_ONE_OUT -> Color(0xFFFFFBEB)
                            ActivityType.INLINE_CHOOSER -> Color(0xFFFAF5FF)
                            ActivityType.FILL_BLANKS -> Color(0xFFFFF7ED)
                            ActivityType.TESTS -> Color(0xFFFDF2F8)
                            ActivityType.MATCH_DEFINITIONS -> Color(0xFFF0FDF4)
                        }
                    )
                }

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(innerBrush),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isMastered) "👑" else activity.iconEmoji,
                        fontSize = if (isMastered) 28.sp else 24.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Activity Info & Progress indicator
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = nodeTitleTr,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = titleColor
                    )
                    if (isMastered) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF59E0B)
                        ) {
                            Text(
                                text = "👑 Usta",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Text(
                    text = nodeTitleEn,
                    color = if (isMastered) Color(0xFFD97706) else (if (isDark) Color.White else PrimaryBlue),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(2.dp))

                val isCefrUnit = unit != null && (unit.grade in 201..206 || unit.id.startsWith("cefr_"))
                val isFillBlanksCefr = activity == ActivityType.FILL_BLANKS && isCefrUnit
                val progressLabel = if (activity == ActivityType.TESTS) {
                    if (isMastered) "$maxSteps / $maxSteps Test Tamamlandı! 👑" else "$step / $maxSteps Test Tamamlandı"
                } else if (isFillBlanksCefr) {
                    if (isMastered) "$maxSteps / $maxSteps Egzersiz Tamamlandı! 👑" else "$step / $maxSteps Egzersiz Tamamlandı"
                } else {
                    if (isMastered) "1 Altın Taç Kazanıldı! ($maxSteps/$maxSteps)" else "İlerleme: Adım $step / $maxSteps"
                }

                Text(
                    text = progressLabel,
                    color = if (isMastered) Color(0xFFD97706) else subColor,
                    fontSize = 12.sp,
                    fontWeight = if (isMastered) FontWeight.Bold else FontWeight.Normal
                )

                if (activity == ActivityType.TESTS && testsSummary != null && testsSummary.first > 0) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "✓",
                            color = if (isDark) Color(0xFF4ADE80) else Color(0xFF16A34A),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${testsSummary.second} Doğru • ${testsSummary.third} Yanlış",
                            color = if (isDark) Color(0xFF4ADE80) else Color(0xFF15803D),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Popover prompt / play button
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(
                        if (isMastered) Color(0xFFF59E0B) else (if (isDark) Color.White else PrimaryBlue)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Detay",
                    tint = if (isMastered) Color.White else (if (isDark) Color.Black else Color.White),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

