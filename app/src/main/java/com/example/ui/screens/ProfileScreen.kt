package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
fun ProfileScreen(
    userEmail: String,
    selectedPlan: String,
    onPlanSelect: (String) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .verticalScroll(scrollState)
            .testTag("profile_screen")
    ) {
        // Corporate Heading Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaritimePrimary),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Large Navy Anchor Symbol representation
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(32.dp)) {
                        drawCircle(color = Color.White, radius = size.minDimension * 0.25f, center = Offset(size.width * 0.5f, size.height * 0.3f))
                        drawLine(color = Color.White, start = Offset(size.width * 0.5f, size.height * 0.3f), end = Offset(size.width * 0.5f, size.height * 0.75f), strokeWidth = 4f)
                        drawLine(color = Color.White, start = Offset(size.width * 0.25f, size.height * 0.5f), end = Offset(size.width * 0.75f, size.height * 0.5f), strokeWidth = 4f)
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Naviera del Pacífico S.A.",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = userEmail.ifBlank { "invitado@smartlaunch.com" },
                        color = MaritimeSecondaryContainer,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.Center
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color.White.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "PLAN: ${selectedPlan.uppercase()}",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }
            }
        }

        // Active Subscriber Plan Packages Row
        Text(
            text = "PLANES DE SUSCRIPCIÓN",
            color = MaritimeOnSurfaceVariant,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 8.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            val plans = listOf(
                Triple("Standard", "S/ 1,490/m", "Optimización básica del canal portuario. Registros ilimitados de solicitudes."),
                Triple("Smart Control", "S/ 3,200/m", "Control total del flujo portuario con radar satelital interactivo, reportes SLA y descarga de manifiestos."),
                Triple("Enterprise Pro", "S/ 6,800/m", "Sincronización multi-puerto corporativa con soporte por radio marítimo directo las 24 horas.")
            )

            plans.forEach { plan ->
                val isSelected = selectedPlan.lowercase() == plan.first.lowercase()
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlanSelect(plan.first) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) MaritimeSecondaryContainer.copy(alpha = 0.15f) else MaritimeSurface
                    ),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) MaritimeSecondary else MaritimeOutlineVariant
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .padding(14.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = plan.first,
                                    color = MaritimePrimary,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                if (isSelected) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(MaritimeSecondary)
                                            .padding(horizontal = 4.dp, vertical = 2.dp)
                                    ) {
                                        Text("ACTIVO", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = plan.third,
                                color = MaritimeOnSurfaceVariant,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        }

                        Text(
                            text = plan.second,
                            color = MaritimePrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.padding(start = 12.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Security Configuration Options Column
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, MaritimeOutlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "AJUSTES CORPORATIVOS",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )

                // Option Row 1
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Configuración de Cifrado TLS", color = MaritimeOnSurface, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text("AES-256", color = MaritimeSecondary, fontSize = 11.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
                }

                HorizontalDivider(color = MaritimeOutlineVariant.copy(alpha = 0.5f))

                // Option Row 2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Última sincronización local", color = MaritimeOnSurface, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text("Just Now", color = MaritimeOutline, fontSize = 11.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Log out CTA
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onLogoutClick,
                colors = ButtonDefaults.buttonColors(containerColor = MaritimeError),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("logout_button")
            ) {
                Text("Cerrar Sesión Corporativa", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "ID de Dispositivo: CALLAO-AISTUDIO-99A\nNaviera del Pacífico S.A. © 2026 Todos los derechos reservados.",
                color = MaritimeOutline,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                lineHeight = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(96.dp))
    }
}
