package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.cefr.CefrLevel
import com.example.data.cefr.CefrLevelCode
import com.example.data.cefr.CefrModuleInfo
import com.example.data.cefr.CefrModuleType
import com.example.data.cefr.CefrRepository
import com.example.data.cefr.CefrTopic
import com.example.data.model.UserStats
import com.example.data.model.VocabWord
import com.example.ui.components.AppGameHeader
import com.example.ui.components.MascotMood
import com.example.ui.components.MascotOwl
import com.example.ui.theme.LocalIsDarkMode
import com.example.ui.theme.PrimaryBlue
import com.example.util.TtsHelper
import kotlinx.coroutines.launch

/**
 * SCREEN 1: CEFR Level Selection Screen
 * Displays the 6 main CEFR level cards (A1, A2, B1, B1+, B2, C1)
 */
@Composable
fun CefrLevelSelectScreen(
    stats: UserStats,
    onLevelSelected: (CefrLevelCode) -> Unit,
    onBackClick: () -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)

    val levels = CefrRepository.allLevels

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = "CEFR Levels",
            subtitle = "Avrupa Ortak Dil Çerçevesi (A1 - C1)",
            stats = stats,
            onBackClick = onBackClick,
            onBadgesClick = onBadgesClick,
            onToggleTheme = onToggleTheme
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero CEFR Banner
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFEEF2FF),
                    border = BorderStroke(1.dp, if (isDark) Color(0xFF374151) else Color(0xFFC7D2FE)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MascotOwl(mood = MascotMood.CELEBRATING, size = 68)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "CEFR Dil Standardı 🇪🇺",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else PrimaryBlue,
                                fontSize = 17.sp
                            )
                            Text(
                                text = "Uluslararası standartlarda A1'den C1'e kadar 6 kapsamlı seviye ve toplam 102 konu başlığı ile İngilizceyi modüler olarak öğren!",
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
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Seviyenizi Seçin (6 Temel Basamak)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0)
                    ) {
                        Text(
                            text = "102 Konu",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color.White else Color(0xFF334155),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // 6 CEFR Level Cards
            items(levels) { level ->
                CefrLevelCard(
                    level = level,
                    onClick = { onLevelSelected(level.info) }
                )
            }
        }
    }
}

/**
 * Individual CEFR Level Card
 */
