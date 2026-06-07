package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.ActiveVessel
import com.example.viewmodel.PortalTab

@Composable
fun HomeScreen(
    activeVessels: List<ActiveVessel>,
    onAddRequestClick: () -> Unit,
    onTabSwitch: (PortalTab) -> Unit,
    onRadarSwitch: (ActiveVessel) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedReportMetric by remember { mutableStateOf("Bulk Cargo") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .testTag("home_screen")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            // Header Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaritimePrimaryContainer)
                        .padding(horizontal = 20.dp, vertical = 24.dp)
                ) {
                    Column(
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp))
                    ) {
                        Text(
                            text = "Gestión Operatividad Portuaria",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Optimice sus procesos logísticos en Callao y Chancay con soluciones inteligentes de alta precisión.",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }

                    // Dot canvas representation of port coordinates decoration
                    Canvas(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(70.dp)
                    ) {
                        for (x in 0..size.width.toInt() step 15) {
                            for (y in 0..size.height.toInt() step 15) {
                                drawCircle(
                                    color = Color.White.copy(alpha = 0.08f),
                                    radius = 3f,
                                    center = Offset(x.toFloat(), y.toFloat())
                                )
                            }
                        }
                    }
                }
            }

            // Quick Access Bento Shortcut Buttons
            item {
                Text(
                    text = "ACCESO RÁPIDO",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp))
                ) {
                    // Button 1: Solicitud de Servicio
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .clickable { onAddRequestClick() },
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Canvas(modifier = Modifier.size(20.dp)) {
                                drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.45f, style = Stroke(width = 4f))
                                drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.5f, size.height * 0.25f), end = Offset(size.width * 0.5f, size.height * 0.75f), strokeWidth = 4f, cap = StrokeCap.Round)
                                drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.25f, size.height * 0.5f), end = Offset(size.width * 0.75f, size.height * 0.5f), strokeWidth = 4f, cap = StrokeCap.Round)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Solicitud", color = MaritimePrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Button 2: Seguimiento/Radar
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .clickable { onTabSwitch(PortalTab.ALERTS) },
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Canvas(modifier = Modifier.size(20.dp)) {
                                drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.4f, style = Stroke(width = 4f))
                                drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.15f)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Trascendencia", color = MaritimePrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Button 3: Historial
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .clickable { onTabSwitch(PortalTab.HISTORY) },
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Canvas(modifier = Modifier.size(20.dp)) {
                                drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.45f, style = Stroke(width = 4f))
                                drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.5f, size.height * 0.5f), end = Offset(size.width * 0.5f, size.height * 0.25f), strokeWidth = 4f, cap = StrokeCap.Round)
                                drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.5f, size.height * 0.5f), end = Offset(size.width * 0.75f, size.height * 0.5f), strokeWidth = 4f, cap = StrokeCap.Round)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Historial", color = MaritimePrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Button 4: Perfil
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .clickable { onTabSwitch(PortalTab.PROFILE) },
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Canvas(modifier = Modifier.size(20.dp)) {
                                drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.25f, center = Offset(size.width * 0.5f, size.height * 0.3f))
                                drawArc(
                                    color = MaritimeSecondary,
                                    startAngle = 180f,
                                    sweepAngle = 180f,
                                    useCenter = false,
                                    topLeft = Offset(size.width * 0.15f, size.height * 0.6f),
                                    size = androidx.compose.ui.geometry.Size(size.width * 0.7f, size.height * 0.6f),
                                    style = Stroke(width = 4f, cap = StrokeCap.Round)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Agencia", color = MaritimePrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Key KPI Metric highlights row
            item {
                Text(
                    text = "MÉTRICAS DEL DÍA",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
                ) {
                    // KPI 1: Operaciones
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp),
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("OPERACIONES", color = MaritimeOnSurfaceVariant, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("1,284", color = MaritimePrimary, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Canvas(modifier = Modifier.size(10.dp)) {
                                    val path = androidx.compose.ui.graphics.Path().apply {
                                        moveTo(0f, size.height)
                                        lineTo(size.width * 0.4f, size.height * 0.4f)
                                        lineTo(size.width * 0.7f, size.height * 0.6f)
                                        lineTo(size.width, size.height * 0.1f)
                                    }
                                    drawPath(path = path, color = MaritimeSecondary, style = Stroke(width = 3f))
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("+12% vs mes ant.", color = MaritimeSecondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    // KPI 2: Eficiencia
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp),
                        colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, MaritimeOutlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("EFICIENCIA", color = MaritimeOnSurfaceVariant, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("94.2%", color = MaritimePrimary, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Canvas(modifier = Modifier.size(10.dp)) {
                                    val path = androidx.compose.ui.graphics.Path().apply {
                                        moveTo(0f, size.height * 0.2f)
                                        lineTo(size.width * 0.5f, size.height * 0.5f)
                                        lineTo(size.width, size.height * 0.8f)
                                    }
                                    drawPath(path = path, color = MaritimeError, style = Stroke(width = 3f))
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("-0.8% var.", color = MaritimeError, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // High-contrasted Monthly Trends graph
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimePrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Volumen de Servicios", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Text("Afluencia mensual en principales hubs", color = MaritimeOnPrimaryContainer, fontSize = 11.sp)
                            }
                            Text("2026", color = Color.White.copy(alpha = 0.5f), fontSize = 12.sp, fontFamily = FontFamily.Monospace)
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Custom vector graphic list chart
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val w = size.width
                                val h = size.height

                                // grid lines
                                drawLine(color = Color.White.copy(alpha = 0.05f), start = Offset(0f, h * 0.33f), end = Offset(w, h * 0.33f))
                                drawLine(color = Color.White.copy(alpha = 0.05f), start = Offset(0f, h * 0.66f), end = Offset(w, h * 0.66f))

                                // Draw vector curve line
                                val p = androidx.compose.ui.graphics.Path().apply {
                                    moveTo(w * 0.08f, h * 0.75f)
                                    quadraticTo(w * 0.25f, h * 0.35f, w * 0.42f, h * 0.55f)
                                    quadraticTo(w * 0.58f, h * 0.22f, w * 0.75f, h * 0.70f)
                                    quadraticTo(w * 0.88f, h * 0.60f, w * 0.92f, h * 0.15f)
                                }
                                drawPath(
                                    path = p,
                                    color = MaritimeSecondaryContainer,
                                    style = Stroke(width = 6f, cap = StrokeCap.Round)
                                )
                            }

                            // Simulated high-contrasted Month column bars
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                val heights = listOf(0.40f, 0.60f, 0.85f, 0.50f, 0.75f, 0.65f)
                                heights.forEachIndexed { index, ht ->
                                    Box(
                                        modifier = Modifier
                                            .width(22.dp)
                                            .fillMaxHeight(ht)
                                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                            .background(
                                                if (index == 2) MaritimeSecondaryContainer else Color.White.copy(alpha = 0.15f)
                                            )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            val months = listOf("ENE", "FEB", "MAR", "ABR", "MAY", "JUN")
                            months.forEach { m ->
                                Text(m, color = MaritimeOnPrimaryContainer, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Live Vessel Feed Heading
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "MONITOREO DE BUQUES EN VIVO",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Ver Todo",
                        color = MaritimeSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onTabSwitch(PortalTab.ALERTS) }
                    )
                }
            }

            // Live Vessels Feed Items list
            items(activeVessels) { vessel ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                        .clickable { onRadarSwitch(vessel) },
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(14.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
                    ) {
                        // Vessel Symbol circular icon
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaritimePrimaryContainer.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(24.dp)) {
                                val w = size.width
                                val h = size.height
                                drawArc(
                                    color = MaritimePrimary,
                                    startAngle = 0f,
                                    sweepAngle = 180f,
                                    useCenter = false,
                                    topLeft = Offset(w * 0.1f, h * 0.5f),
                                    size = androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.4f),
                                    style = Stroke(width = 3f, cap = StrokeCap.Round)
                                )
                                drawLine(
                                    color = MaritimePrimary,
                                    start = Offset(w * 0.5f, h * 0.1f),
                                    end = Offset(w * 0.5f, h * 0.5f),
                                    strokeWidth = 3f,
                                    cap = StrokeCap.Round
                                )
                                drawLine(
                                    color = MaritimePrimary,
                                    start = Offset(w * 0.35f, h * 0.25f),
                                    end = Offset(w * 0.5f, h * 0.25f),
                                    strokeWidth = 3f,
                                    cap = StrokeCap.Round
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(2.dp))
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp))
                            ) {
                                Text(
                                    text = vessel.name,
                                    color = MaritimePrimary,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(
                                            if (vessel.status == "Docked") LightGreen else LightBlue
                                        )
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = vessel.status.uppercase(),
                                        color = if (vessel.status == "Docked") DarkGreen else DarkBlue,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
                            ) {
                                Text(
                                    text = vessel.location,
                                    color = MaritimeOnSurfaceVariant,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "ETA: ${vessel.eta}",
                                    color = MaritimeOnSurfaceVariant,
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }

                        // Progress representation indicator on screen side
                        Column(
                            horizontalAlignment = Alignment.End,
                            modifier = Modifier.width(80.dp),
                            verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp))
                        ) {
                            LinearProgressIndicator(
                                progress = { vessel.progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(3.dp)
                                    .clip(CircleShape),
                                color = MaritimeSecondary,
                                trackColor = MaritimeOutlineVariant
                            )
                            Text(
                                text = "${(vessel.progress * 100).toInt()}% desc.",
                                color = MaritimeOnSurfaceVariant,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Right
                            )
                        }
                    }
                }
            }
        }

        // Home floating action button matching requirements
        LargeFloatingActionButton(
            onClick = onAddRequestClick,
            containerColor = MaritimeSecondaryContainer,
            contentColor = MaritimeOnSecondaryContainer,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 24.dp, end = 24.dp)
                .testTag("floating_action_button")
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Agregar Solicitud",
                modifier = Modifier.size(36.dp)
            )
        }
    }
}
