package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.ActiveVessel

@Composable
fun RadarScreen(
    vessels: List<ActiveVessel>,
    selectedVessel: ActiveVessel?,
    onVesselSelect: (ActiveVessel?) -> Unit,
    modifier: Modifier = Modifier
) {
    var zoomLevel by remember { mutableStateOf(1.0f) }
    var radarTime by remember { mutableStateOf("11:04:22 AM") }

    // Pulse animation for radar sonar ring
    val infiniteTransition = rememberInfiniteTransition(label = "pulseRing")
    val sonarPulseScale by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sonarAnim"
    )
    val sonarPulseAlpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sonarAlpha"
    )

    // Tick the mock clock dynamically
    LaunchedEffect(Unit) {
        while (true) {
            val now = java.util.Calendar.getInstance()
            val hh = String.format("%02d", now.get(java.util.Calendar.HOUR))
            val mm = String.format("%02d", now.get(java.util.Calendar.MINUTE))
            val ss = String.format("%02d", now.get(java.util.Calendar.SECOND))
            val ampm = if (now.get(java.util.Calendar.AM_PM) == java.util.Calendar.AM) "AM" else "PM"
            radarTime = "$hh:$mm:$ss $ampm"
            kotlinx.coroutines.delay(1000L)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimePrimaryContainer) // Premium Dark theme background for radar
            .testTag("radar_screen")
    ) {
        // Main Radar Screen Canvas grid drawing custom vector port map of Callao district
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .scale(zoomLevel)
                .clickable { onVesselSelect(null) }
        ) {
            val w = size.width
            val h = size.height

            // 1. Sector Circular radar rings
            val centerX = w * 0.5f
            val centerY = h * 0.45f
            val maxRadius = size.minDimension * 0.45f

            drawCircle(color = Color(0xFF264779).copy(alpha = 0.15f), radius = maxRadius, center = Offset(centerX, centerY))
            drawCircle(color = Color(0xFF264779).copy(alpha = 0.25f), radius = maxRadius, center = Offset(centerX, centerY), style = Stroke(width = 2.5f))
            drawCircle(color = Color(0xFF264779).copy(alpha = 0.15f), radius = maxRadius * 0.66f, center = Offset(centerX, centerY), style = Stroke(width = 1.5f))
            drawCircle(color = Color(0xFF264779).copy(alpha = 0.15f), radius = maxRadius * 0.33f, center = Offset(centerX, centerY), style = Stroke(width = 1f))

            // Crosshair lines
            drawLine(color = Color(0xFF264779).copy(alpha = 0.25f), start = Offset(centerX - maxRadius, centerY), end = Offset(centerX + maxRadius, centerY))
            drawLine(color = Color(0xFF264779).copy(alpha = 0.25f), start = Offset(centerX, centerY - maxRadius), end = Offset(centerX, centerY + maxRadius))

            // 2. Custom Callao District simplified coast shoreline drawing
            val coastPath = Path().apply {
                moveTo(w * 0.05f, h * 0.1f)
                quadraticTo(w * 0.25f, h * 0.3f, w * 0.45f, h * 0.25f)
                quadraticTo(w * 0.65f, h * 0.2f, w * 0.75f, h * 0.38f)
                quadraticTo(w * 0.85f, h * 0.55f, w * 0.60f, h * 0.65f)
                quadraticTo(w * 0.30f, h * 0.70f, w * 0.20f, h * 0.85f)
                lineTo(0f, h * 0.9f)
                lineTo(0f, 0f)
            }
            // Fill land mass with dark hue
            drawPath(
                path = coastPath,
                color = Color(0xFF001736).copy(alpha = 0.85f)
            )
            // Stroke shoreline
            drawPath(
                path = coastPath,
                color = Color(0xFF41BEFD).copy(alpha = 0.25f),
                style = Stroke(width = 3f)
            )

            // Dynamic sweeping radar radius line rotation indicator
            drawLine(
                color = MaritimeSecondaryContainer.copy(alpha = 0.12f),
                strokeWidth = 6f,
                start = Offset(centerX, centerY),
                end = Offset(
                    centerX + (maxRadius * kotlin.math.cos(System.currentTimeMillis() / 400.0)).toFloat(),
                    centerY + (maxRadius * kotlin.math.sin(System.currentTimeMillis() / 400.0)).toFloat()
                )
            )
        }

        // Live status floating overlay (asymmetrical bento style)
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 16.dp, top = 20.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(MaritimePrimary.copy(alpha = 0.85f))
                .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Live blinking red dot
                val pulseRingTransition = rememberInfiniteTransition(label = "pulseRed")
                val redDotAlpha by pulseRingTransition.animateFloat(
                    initialValue = 0.3f,
                    targetValue = 1.0f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(800, easing = LinearEasing),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "redDot"
                )
                Canvas(modifier = Modifier.size(10.dp)) {
                    drawCircle(
                        color = MaritimeError.copy(alpha = redDotAlpha),
                        radius = size.minDimension / 2f
                    )
                }
                Text("OPERACIONES EN VIVO", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("|", color = Color.White.copy(alpha = 0.3f), fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(radarTime, color = MaritimeSecondaryContainer, fontSize = 11.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold)
            }
        }

        // Map zooming tools on hand-operation bottom-right sector
        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 20.dp, end = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { zoomLevel = (zoomLevel + 0.15f).coerceAtMost(2.5f) },
                colors = ButtonDefaults.buttonColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.size(40.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("+", color = MaritimePrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
            }

            Button(
                onClick = { zoomLevel = (zoomLevel - 0.15f).coerceAtLeast(0.7f) },
                colors = ButtonDefaults.buttonColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.size(40.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("-", color = MaritimePrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
            }

            // Recenter coordinates button
            Button(
                onClick = { zoomLevel = 1.0f },
                colors = ButtonDefaults.buttonColors(containerColor = MaritimeSecondary),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.size(40.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Canvas(modifier = Modifier.size(16.dp)) {
                    val r = size.minDimension / 2f
                    drawCircle(color = Color.White, radius = r, style = Stroke(width = 3f))
                    drawCircle(color = Color.White, radius = r * 0.3f)
                }
            }
        }

        // Render Active Interactive Vessel Markers over the Custom Canvas Map Layer
        vessels.forEach { vessel ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("vessel_marker_${vessel.id}")
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val markersW = constraints.maxWidth
                    val markersH = constraints.maxHeight

                    // Pin location placement
                    val xPos = (markersW * vessel.xOffset).dp / 2.5f
                    val yPos = (markersH * vessel.yOffset).dp / 2.5f

                    Box(
                        modifier = Modifier
                            .offset(x = xPos, y = yPos)
                            .size(60.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clickable { onVesselSelect(vessel) },
                                contentAlignment = Alignment.Center
                            ) {
                                if (selectedVessel?.id == vessel.id) {
                                    // Animated tracking pulses
                                    Canvas(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .scale(sonarPulseScale)
                                    ) {
                                        drawCircle(
                                            color = MaritimeSecondaryContainer,
                                            radius = size.minDimension / 2f,
                                            alpha = sonarPulseAlpha,
                                            style = Stroke(width = 4f)
                                        )
                                    }
                                }

                                // Central marker core
                                Canvas(modifier = Modifier.size(14.dp)) {
                                    drawCircle(
                                        color = if (selectedVessel?.id == vessel.id) MaritimeSecondaryContainer else MaritimeOutlineVariant,
                                        radius = size.minDimension / 2f
                                    )
                                    drawCircle(
                                        color = Color.White,
                                        radius = size.minDimension / 4f
                                    )
                                }
                            }

                            // Vessel short Tag label
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(MaritimePrimary.copy(alpha = 0.9f))
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = vessel.name,
                                    color = Color.White,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    }
                }
            }
        }

        // Selected detail overlay card (Bento presentation from html8)
        selectedVessel?.let { vessel ->
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 16.dp, vertical = 24.dp)
                    .fillMaxWidth()
                    .testTag("radar_detail_card"),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = vessel.name, color = MaritimePrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(2.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(LightGreen)
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(vessel.status.uppercase(), color = DarkGreen, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Close Card icon
                        IconButton(
                            onClick = { onVesselSelect(null) },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Text("✕", color = MaritimeOnSurfaceVariant, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // ETA / SPEED grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Card 1
                        Card(
                            modifier = Modifier.weight(1f),
                            colors = CardDefaults.cardColors(containerColor = MaritimeBackground),
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(1.dp, MaritimeOutlineVariant.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("ETA", color = MaritimeOnSurfaceVariant, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(vessel.eta, color = MaritimePrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                        // Card 2
                        Card(
                            modifier = Modifier.weight(1f),
                            colors = CardDefaults.cardColors(containerColor = MaritimeBackground),
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(1.dp, MaritimeOutlineVariant.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("VELOCIDAD", color = MaritimeOnSurfaceVariant, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(vessel.speed, color = MaritimePrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }

                    // Progress indicators
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(vessel.location, color = MaritimeOnSurface, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            Text(vessel.berth, color = MaritimeOnSurfaceVariant, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }

                        LinearProgressIndicator(
                            progress = { vessel.progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(CircleShape),
                            color = MaritimeSecondary,
                            trackColor = MaritimeOutlineVariant
                        )

                        Text(
                            text = "${(vessel.progress * 100).toInt()}% de carga transferida",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Right
                        )
                    }

                    // Interaction Actions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { /* Simulated radio/comms trigger */ },
                            colors = ButtonDefaults.buttonColors(containerColor = MaritimePrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text("COMUNICAR", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = { /* Detail log trigger */ },
                            modifier = Modifier
                                .height(40.dp),
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(1.dp, MaritimeSecondary)
                        ) {
                            Text("VER LOG", color = MaritimeSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
