package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun SplashScreen(
    progress: Float,
    modifier: Modifier = Modifier
) {
    // Elegant fade-in/scale dynamic entrance
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val alphaPulse by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimePrimary)
            .testTag("splash_screen")
    ) {
        // High-contrasted abstract background gradient representing Peruvian sea & coastal sunset glow
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = MaritimeSecondary.copy(alpha = 0.25f),
                center = Offset(size.width * 0.5f, size.height * 0.4f),
                radius = size.minDimension * 0.6f
            )
            drawCircle(
                color = Color(0xFF41BEFD).copy(alpha = 0.12f),
                center = Offset(size.width * 0.8f, size.height * 0.9f),
                radius = size.minDimension * 0.4f
            )
        }

        // Tech terminal data stamps (asymmetrical bento layout)
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(24.dp),
            verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp))
        ) {
            Text(
                text = "COORD: 12.0508° S, 77.1259° W",
                color = Color.White.copy(alpha = 0.4f),
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "STATUS: CALLAO_OPS_ONLINE",
                color = Color.White.copy(alpha = 0.4f),
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Medium
            )
        }

        // Center Content
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(32.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated Custom Vector Logo in Pure Rounded Corner Card
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                // Vector representation of Smart Launch Logo (Double chevron upward with anchor base)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Draw outer chevron (White in original base, Navy here for contrast on white card)
                    val strokeWidth = 10f
                    val path1 = androidx.compose.ui.graphics.Path().apply {
                        moveTo(w * 0.15f, h * 0.55f)
                        lineTo(w * 0.5f, h * 0.25f)
                        lineTo(w * 0.85f, h * 0.55f)
                    }
                    drawPath(
                        path = path1,
                        color = MaritimePrimary,
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                    )

                    // Draw inner cyan chevron
                    val path2 = androidx.compose.ui.graphics.Path().apply {
                        moveTo(w * 0.15f, h * 0.85f)
                        lineTo(w * 0.5f, h * 0.55f)
                        lineTo(w * 0.85f, h * 0.85f)
                    }
                    drawPath(
                        path = path2,
                        color = MaritimeSecondaryContainer,
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                    )

                    // Accent point
                    drawRoundRect(
                        color = MaritimeSecondaryContainer,
                        topLeft = Offset(w * 0.42f, h * 0.90f),
                        size = androidx.compose.ui.geometry.Size(w * 0.16f, h * 0.10f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Branding Headings
            Text(
                text = "SMART LAUNCH",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(3.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(MaritimeSecondaryContainer)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Sub slogan
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Digitalización y optimización marítima",
                        color = MaritimeSecondaryContainer,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Sincronización logística en tiempo real para las operaciones portuarias más exigentes del Perú.",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        // Live syncing indicator at bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
        ) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .width(220.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = MaritimeSecondaryContainer,
                trackColor = Color.White.copy(alpha = 0.2f),
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp)),
                modifier = Modifier.alpha(alphaPulse)
            ) {
                // Vector sync circle representation
                Canvas(modifier = Modifier.size(12.dp)) {
                    drawCircle(
                        color = MaritimeSecondaryContainer,
                        radius = size.minDimension / 2f
                    )
                }
                Text(
                    text = "ESTABLECIENDO ENLACE DE DATOS...",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.5.sp
                )
            }
        }

        // Technical Version Stamps on bottom-right
        Text(
            text = "VER: 4.2.0_ALPHA | CALLAO HUB",
            color = Color.White.copy(alpha = 0.4f),
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }
}