@Composable
fun CefrLevelCard(
    level: CefrLevel,
    onClick: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF2E2E2E) else Color(0xFFE2E8F0)
    val accentColor = Color(level.info.colorHex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("cefr_card_${level.info.code}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, cardBorder),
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
                // Large Badge for CEFR Level Code (e.g. A1, A2, B1, B1+, B2, C1)
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(accentColor.copy(alpha = if (isDark) 0.25f else 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = level.info.code,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = accentColor
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = level.info.title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color.White else Color(0xFF0F172A)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = level.info.emoji, fontSize = 16.sp)
                    }

                    Text(
                        text = level.info.subtitleTr,
                        fontSize = 12.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = accentColor.copy(alpha = if (isDark) 0.2f else 0.12f)
                        ) {
                            Text(
                                text = "📚 ${level.topics.size} Topics (Konu)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9)
                        ) {
                            Text(
                                text = "4 Modül",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Seviyeyi Aç",
                    tint = accentColor,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = level.info.description,
                fontSize = 12.sp,
                color = if (isDark) Color(0xFF94A3B8) else Color(0xFF64748B),
                lineHeight = 16.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Module pills indicator (Vocabulary Active, Grammar, Reading, Listening Coming Soon)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                level.modules.forEach { module ->
                    val isAvail = module.isAvailable
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isAvail) (if (isDark) Color(0xFF064E3B) else Color(0xFFD1FAE5)) else (if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp, horizontal = 2.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = module.emoji, fontSize = 10.sp)
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = module.title,
                                fontSize = 10.sp,
                                fontWeight = if (isAvail) FontWeight.Bold else FontWeight.Normal,
                                color = if (isAvail) (if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857)) else (if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)),
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * SCREEN 2: CEFR Module Selection Screen
 * Displays the module dashboard for the selected CEFR level (e.g. Vocabulary active,
 * with placeholders/disabled badges for future Grammar, Reading, and Listening).
 */
@Composable
fun CefrModuleSelectScreen(
    levelCode: CefrLevelCode,
    stats: UserStats,
    onModuleSelected: (CefrModuleType) -> Unit,
    onBackClick: () -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBorder = if (isDark) Color(0xFF2E2E2E) else Color(0xFFE2E8F0)

    val level = remember(levelCode) { CefrRepository.getLevel(levelCode) }
    val accentColor = Color(level.info.colorHex)

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBg)
                .navigationBarsPadding()
        ) {
            AppGameHeader(
                title = level.info.title,
                subtitle = "Modül Seçimi (Module Dashboard)",
                stats = stats,
                onBackClick = onBackClick,
                onBadgesClick = onBadgesClick,
                onToggleTheme = onToggleTheme
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 10.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Level Summary Header
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = if (isDark) Color(0xFF141414) else Color.White,
                        border = BorderStroke(1.dp, cardBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(accentColor.copy(alpha = if (isDark) 0.25f else 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = level.info.code,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Black,
                                    color = accentColor
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${level.info.title} (${level.info.subtitleTr})",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color.White else Color(0xFF0F172A)
                                )
                                Text(
                                    text = level.info.description,
                                    fontSize = 12.sp,
                                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                                    lineHeight = 16.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Öğrenme Modülleri (Skill Modules)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                        modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                    )
                }

                // 4 Module Cards
                items(level.modules) { module ->
                    CefrModuleCard(
                        module = module,
                        levelColor = accentColor,
                        onClick = {
                            if (module.isAvailable) {
                                onModuleSelected(module.type)
                            } else {
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "${module.title} modülü yakında aktif olacaktır! 🚀"
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}

/**
 * Individual Module Card (Vocabulary active, Grammar/Reading/Listening coming soon)
 */
@Composable
fun CefrModuleCard(
    module: CefrModuleInfo,
    levelColor: Color,
    onClick: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (module.isAvailable) {
        if (isDark) levelColor.copy(alpha = 0.5f) else levelColor.copy(alpha = 0.35f)
    } else {
        if (isDark) Color(0xFF262626) else Color(0xFFE2E8F0)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("module_card_${module.type.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.5.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (module.isAvailable && !isDark) 3.dp else 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Module Icon Box
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (module.isAvailable) levelColor.copy(alpha = if (isDark) 0.25f else 0.15f)
                        else (if (isDark) Color(0xFF262626) else Color(0xFFF1F5F9))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = module.emoji, fontSize = 26.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = module.title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (module.isAvailable) (if (isDark) Color.White else Color(0xFF0F172A))
                               else (if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8))
                    )

                    // Status Badge
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (module.isAvailable) (if (isDark) Color(0xFF064E3B) else Color(0xFFD1FAE5))
                               else (if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                    ) {
                        Text(
                            text = module.badgeText,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (module.isAvailable) (if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857))
                                   else (if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = module.description,
                    fontSize = 12.sp,
                    color = if (module.isAvailable) (if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B))
                           else (if (isDark) Color(0xFF52525B) else Color(0xFF94A3B8)),
                    lineHeight = 16.sp
                )

                if (module.isAvailable && module.countLabel.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "🎯 ${module.countLabel} • Hazır",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = levelColor
                    )
                }
            }

            if (module.isAvailable) {
                Surface(
                    shape = CircleShape,
                    color = levelColor.copy(alpha = if (isDark) 0.25f else 0.15f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Başla",
                            tint = levelColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Kilitli",
                    tint = if (isDark) Color(0xFF52525B) else Color(0xFFCBD5E1),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

/**
 * SCREEN 3: CEFR Topic List Screen
 * Displays the list of specific topics for the selected level and module.
 */
@Composable
fun CefrTopicListScreen(
    levelCode: CefrLevelCode,
    moduleType: CefrModuleType,
    stats: UserStats,
    onTopicSelected: (CefrTopic) -> Unit,
    onBackClick: () -> Unit,
    onBadgesClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBorder = if (isDark) Color(0xFF2E2E2E) else Color(0xFFE2E8F0)

    val level = remember(levelCode) { CefrRepository.getLevel(levelCode) }
    val topics = level.topics
    val accentColor = Color(level.info.colorHex)

    var searchQuery by remember { mutableStateOf("") }
    val filteredTopics = remember(searchQuery, topics) {
        if (searchQuery.isBlank()) topics
        else topics.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.turkishTitle.contains(searchQuery, ignoreCase = true) ||
            it.topicNumber.toString() == searchQuery.trim()
        }
    }

    var selectedTopicForPreview by remember { mutableStateOf<CefrTopic?>(null) }
    val ttsHelper = remember { TtsHelper(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        AppGameHeader(
            title = "${level.info.code} • ${moduleType.title}",
            subtitle = "${level.info.title} (${topics.size} Konu)",
            stats = stats,
            onBackClick = onBackClick,
            onBadgesClick = onBadgesClick,
            onToggleTheme = onToggleTheme
        )

        // Search Bar & Topic Count Row
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("cefr_topic_search"),
                placeholder = {
                    Text(
                        text = "Konu ara (örn: ${topics.firstOrNull()?.title ?: "Food"})...",
                        fontSize = 13.sp,
                        color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Ara",
                        tint = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Temizle",
                                tint = if (isDark) Color.White else Color.Black
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = accentColor,
                    unfocusedBorderColor = cardBorder,
                    focusedContainerColor = if (isDark) Color(0xFF141414) else Color.White,
                    unfocusedContainerColor = if (isDark) Color(0xFF141414) else Color.White
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Konu Listesi (${filteredTopics.size}/${topics.size})",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                )

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = accentColor.copy(alpha = if (isDark) 0.2f else 0.12f)
                ) {
                    Text(
                        text = "${level.info.code} Standardı",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }

        // Topics List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 6.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filteredTopics, key = { it.id }) { topic ->
                CefrTopicCard(
                    topic = topic,
                    levelColor = accentColor,
                    onClick = {
                        selectedTopicForPreview = topic
                    },
                    onQuickPractice = {
                        onTopicSelected(topic)
                    }
                )
            }
        }
    }

    // Topic Detail & Vocabulary Preview Dialog
    selectedTopicForPreview?.let { topic ->
        CefrTopicDetailDialog(
            topic = topic,
            levelColor = accentColor,
            ttsHelper = ttsHelper,
            onDismiss = { selectedTopicForPreview = null },
            onStartPractice = {
                selectedTopicForPreview = null
                onTopicSelected(topic)
            }
        )
    }
}

/**
 * Individual Topic Card in Topic List
 */
@Composable
fun CefrTopicCard(
    topic: CefrTopic,
    levelColor: Color,
    onClick: () -> Unit,
    onQuickPractice: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF2E2E2E) else Color(0xFFE2E8F0)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("cefr_topic_item_${topic.topicNumber}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Topic Number Badge
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(levelColor.copy(alpha = if (isDark) 0.25f else 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "#${topic.topicNumber}",
                        fontWeight = FontWeight.Bold,
                        color = levelColor,
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = topic.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color.White else Color(0xFF0F172A),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = topic.emoji, fontSize = 14.sp)
                    }

                    Text(
                        text = topic.turkishTitle,
                        fontSize = 12.sp,
                        color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Practice Button
                Button(
                    onClick = onQuickPractice,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = levelColor),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("practice_topic_${topic.topicNumber}")
                ) {
                    Text(
                        text = "Çalış",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            if (topic.words.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))

                // Preview chips of first 3 words
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    topic.words.take(3).forEach { word ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isDark) Color(0xFF222222) else Color(0xFFF1F5F9)
                        ) {
                            Text(
                                text = "${word.emoji} ${word.english}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (isDark) Color(0xFFD4D4D8) else Color(0xFF334155),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                maxLines = 1
                            )
                        }
                    }

                    if (topic.words.size > 3) {
                        Text(
                            text = "+${topic.words.size - 3} daha",
                            fontSize = 11.sp,
                            color = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

/**
 * Topic Detail Dialog with vocabulary words and interactive TTS voice
 */
@Composable
fun CefrTopicDetailDialog(
    topic: CefrTopic,
    levelColor: Color,
    ttsHelper: TtsHelper,
    onDismiss: () -> Unit,
    onStartPractice: () -> Unit
) {
    val isDark = LocalIsDarkMode.current
    val dialogBg = if (isDark) Color(0xFF18181B) else Color.White

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = dialogBg,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = levelColor.copy(alpha = if (isDark) 0.25f else 0.15f)
                        ) {
                            Text(
                                text = "#${topic.topicNumber}",
                                fontWeight = FontWeight.Bold,
                                color = levelColor,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = topic.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.White else Color(0xFF0F172A),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = topic.turkishTitle,
                                fontSize = 12.sp,
                                color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                            )
                        }
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Kapat",
                            tint = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = topic.description,
                    fontSize = 12.sp,
                    color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569),
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Konu Kelimeleri (${topic.words.size} Kelime):",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color(0xFF1E293B)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Words scroll list
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 280.dp)
                ) {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(topic.words) { word ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isDark) Color(0xFF27272A) else Color(0xFFF8FAFC),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF3F3F46) else Color(0xFFE2E8F0)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = word.emoji, fontSize = 20.sp)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = word.english,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = if (isDark) Color.White else Color(0xFF0F172A)
                                        )
                                        Text(
                                            text = word.turkish,
                                            fontSize = 12.sp,
                                            color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF475569)
                                        )
                                        if (word.exampleSentence.isNotBlank()) {
                                            Text(
                                                text = "\"${word.exampleSentence}\"",
                                                fontSize = 11.sp,
                                                color = if (isDark) Color(0xFF71717A) else Color(0xFF64748B),
                                                lineHeight = 14.sp,
                                                modifier = Modifier.padding(top = 2.dp)
                                            )
                                        }
                                    }

                                    IconButton(
                                        onClick = { ttsHelper.speak(word.english) },
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Dinle",
                                            tint = levelColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bottom Start Button
                Button(
                    onClick = onStartPractice,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = levelColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("dialog_start_practice")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Başla",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Alıştırmalara Başla (Test & Oyunlar)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}
