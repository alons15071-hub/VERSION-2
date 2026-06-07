package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.MaritimeDoc

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentScreen(
    documents: List<MaritimeDoc>,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onUploadDocument: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showUploadDialog by remember { mutableStateOf(false) }
    var newDocName by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Operational") }

    // Filter documents dynamically
    val filteredDocs = remember(documents, searchQuery) {
        documents.filter { doc ->
            searchQuery.isBlank() || doc.name.contains(searchQuery, ignoreCase = true) ||
                    doc.rId.contains(searchQuery, ignoreCase = true) ||
                    doc.category.contains(searchQuery, ignoreCase = true)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaritimeBackground)
            .testTag("document_screen")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            // Title Header & Search Bento Box
            item {
                Column(
                    modifier = Modifier.padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 12.dp)
                ) {
                    Text(
                        text = "Documentación Portuaria",
                        color = MaritimePrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Repositorio de certificaciones, manifiestos y estados financieros.",
                        color = MaritimeOnSurfaceVariant,
                        fontSize = 13.sp
                    )
                }

                // Search Box card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaritimeSurface),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaritimeOutlineVariant)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("Buscar certificado o manifiesto...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                            .testTag("search_document_input"),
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
                }
            }

            // Categories split blocks
            val categories = listOf("Operational", "Legal", "Financial")
            categories.forEach { cat ->
                val categoryDocs = filteredDocs.filter { it.category.equals(cat, ignoreCase = true) }

                item {
                    Column(
                        modifier = Modifier.padding(start = 16.dp, top = 18.dp, end = 16.dp, bottom = 8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Category specific icon representations
                            Canvas(modifier = Modifier.size(18.dp)) {
                                when (cat) {
                                    "Operational" -> {
                                        drawCircle(color = MaritimeSecondary, radius = size.minDimension * 0.4f, style = Stroke(width = 3.5f))
                                        drawLine(color = MaritimeSecondary, start = Offset(0f, size.height * 0.5f), end = Offset(size.width, size.height * 0.5f), strokeWidth = 3.5f)
                                    }
                                    "Legal" -> {
                                        drawRoundRect(color = MaritimePrimary, topLeft = Offset(size.width * 0.2f, size.height * 0.2f), size = androidx.compose.ui.geometry.Size(size.width * 0.6f, size.height * 0.6f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f), style = Stroke(width = 3.5f))
                                        drawLine(color = MaritimePrimary, start = Offset(size.width * 0.4f, size.height * 0.4f), end = Offset(size.width * 0.6f, size.height * 0.4f), strokeWidth = 3.5f)
                                    }
                                    else -> { // Financial
                                        drawCircle(color = MaritimeOutline, radius = size.minDimension * 0.4f, style = Stroke(width = 3.5f))
                                        drawLine(color = MaritimeOutline, start = Offset(size.width * 0.5f, size.height * 0.2f), end = Offset(size.width * 0.5f, size.height * 0.8f), strokeWidth = 3.5f)
                                    }
                                }
                            }

                            Text(
                                text = cat.uppercase(),
                                color = MaritimePrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        }
                        HorizontalDivider(color = MaritimeOutlineVariant.copy(alpha = 0.5f), modifier = Modifier.padding(top = 4.dp))
                    }
                }

                if (categoryDocs.isEmpty()) {
                    item {
                        Text(
                            text = "No se encontraron documentos en esta sección.",
                            color = MaritimeOnSurfaceVariant,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                        )
                    }
                } else {
                    items(categoryDocs) { doc ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp),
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
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = doc.name, color = MaritimePrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(text = doc.rId, color = MaritimeOnSurfaceVariant, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                                    }

                                    // Dynamic badge colored nicely
                                    val (badgeBg, badgeText) = when (doc.status) {
                                        "Active", "Verified", "Paid" -> Pair(LightGreen, DarkGreen)
                                        "Pending", "In Review" -> Pair(LightYellow, DarkYellow)
                                        "Expiring" -> Pair(LightRed, DarkRed)
                                        else -> Pair(MaritimeOutlineVariant.copy(alpha = 0.3f), MaritimeOnSurfaceVariant)
                                    }

                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(badgeBg)
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(text = doc.status.uppercase(), color = badgeText, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = doc.date, color = MaritimeOutline, fontSize = 12.sp)

                                    // Download & Upload Action mini-icons
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        // Download Icon representations
                                        Card(
                                            onClick = { /* Simulator trigger */ },
                                            colors = CardDefaults.cardColors(containerColor = MaritimeBackground),
                                            shape = RoundedCornerShape(4.dp),
                                            modifier = Modifier.size(32.dp),
                                            border = BorderStroke(0.5.dp, MaritimeOutlineVariant)
                                        ) {
                                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                                Canvas(modifier = Modifier.size(12.dp)) {
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.5f, 0f), end = Offset(size.width * 0.5f, size.height * 0.70f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.25f, size.height * 0.45f), end = Offset(size.width * 0.5f, size.height * 0.70f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.75f, size.height * 0.45f), end = Offset(size.width * 0.5f, size.height * 0.70f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(0f, size.height), end = Offset(size.width, size.height), strokeWidth = 3f)
                                                }
                                            }
                                        }

                                        // Upload Icon representations
                                        Card(
                                            onClick = { /* Simulator trigger */ },
                                            colors = CardDefaults.cardColors(containerColor = MaritimeBackground),
                                            shape = RoundedCornerShape(4.dp),
                                            modifier = Modifier.size(32.dp),
                                            border = BorderStroke(0.5.dp, MaritimeOutlineVariant)
                                        ) {
                                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                                Canvas(modifier = Modifier.size(12.dp)) {
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.5f, size.height), end = Offset(size.width * 0.5f, size.height * 0.30f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.25f, size.height * 0.55f), end = Offset(size.width * 0.5f, size.height * 0.30f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(size.width * 0.75f, size.height * 0.55f), end = Offset(size.width * 0.5f, size.height * 0.30f), strokeWidth = 3f)
                                                    drawLine(color = MaritimeSecondary, start = Offset(0f, 0f), end = Offset(size.width, 0f), strokeWidth = 3f)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Decorative bottom image card
            item {
                Spacer(modifier = Modifier.height(14.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(160.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        // Drawing container dock yard details for premium SaaS look
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawRect(
                                brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                                    colors = listOf(MaritimePrimaryContainer, MaritimePrimary)
                                )
                            )
                            // Draw vector cranes & ships
                            val w = size.width
                            val h = size.height
                            drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.1f, h), end = Offset(w * 0.3f, h * 0.3f), strokeWidth = 10f)
                            drawLine(color = Color.White.copy(alpha = 0.08f), start = Offset(w * 0.3f, h * 0.3f), end = Offset(w * 0.7f, h * 0.3f), strokeWidth = 6f)
                        }

                        // Text Overlay
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                                .fillMaxWidth(0.9f)
                        ) {
                            Text(
                                text = "Transparencia Operativa",
                                color = MaritimeSecondaryContainer,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "12 Nuevos manifiestos y certificados portuarios archivados exitosamente el día de hoy.",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }

        // FAB floating up trigger upload dialog
        LargeFloatingActionButton(
            onClick = { showUploadDialog = true },
            containerColor = MaritimePrimary,
            contentColor = Color.White,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 24.dp, end = 24.dp)
                .testTag("floating_upload_button")
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Subir Certificado",
                modifier = Modifier.size(36.dp)
            )
        }

        // Custom Document uploading Dialog
        if (showUploadDialog) {
            AlertDialog(
                onDismissRequest = { showUploadDialog = false },
                confirmButton = {
                    Button(
                        onClick = {
                            if (newDocName.isNotBlank()) {
                                onUploadDocument(newDocName, selectedCategory)
                                newDocName = ""
                                showUploadDialog = false
                            }
                        },
                        enabled = newDocName.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaritimePrimary)
                    ) {
                        Text("Subir Manifiesto")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showUploadDialog = false }) {
                        Text("Cancelar", color = MaritimeOnSurfaceVariant)
                    }
                },
                title = { Text("Subir Documento Digital", color = MaritimePrimary, fontWeight = FontWeight.Bold) },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Archivo", color = MaritimeOnSurfaceVariant, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        OutlinedTextField(
                            value = newDocName,
                            onValueChange = { newDocName = it },
                            placeholder = { Text("Ej. Safety_Manifest_9912.pdf") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedBorderColor = MaritimeSecondary
                            )
                        )

                        Text("Categoría", color = MaritimeOnSurfaceVariant, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf("Operational", "Legal", "Financial").forEach { cat ->
                                val isSelected = selectedCategory == cat
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isSelected) MaritimePrimary else MaritimeOutlineVariant.copy(alpha = 0.3f))
                                        .clickable { selectedCategory = cat }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = cat,
                                        color = if (isSelected) Color.White else MaritimeOnSurfaceVariant,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                containerColor = MaritimeSurface
            )
        }
    }
}
