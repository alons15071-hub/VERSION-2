package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("operaciones@smartlaunch.com") }
    var password by remember { mutableStateOf("maritime2026") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isRememberMeChecked by remember { mutableStateOf(true) }
    var isVerifying by remember { mutableStateOf(false) }
    var loginSuccessFeedback by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .testTag("login_screen"),
        contentAlignment = Alignment.Center
    ) {
        // Underneath mesh pattern
        Canvas(modifier = Modifier.fillMaxSize()) {
            val h = size.height
            val w = size.width
            val lightBlueColor = MaritimeSecondaryContainer.copy(alpha = 0.05f)
            for (i in 0..w.toInt() step 60) {
                drawLine(
                    color = lightBlueColor,
                    start = Offset(i.toFloat(), 0f),
                    end = Offset(i.toFloat(), h)
                )
            }
            for (j in 0..h.toInt() step 60) {
                drawLine(
                    color = lightBlueColor,
                    start = Offset(0f, j.toFloat()),
                    end = Offset(w, j.toFloat())
                )
            }
        }

        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(0.95f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Elegant Bento Container
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_container"),
                colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaritimeOutlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Smart Launch Services Logo in Blue Circular badge
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(36.dp))
                            .background(MaritimePrimaryContainer)
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val strokeWidth = 6f
                            val path1 = androidx.compose.ui.graphics.Path().apply {
                                moveTo(w * 0.15f, h * 0.55f)
                                lineTo(w * 0.5f, h * 0.25f)
                                lineTo(w * 0.85f, h * 0.55f)
                            }
                            drawPath(
                                path = path1,
                                color = Color.White,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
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
                        }
                    }

                    // Headers
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(2.dp))
                    ) {
                        Text(
                            text = "Acceso Operativo",
                            color = MaritimePrimary,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Gestión Portuaria Estratégica",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Email Field
                    Column(
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Correo Corporativo",
                            color = MaritimeOnSurface,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            placeholder = { Text("ejemplo@smartlaunch.com") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("username_input"),
                            shape = RoundedCornerShape(4.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedBorderColor = MaritimeSecondary,
                                unfocusedBorderColor = MaritimeOutlineVariant
                            ),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                        )
                    }

                    // Password Field
                    Column(
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Contraseña",
                            color = MaritimeOnSurface,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            placeholder = { Text("••••••••") },
                            trailingIcon = {
                                Text(
                                    text = if (passwordVisible) "Ocultar" else "Mostrar",
                                    color = MaritimeSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .clickable { passwordVisible = !passwordVisible }
                                        .padding(8.dp)
                                )
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("password_input"),
                            shape = RoundedCornerShape(4.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedBorderColor = MaritimeSecondary,
                                unfocusedBorderColor = MaritimeOutlineVariant
                            ),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                        )
                    }

                    // Remember & Forgot Password Links Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { isRememberMeChecked = !isRememberMeChecked }
                        ) {
                            Checkbox(
                                checked = isRememberMeChecked,
                                onCheckedChange = { isRememberMeChecked = it },
                                colors = CheckboxDefaults.colors(checkedColor = MaritimeSecondary)
                            )
                            Text(
                                text = "Recordarme",
                                color = MaritimeOnSurfaceVariant,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Text(
                            text = "Olvidé mi contraseña",
                            color = MaritimeSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { /* Simulation alert */ }
                                .padding(vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Iniciar Sesión button with loading feedback states
                    Button(
                        onClick = {
                            if (email.isNotBlank() && password.isNotBlank()) {
                                isVerifying = true
                                // Simulated API latency for a realistic loading flow
                                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                                    isVerifying = false
                                    loginSuccessFeedback = true
                                    android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                                        onLoginSuccess(email)
                                    }, 400.PNL_TIME ?: 800L)
                                }, 1200L)
                            }
                        },
                        enabled = !isVerifying,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_button"),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (loginSuccessFeedback) Color(0xFF166534) else MaritimePrimary,
                            contentColor = Color.White
                        )
                    ) {
                        if (isVerifying) {
                            CircularProgressIndicator(
                                color = Color.White,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.5.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Verificando acceso...", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        } else if (loginSuccessFeedback) {
                            Text("Acceso Autorizado", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        } else {
                            Text("Iniciar Sesión", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Divider
                    HorizontalDivider(color = MaritimeOutlineVariant)

                    // Corporate registration prompt below
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp)),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Text(
                            text = "¿No tienes credenciales?",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Normal
                        )
                        Text(
                            text = "Solicitar Acceso Corporativo",
                            color = MaritimeSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { /* Simulation request feedback */ }
                                .padding(vertical = 2.dp)
                        )
                    }
                }
            }

            // Tech footer support information
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = java.util.Objects.requireNonNull(Arrangement.spacedBy(4.dp))
            ) {
                Text(
                    text = "Soporte Técnico: +51 1 555-0199 | Callao - Chancay",
                    color = MaritimeOnSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "SISTEMA SEGURO - VER: 2.4.1-STABLE",
                    color = MaritimeOutline,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// Extension Helper to support null fields peacefully
private val Int?.PNL_TIME: Long?
    get() = this?.toLong()
