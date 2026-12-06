package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SunnyYellow

enum class MascotMood {
    HAPPY,
    CHEERING,
    THINKING,
    CELEBRATING
}

@Composable
fun MascotOwl(
    modifier: Modifier = Modifier,
    mood: MascotMood = MascotMood.HAPPY,
    size: Int = 110,
    enableInternalBounce: Boolean = true
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mascot_anim")
    val bounceY by if (enableInternalBounce) {
        infiniteTransition.animateFloat(
            initialValue = -3f,
            targetValue = 3f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bounce"
        )
    } else {
        androidx.compose.runtime.remember { androidx.compose.runtime.mutableFloatStateOf(0f) }
    }

    Canvas(
        modifier = modifier
            .size(size.dp)
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f + bounceY

        // Colors
        val bodyColor = Color(0xFF4F46E5) // Vibrant Indigo
        val bellyColor = Color(0xFFE0E7FF) // Soft Lavender White
        val beakColor = SunnyYellow
        val eyeWhite = Color.White
        val pupilColor = Color(0xFF1E1B4B)
        val cheekPink = Color(0xFFFDA4AF)
        val capColor = Color(0xFF1E293B)
        val tasselGold = Color(0xFFF59E0B)

        // 1. Owl Body (rounded egg shape)
        drawOval(
            color = bodyColor,
            topLeft = Offset(cx - w * 0.38f, cy - h * 0.32f),
            size = Size(w * 0.76f, h * 0.76f)
        )

        // 2. Ears / Horn tufts
        val leftEar = Path().apply {
            moveTo(cx - w * 0.32f, cy - h * 0.22f)
            lineTo(cx - w * 0.26f, cy - h * 0.44f)
            lineTo(cx - w * 0.12f, cy - h * 0.30f)
            close()
        }
        drawPath(leftEar, color = bodyColor)

        val rightEar = Path().apply {
            moveTo(cx + w * 0.12f, cy - h * 0.30f)
            lineTo(cx + w * 0.26f, cy - h * 0.44f)
            lineTo(cx + w * 0.32f, cy - h * 0.22f)
            close()
        }
        drawPath(rightEar, color = bodyColor)

        // 3. Belly
        drawOval(
            color = bellyColor,
            topLeft = Offset(cx - w * 0.24f, cy),
            size = Size(w * 0.48f, h * 0.42f)
        )

        // Belly feathers pattern (small cute arcs)
        drawArc(
            color = Color(0xFFC7D2FE),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(cx - w * 0.12f, cy + h * 0.12f),
            size = Size(w * 0.24f, h * 0.10f),
            style = Stroke(width = 3f)
        )

        // 4. Large friendly eyes
        val eyeRadius = w * 0.14f
        val eyeY = cy - h * 0.08f
        // Left Eye
        drawCircle(color = eyeWhite, radius = eyeRadius, center = Offset(cx - w * 0.16f, eyeY))
        // Right Eye
        drawCircle(color = eyeWhite, radius = eyeRadius, center = Offset(cx + w * 0.16f, eyeY))

        // Pupils
        val pupilRadius = w * 0.07f
        val pupilOffsetY = if (mood == MascotMood.THINKING) -4f else 0f
        drawCircle(color = pupilColor, radius = pupilRadius, center = Offset(cx - w * 0.14f, eyeY + pupilOffsetY))
        drawCircle(color = pupilColor, radius = pupilRadius, center = Offset(cx + w * 0.14f, eyeY + pupilOffsetY))

        // Eye highlights
        drawCircle(color = Color.White, radius = pupilRadius * 0.4f, center = Offset(cx - w * 0.16f, eyeY - 4f))
        drawCircle(color = Color.White, radius = pupilRadius * 0.4f, center = Offset(cx + w * 0.12f, eyeY - 4f))

        // Cheeks
        drawCircle(color = cheekPink, radius = w * 0.06f, center = Offset(cx - w * 0.26f, cy + h * 0.06f))
        drawCircle(color = cheekPink, radius = w * 0.06f, center = Offset(cx + w * 0.26f, cy + h * 0.06f))

        // 5. Beak
        val beak = Path().apply {
            moveTo(cx - w * 0.07f, cy - h * 0.02f)
            lineTo(cx + w * 0.07f, cy - h * 0.02f)
            lineTo(cx, cy + h * 0.10f)
            close()
        }
        drawPath(beak, color = beakColor)

        // 6. Wings
        val leftWing = Path().apply {
            moveTo(cx - w * 0.36f, cy - h * 0.10f)
            quadraticTo(
                cx - w * 0.52f, cy + h * 0.16f,
                cx - w * 0.32f, cy + h * 0.26f
            )
            close()
        }
        drawPath(leftWing, color = Color(0xFF3730A3))

        val rightWing = Path().apply {
            moveTo(cx + w * 0.36f, cy - h * 0.10f)
            quadraticTo(
                cx + w * (if (mood == MascotMood.CHEERING || mood == MascotMood.CELEBRATING) 0.58f else 0.52f),
                cy + (if (mood == MascotMood.CHEERING) -h * 0.12f else h * 0.16f),
                cx + w * 0.32f, cy + h * 0.26f
            )
            close()
        }
        drawPath(rightWing, color = Color(0xFF3730A3))

        // 7. Scholar Cap (Graduation Mortarboard)
        val cap = Path().apply {
            moveTo(cx, cy - h * 0.48f)
            lineTo(cx + w * 0.32f, cy - h * 0.38f)
            lineTo(cx, cy - h * 0.28f)
            lineTo(cx - w * 0.32f, cy - h * 0.38f)
            close()
        }
        drawPath(cap, color = capColor)

        // Cap band
        drawRect(
            color = Color(0xFF0F172A),
            topLeft = Offset(cx - w * 0.16f, cy - h * 0.32f),
            size = Size(w * 0.32f, h * 0.08f)
        )

        // Tassel
        drawLine(
            color = tasselGold,
            start = Offset(cx, cy - h * 0.38f),
            end = Offset(cx + w * 0.26f, cy - h * 0.26f),
            strokeWidth = 4f
        )
        drawCircle(
            color = tasselGold,
            radius = 6f,
            center = Offset(cx + w * 0.26f, cy - h * 0.24f)
        )
    }
}

@Composable
fun MascotBanner(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    mood: MascotMood = MascotMood.HAPPY
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFEEF2FF),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MascotOwl(mood = mood, size = 70)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF334155),
                    lineHeight = 18.sp
                )
            }
        }
    }
}
