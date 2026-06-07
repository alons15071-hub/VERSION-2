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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.database.LaunchRequest
import com.example.ui.theme.*

@Composable
fun HistoryScreen(
    requests: List<LaunchRequest>,
    filter: String,
    searchQuery: String,
    onFilterChange: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onTrackLiveClick: (String) -> Unit,
    onDeleteRequest: (LaunchRequest) -> Unit,
    modifier: Modifier = Modifier
) {
    val filtersList = listOf("All Services", "Completed", "In Progress", "Cancelled")
    var selectedDetailRequest by remember { mutableStateOf<LaunchRequest?>(null) }

    // Filter requests reactively
    val filteredRequests = remember(requests, filter, searchQuery) {
        requests.filter { req ->
            val matchFilter = when (filter) {
                "All Services" -> true
                else -> req.status.lowercase() == filter.lowercase()
            }
            val matchSearch = if (searchQuery.isBlank()) {
                true
            } else {
                req.vesselName.contains(searchQuery, ignoreCase = true) ||
                        req.serviceType.contains(searchQuery, ignoreCase = true) ||
                        req.puerto.contains(searchQuery, ignoreCase = true)
            }
            matchFilter && matchSearch
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .testTag("history_screen")
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Content
            Column(
                modifier = Modifier.padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 12.dp)
            ) {
                Text(
                    text = "Historical de Servicios",
                    color = MaritimePrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Gestión y auditoría de operaciones de lancha previas.",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 13.sp
                )
            }

            // Search and Scrollable Filter Box Bento Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Search Text input
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("Buscar buque, puerto o servicio...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_history_input"),
                        shape = RoundedCornerShape(6.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedBorderColor = MaritimeSecondary,
                            unfocusedBorderColor = MaritimeOutlineVariant
                        ),
                        singleLine = true,
                        leadingIcon = {
                            Canvas(modifier = Modifier.size(16.dp)) {
                                drawCircle(color = MaritimeOutline, radius = size.minDimension * 0.35f, style = Stroke(width = 3f))
                                drawLine(color = MaritimeOutline, start = Offset(size.width * 0.70f, size.height * 0.70f), end = Offset(size.width * 1.0f, size.height * 1.0f), strokeWidth = 3f, cap = StrokeCap.Round)
                            }
                        }
                    )

                    // Horizontal Filter Pills Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        filtersList.forEach { f ->
                            val isSelected = filter == f
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(
                                        if (isSelected) MaritimePrimary else MaritimeOutlineVariant.copy(alpha = 0.3f)
                                    )
                                    .clickable { onFilterChange(f) }
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = f,
                                    color = if (isSelected) Color.White else MaritimeOnSurfaceVariant,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Scrollable List
            if (filteredRequests.isEmpty()) {
                // Polished Empty State Layout representation
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
                    ) {
                        Canvas(modifier = Modifier.size(54.dp)) {
                            drawCircle(color = MaritimeOnSurfaceVariant.copy(alpha = 0.15f), radius = size.minDimension / 2f)
                            // Draw folder question vector outline
                            drawRoundRect(
                                color = MaritimeOutline,
                                topLeft = Offset(size.width * 0.25f, size.height * 0.25f),
                                size = androidx.compose.ui.geometry.Size(size.width * 0.5f, size.height * 0.5f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f),
                                style = Stroke(width = 3f)
                            )
                        }
                        Text(
                            text = "No se encontraron operaciones registradas.",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    items(filteredRequests) { item ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable { selectedDetailRequest = item },
                            colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, MaritimeOutlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        // Specific Status Pill Colors mapped elegantly
                                        val (pillBg, textColor) = when (item.status) {
                                            "Completed" -> Pair(LightGreen, DarkGreen)
                                            "In Progress" -> Pair(LightBlue, DarkBlue)
                                            "Cancelled" -> Pair(LightRed, DarkRed)
                                            else -> Pair(LightYellow, DarkYellow) // "Pending"
                                        }

                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(pillBg)
                                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = item.status.uppercase(),
                                                color = textColor,
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }

                                        Text(
                                            text = item.puerto.uppercase(),
                                            color = MaritimeOutline,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontFamily = FontFamily.Monospace,
                                            letterSpacing = 0.5.sp
                                        )
                                    }

                                    // Display date values neatly
                                    Text(
                                        text = item.date,
                                        color = MaritimeOnSurfaceVariant,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        fontFamily = FontFamily.Monospace
                                    )
                                }

                                Text(
                                    text = item.vesselName,
                                    color = MaritimePrimary,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Canvas(modifier = Modifier.size(12.dp)) {
                                            drawCircle(color = MaritimeOutline, radius = size.minDimension * 0.4f, style = Stroke(width = 2f))
                                        }
                                        Text(
                                            text = item.serviceType,
                                            color = MaritimeOnSurfaceVariant,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }

                                    // Clicking Track Live triggers redirection action
                                    if (item.status == "In Progress") {
                                        Text(
                                            text = "Seguimiento en Vivo ",
                                            color = MaritimeSecondary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.clickable { onTrackLiveClick(item.vesselName) }
                                        )
                                    } else {
                                        Text(
                                            text = "Ver Detalles",
                                            color = MaritimeSecondary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.clickable { selectedDetailRequest = item }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Button(
                                onClick = { /* Simulator trigger */ },
                                colors = ButtonDefaults.buttonColors(containerColor = MaritimeOutlineVariant.copy(alpha = 0.3f)),
                                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Cargar Operaciones Anteriores", color = MaritimePrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(72.dp))
                    }
                }
            }
        }

        // Details Expandable Dialog Overlay
        selectedDetailRequest?.let { req ->
            AlertDialog(
                onDismissRequest = { selectedDetailRequest = null },
                confirmButton = {
                    Button(
                        onClick = { selectedDetailRequest = null },
                        colors = ButtonDefaults.buttonColors(containerColor = MaritimePrimary)
                    ) {
                        Text("Cerrar")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            onDeleteRequest(req)
                            selectedDetailRequest = null
                        }
                    ) {
                        Text("Eliminar Registro", color = MaritimeError)
                    }
                },
                title = { Text(req.vesselName, color = MaritimePrimary, fontWeight = FontWeight.Bold) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Puerto:", color = MaritimeOnSurfaceVariant, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(req.puerto, color = MaritimeOnSurface, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Servicio:", color = MaritimeOnSurfaceVariant, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(req.serviceType, color = MaritimeOnSurface, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Fecha y Hora:", color = MaritimeOnSurfaceVariant, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text("${req.date} ${req.time}", color = MaritimeOnSurface, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Estado:", color = MaritimeOnSurfaceVariant, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(req.status, color = MaritimeSecondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Observaciones:", color = MaritimeOnSurfaceVariant, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        Text(
                            req.observations.ifBlank { "Sin observaciones adicionales registradas." },
                            color = MaritimeOnSurface,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Justify,
                            lineHeight = 16.sp
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
                containerColor = MaritimeSurface
            )
        }
    }
}
