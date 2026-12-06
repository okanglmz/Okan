package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BadgeItem
import com.example.data.model.UserStats
import com.example.ui.components.MascotMood
import com.example.ui.components.MascotOwl
import com.example.ui.theme.CheerfulOrange
import com.example.ui.theme.PlayfulGreen
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow

import com.example.ui.theme.LocalIsDarkMode

@Composable
fun ProfileBadgesScreen(
    stats: UserStats,
    badges: List<BadgeItem>,
    onBackClick: () -> Unit,
    onToggleTheme: (() -> Unit)? = null
) {
    val isDark = LocalIsDarkMode.current
    val screenBg = if (isDark) Color(0xFF000000) else Color(0xFFF8FAFC)
    val cardBg = if (isDark) Color(0xFF141414) else Color.White
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
            .navigationBarsPadding()
    ) {
        // Header
        Surface(
            color = cardBg,
            border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
            shadowElevation = if (isDark) 0.dp else 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Geri",
                            tint = if (isDark) Color.White else Color(0xFF1E293B)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Gelişimim & Rozetlerim",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                }

                if (onToggleTheme != null) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Color(0xFF27272A) else Color(0xFFF1F5F9))
                    ) {
                        Text(text = if (isDark) "☀️" else "🌙", fontSize = 15.sp)
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Student Profile Hero Banner
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = if (isDark) Color(0xFF1E1E1E) else Color(0xFFEEF2FF),
                    border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                    shadowElevation = if (isDark) 0.dp else 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        MascotOwl(mood = MascotMood.HAPPY, size = 90)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Harika İlerliyorsun! 🌟",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = if (isDark) Color.White else PrimaryBlue
                        )
                        Text(
                            text = "Her gün düzenli çalışarak yeni rozetler aç!",
                            color = subTextColor,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Stats Grid Row (No XP, Crown & Streak focus)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            StatBox(
                                title = "Altın Taç",
                                value = "${stats.crowns}",
                                icon = "👑",
                                color = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706),
                                isDark = isDark
                            )
                            StatBox(
                                title = "Yıldızlar",
                                value = "${stats.stars}",
                                icon = "⭐",
                                color = if (isDark) Color.White else Color(0xFFCA8A04),
                                isDark = isDark
                            )
                            StatBox(
                                title = "Günlük Seri",
                                value = "${stats.streakDays} Gün",
                                icon = "🔥",
                                color = if (isDark) Color.White else CheerfulOrange,
                                isDark = isDark
                            )
                        }
                    }
                }
            }

            // Crown Mastery Progress
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Taç Ustalığı (Crown Mastery)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = textColor
                            )
                            Text(
                                text = "${stats.crowns} / 10 Taç",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        val progressFraction = (stats.crowns % 10) / 10f
                        LinearProgressIndicator(
                            progress = { progressFraction.coerceIn(0.1f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            color = if (isDark) Color(0xFFFBBF24) else Color(0xFFF59E0B),
                            trackColor = if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0),
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Kazanılan Rozetler (Level Badges)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = textColor,
                    modifier = Modifier.padding(start = 4.dp, top = 6.dp)
                )
            }

            items(badges) { badge ->
                BadgeCard(badge = badge, isDark = isDark)
            }
        }
    }
}

@Composable
fun StatBox(
    title: String,
    value: String,
    icon: String,
    color: Color,
    isDark: Boolean = false
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isDark) Color(0xFF27272A) else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) Color(0xFF404040) else Color(0xFFE2E8F0)),
        shadowElevation = if (isDark) 0.dp else 1.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, fontSize = 22.sp)
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                color = color
            )
            Text(
                text = title,
                fontSize = 11.sp,
                color = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)
            )
        }
    }
}

@Composable
fun BadgeCard(badge: BadgeItem, isDark: Boolean = false) {
    val cardBg = if (isDark) {
        if (badge.isUnlocked) Color(0xFF141414) else Color(0xFF0D0D0D)
    } else {
        if (badge.isUnlocked) Color.White else Color(0xFFF8FAFC)
    }
    val cardBorder = if (isDark) Color(0xFF333333) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color.White else Color(0xFF0F172A)
    val subTextColor = if (isDark) Color(0xFFA1A1AA) else Color(0xFF64748B)

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = androidx.compose.foundation.BorderStroke(1.dp, cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else if (badge.isUnlocked) 2.dp else 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(
                        if (badge.isUnlocked) {
                            if (isDark) Color.White else SunnyYellow
                        } else {
                            if (isDark) Color(0xFF27272A) else Color(0xFFE2E8F0)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (badge.isUnlocked) {
                    Text(text = badge.iconEmoji, fontSize = 24.sp)
                } else {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Kilitli",
                        tint = if (isDark) Color(0xFF71717A) else Color(0xFF94A3B8),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = badge.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = if (badge.isUnlocked) textColor else subTextColor
                    )
                    if (badge.isUnlocked) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "✓ Kazanıldı",
                            fontSize = 11.sp,
                            color = if (isDark) Color.White else PlayfulGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(
                    text = badge.description,
                    fontSize = 12.sp,
                    color = subTextColor
                )
            }
        }
    }
}
