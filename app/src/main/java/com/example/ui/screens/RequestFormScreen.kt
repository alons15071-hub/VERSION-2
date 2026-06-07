package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestFormScreen(
    onSubmitRequest: (String, String, String, String, String, String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val puertosList = listOf("Callao", "Paita", "Chancay", "Pisco")
    val serviciosList = listOf("Transporte de personal", "Provisión de víveres", "Entrega de repuestos", "Inspección técnica")

    var selectedPuerto by remember { mutableStateOf("Callao") }
    var vesselName by remember { mutableStateOf("") }
    var selectedServicio by remember { mutableStateOf("Seleccione un servicio") }
    var showServicioDropdown by remember { mutableStateOf(false) }
    var requestDate by remember { mutableStateOf("2026-10-31") }
    var requestTime by remember { mutableStateOf("14:45") }
    var observations by remember { mutableStateOf("") }

    var isSubmitting by remember { mutableStateOf(false) }
    var submitDone by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .verticalScroll(scrollState)
            .testTag("request_form_screen")
    ) {
        // Hero Context Section with Abstract Vector Port overlay
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(MaritimePrimaryContainer, MaritimePrimary)
                    )
                )
        ) {
            // Draw industrial port background outline
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Water base lines
                drawLine(color = Color.White.copy(alpha = 0.05f), start = Offset(0f, h * 0.85f), end = Offset(w, h * 0.85f), strokeWidth = 3f)
                drawLine(color = Color.White.copy(alpha = 0.05f), start = Offset(0f, h * 0.92f), end = Offset(w, h * 0.92f), strokeWidth = 2f)

                // Crane 1
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.2f, h * 0.85f), end = Offset(w * 0.28f, h * 0.45f), strokeWidth = 6f, cap = StrokeCap.Round)
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.28f, h * 0.45f), end = Offset(w * 0.45f, h * 0.45f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.25f, h * 0.85f), end = Offset(w * 0.28f, h * 0.45f), strokeWidth = 6f)

                // Crane 2
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.65f, h * 0.85f), end = Offset(w * 0.72f, h * 0.35f), strokeWidth = 8f, cap = StrokeCap.Round)
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.72f, h * 0.35f), end = Offset(w * 0.92f, h * 0.35f), strokeWidth = 5f, cap = StrokeCap.Round)
                drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.70f, h * 0.85f), end = Offset(w * 0.72f, h * 0.35f), strokeWidth = 8f)
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(
                    text = "Solicitud de Lancha",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Gestión de servicios operativos para lanchas de transporte",
                    color = MaritimeSecondaryContainer,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Puerto Selector Row
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp))
                    ) {
                        Canvas(modifier = Modifier.size(16.dp)) {
                            drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.3f)
                            drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.5f, style = Stroke(width = 3f))
                        }
                        Text(
                            text = "PUERTO DE OPERACIÓN",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    }

                    // Grid-like layout for ports selection
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        puertosList.take(2).forEach { p ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (selectedPuerto == p) MaritimeSecondaryContainer.copy(alpha = 0.15f) else MaritimeBackground
                                    )
                                    .border(
                                        width = if (selectedPuerto == p) 2.dp else 1.dp,
                                        color = if (selectedPuerto == p) MaritimeSecondary else MaritimeOutlineVariant,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .clickable { selectedPuerto = p },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = p,
                                    color = if (selectedPuerto == p) MaritimeSecondary else MaritimeOnSurface,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        puertosList.drop(2).forEach { p ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (selectedPuerto == p) MaritimeSecondaryContainer.copy(alpha = 0.15f) else MaritimeBackground
                                    )
                                    .border(
                                        width = if (selectedPuerto == p) 2.dp else 1.dp,
                                        color = if (selectedPuerto == p) MaritimeSecondary else MaritimeOutlineVariant,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .clickable { selectedPuerto = p },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = p,
                                    color = if (selectedPuerto == p) MaritimeSecondary else MaritimeOnSurface,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Vessel Name Input
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(10.dp))
                ) {
                    Text(
                        text = "NOMBRE DE EMBARCACIÓN",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = vesselName,
                        onValueChange = { vesselName = it },
                        placeholder = { Text("Ej. MV Oceanic Star") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vessel_name_input"),
                        shape = RoundedCornerShape(4.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedBorderColor = MaritimeSecondary,
                            unfocusedBorderColor = MaritimeOutlineVariant
                        ),
                        singleLine = true
                    )
                }
            }

            // Tipo de Servicio custom selector
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(10.dp))
                ) {
                    Text(
                        text = "TIPO DE SERVICIO",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(4.dp))
                            .background(MaritimeBackground)
                            .border(1.dp, MaritimeOutlineVariant, RoundedCornerShape(4.dp))
                            .clickable { showServicioDropdown = !showServicioDropdown }
                            .padding(horizontal = 14.dp, vertical = 14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = selectedServicio,
                                color = if (selectedServicio == "Seleccione un servicio") MaritimeOutline else MaritimeOnSurface,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            // Custom dropdown indicator
                            Canvas(modifier = Modifier.size(10.dp)) {
                                val w = size.width
                                val h = size.height
                                val path = androidx.compose.ui.graphics.Path().apply {
                                    moveTo(0f, h * 0.3f)
                                    lineTo(w / 2f, h * 0.8f)
                                    lineTo(w, h * 0.3f)
                                }
                                drawPath(path = path, color = MaritimePrimary, style = Stroke(width = 3f, cap = StrokeCap.Round))
                            }
                        }
                    }

                    if (showServicioDropdown) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaritimeBackground)
                                .border(1.dp, MaritimeOutlineVariant, RoundedCornerShape(4.dp))
                                .padding(vertical = 4.dp)
                        ) {
                            serviciosList.forEach { s ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedServicio = s
                                            showServicioDropdown = false
                                        }
                                        .padding(horizontal = 14.dp, vertical = 12.dp)
                                ) {
                                    Text(
                                        text = s,
                                        color = MaritimeOnSurface,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Date and Time Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp))
            ) {
                // Date picker
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp))
                    ) {
                        Text(
                            text = "FECHA",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = requestDate,
                            onValueChange = { requestDate = it },
                            placeholder = { Text("AAAA-MM-DD") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedBorderColor = MaritimeSecondary,
                                unfocusedBorderColor = MaritimeOutlineVariant
                            ),
                            singleLine = true
                        )
                    }
                }

                // Time picker
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(8.dp))
                    ) {
                        Text(
                            text = "HORA",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = requestTime,
                            onValueChange = { requestTime = it },
                            placeholder = { Text("HH:MM") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedBorderColor = MaritimeSecondary,
                                unfocusedBorderColor = MaritimeOutlineVariant
                            ),
                            singleLine = true
                        )
                    }
                }
            }

            // Observations text area
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(10.dp))
                ) {
                    Text(
                        text = "OBSERVACIONES",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = observations,
                        onValueChange = { observations = it },
                        placeholder = { Text("Detalles adicionales del servicio...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .testTag("observations_textarea"),
                        maxLines = 4,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedBorderColor = MaritimeSecondary,
                            unfocusedBorderColor = MaritimeOutlineVariant
                        )
                    )
                }
            }

            // Real Time confirmation banner info
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(LightBlue)
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(12.dp)),
                    verticalAlignment = Alignment.Top
                ) {
                    Canvas(modifier = Modifier.size(18.dp)) {
                        drawCircle(color = DarkBlue, radius = size.minDimension * 0.45f, style = Stroke(width = 3f))
                        drawLine(color = DarkBlue, start = Offset(size.width * 0.5f, size.height * 0.35f), end = Offset(size.width * 0.5f, size.height * 0.45f), strokeWidth = 3f, cap = StrokeCap.Round)
                        drawLine(color = DarkBlue, start = Offset(size.width * 0.5f, size.height * 0.55f), end = Offset(size.width * 0.5f, size.height * 0.75f), strokeWidth = 3f, cap = StrokeCap.Round)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Confirmación en Tiempo Real",
                            color = DarkBlue,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Una vez enviada, recibirá una notificación con la confirmación de la lancha asignada y el tiempo estimado de arribo.",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 12.sp,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Submit Button
            Button(
                onClick = {
                    if (vesselName.isNotBlank() && selectedServicio != "Seleccione un servicio") {
                        isSubmitting = true
                        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                            isSubmitting = false
                            submitDone = true
                            onSubmitRequest(
                                selectedPuerto,
                                vesselName,
                                selectedServicio,
                                requestDate,
                                requestTime,
                                observations
                            )
                        }, 1000L)
                    }
                },
                enabled = !isSubmitting && vesselName.isNotBlank() && selectedServicio != "Seleccione un servicio",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("submit_request_button"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (submitDone) Color(0xFF166534) else MaritimePrimary,
                    contentColor = Color.White
                )
            ) {
                if (isSubmitting) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else if (submitDone) {
                    Text("¡Solicitud Registrada!", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                } else {
                    Text("Enviar Solicitud", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
