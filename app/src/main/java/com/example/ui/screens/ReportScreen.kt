package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun ReportScreen(
    modifier: Modifier = Modifier
) {
    var selectedReportType by remember { mutableStateOf("efficiency") }
    var startDate by remember { mutableStateOf("2026-10-24") }
    var endDate by remember { mutableStateOf("2026-10-31") }
    var selectedBarIndex by remember { mutableStateOf(2) } // Weds selected by default matching spec

    val reportsList = listOf(
        Pair("Weekly_Throughput_Oct_V4", "2026-10-31 09:15"),
        Pair("Service_Volume_Q3_Final", "2026-10-28 16:42"),
        Pair("Provider_SLA_LogiTrans_Oct", "2026-10-25 11:30")
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .testTag("report_screen")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            // Header Content
            item {
                Column(
                    modifier = Modifier.padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 12.dp)
                ) {
                    Text(
                        text = "Reportes Operativos",
                        color = MaritimePrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Análisis de rendimiento, flujo de contenedores y cumplimiento de SLA.",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 13.sp
                    )
                }
            }

            // Report Type Selector Box (Bento Card Layout)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "TIPO DE REPORTE",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )

                        // Option 1
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (selectedReportType == "efficiency") MaritimeSecondaryContainer.copy(alpha = 0.15f) else MaritimeBackground
                                )
                                .border(
                                    1.dp,
                                    if (selectedReportType == "efficiency") MaritimeSecondary else MaritimeOutlineVariant,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedReportType = "efficiency" }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedReportType == "efficiency",
                                onClick = { selectedReportType = "efficiency" },
                                colors = RadioButtonDefaults.colors(selectedColor = MaritimeSecondary)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("Eficiencia Diaria", color = MaritimePrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text("Movimientos de carga por hora y tiempos muertos.", color = MaritimeOnSurfaceVariant, fontSize = 11.sp)
                            }
                        }

                        // Option 2
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (selectedReportType == "volume") MaritimeSecondaryContainer.copy(alpha = 0.15f) else MaritimeBackground
                                )
                                .border(
                                    1.dp,
                                    if (selectedReportType == "volume") MaritimeSecondary else MaritimeOutlineVariant,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedReportType = "volume" }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedReportType == "volume",
                                onClick = { selectedReportType = "volume" },
                                colors = RadioButtonDefaults.colors(selectedColor = MaritimeSecondary)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("Volumen de Servicios", color = MaritimePrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text("Totales de TEUs movilizados y frecuencia de atraque.", color = MaritimeOnSurfaceVariant, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }

            // Date Range Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "RANGO DE FECHAS",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = startDate,
                                onValueChange = { startDate = it },
                                label = { Text("Inicio") },
                                modifier = Modifier.weight(1f),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.Black,
                                    unfocusedTextColor = Color.Black,
                                    focusedBorderColor = MaritimeSecondary
                                ),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = endDate,
                                onValueChange = { endDate = it },
                                label = { Text("Fin") },
                                modifier = Modifier.weight(1f),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.Black,
                                    unfocusedTextColor = Color.Black,
                                    focusedBorderColor = MaritimeSecondary
                                ),
                                singleLine = true
                            )
                        }
                    }
                }
            }

            // Chart display column
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column {
                                Text("Rendimiento Diario", color = MaritimePrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                Text("Promedio de movimientos TEU por grúa", color = MaritimeOnSurfaceVariant, fontSize = 11.sp)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("32.4", color = MaritimeSecondary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                Text("+4.2% var.", color = DarkGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Graphic representation columns
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .padding(horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            val rates = listOf(
                                Pair("Lun", 0.65f),
                                Pair("Mar", 0.72f),
                                Pair("Mié", 0.85f), // wed layout focus
                                Pair("Jue", 0.68f),
                                Pair("Vie", 0.78f),
                                Pair("Sáb", 0.45f),
                                Pair("Dom", 0.40f)
                            )

                            rates.forEachIndexed { idx, bar ->
                                val isSelected = idx == selectedBarIndex
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedBarIndex = idx }
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .width(22.dp)
                                            .fillMaxHeight(bar.second)
                                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                            .background(
                                                if (isSelected) MaritimeSecondaryContainer else MaritimePrimary
                                            )
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = bar.first,
                                        color = if (isSelected) MaritimeSecondary else MaritimeOnSurfaceVariant,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Info metrics detail
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaritimeBackground)
                                    .padding(10.dp)
                            ) {
                                Column {
                                    Text("HORAS PICO", color = MaritimeOnSurfaceVariant, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                    Text("14:00 - 18:00", color = MaritimePrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaritimeBackground)
                                    .padding(10.dp)
                            ) {
                                Column {
                                    Text("GRÚAS ACTIVAS", color = MaritimeOnSurfaceVariant, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                    Text("12 Unidades", color = MaritimePrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // Export action triggers row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { /* Simulator trigger */ },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaritimePrimary),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Exportar PDF", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = { /* Simulator trigger */ },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        border = BorderStroke(1.dp, MaritimeSecondary),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Exportar Excel (SLA)", color = MaritimeSecondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Compiled Recent Reports table list heading
            item {
                Text(
                    text = "REPORTE DE OPERACIONES RECIENTES",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 18.dp, bottom = 6.dp)
                )
            }

            // Table items
            items(reportsList) { rep ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = rep.first, color = MaritimePrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = rep.second, color = MaritimeOnSurfaceVariant, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                        }

                        Text(
                            text = "Descargar",
                            color = MaritimeSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { /* simulator alert */ }
                        )
                    }
                }
            }
        }
    }
}
