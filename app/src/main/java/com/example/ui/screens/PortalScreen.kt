package com.example.ui.screens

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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.theme.*
import com.example.viewmodel.ActiveVessel
import com.example.viewmodel.MaritimeViewModel
import com.example.viewmodel.PortalTab

// Enum to coordinate deeper sub screen bento overlays
enum class SubScreen {
    NONE,
    FORM,
    DOCUMENTS,
    REPORTS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortalScreen(
    viewModel: MaritimeViewModel,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val launchRequests by viewModel.launchRequests.collectAsStateWithLifecycle()
    val historyFilter by viewModel.historyFilter.collectAsStateWithLifecycle()
    val historySearchQuery by viewModel.historySearchQuery.collectAsStateWithLifecycle()
    val docSearchQuery by viewModel.docSearchQuery.collectAsStateWithLifecycle()
    val notifications by viewModel.notifications.collectAsStateWithLifecycle()
    val documents by viewModel.documents.collectAsStateWithLifecycle()
    val selectedPlan by viewModel.selectedPlan.collectAsStateWithLifecycle()
    val activeVessels by viewModel.activeVessels.collectAsStateWithLifecycle()
    val selectedVessel by viewModel.selectedVessel.collectAsStateWithLifecycle()
    val corporateEmail by viewModel.corporateEmail.collectAsStateWithLifecycle()

    var activeSubScreen by remember { mutableStateOf(SubScreen.NONE) }

    // Count unread alerts for circular badge header
    val unreadAlertsCount = remember(notifications) {
        notifications.count { it.status == "Unread" }
    }

    Scaffold(
        modifier = modifier.testTag("portal_screen"),
        topBar = {
            // Elegant top corporate navigation banner
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.clickable { activeSubScreen = SubScreen.NONE }
                    ) {
                        // Drawing miniature anchor logo
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(MaritimePrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(16.dp)) {
                                val w = size.width
                                val h = size.height
                                val strokeWidth = 3f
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
                                drawLine(color = MaritimeSecondaryContainer, start = Offset(w * 0.5f, h * 0.5f), end = Offset(w * 0.5f, h * 0.9f), strokeWidth = strokeWidth)
                            }
                        }

                        Column {
                            Text(
                                text = "Smart Launch",
                                color = MaritimePrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "SISTEMA MARÍTIMO",
                                color = MaritimeOnSurfaceVariant,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                },
                actions = {
                    // Document Repository quick action shortcut
                    IconButton(
                        onClick = { activeSubScreen = SubScreen.DOCUMENTS },
                        modifier = Modifier.testTag("action_documents")
                    ) {
                        // Document Icon representation
                        Canvas(modifier = Modifier.size(20.dp)) {
                            drawRoundRect(
                                color = MaritimePrimary,
                                topLeft = Offset(size.width * 0.15f, size.height * 0.15f),
                                size = androidx.compose.ui.geometry.Size(size.width * 0.7f, size.height * 0.7f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f),
                                style = Stroke(width = 3f)
                            )
                            drawLine(color = MaritimePrimary, start = Offset(size.width * 0.35f, size.height * 0.35f), end = Offset(size.width * 0.65f, size.height * 0.35f), strokeWidth = 2.5f)
                            drawLine(color = MaritimePrimary, start = Offset(size.width * 0.35f, size.height * 0.55f), end = Offset(size.width * 0.55f, size.height * 0.55f), strokeWidth = 2.5f)
                        }
                    }

                    // Report KPI statistics quick action shortcut
                    IconButton(
                        onClick = { activeSubScreen = SubScreen.REPORTS },
                        modifier = Modifier.testTag("action_charts")
                    ) {
                        // Mini columns graph representation
                        Canvas(modifier = Modifier.size(20.dp)) {
                            drawRect(color = MaritimeSecondary, topLeft = Offset(0f, size.height * 0.6f), size = androidx.compose.ui.geometry.Size(4.dp.toPx(), size.height * 0.4f))
                            drawRect(color = MaritimeSecondary, topLeft = Offset(6.dp.toPx(), size.height * 0.3f), size = androidx.compose.ui.geometry.Size(4.dp.toPx(), size.height * 0.7f))
                            drawRect(color = MaritimeSecondary, topLeft = Offset(12.dp.toPx(), size.height * 0.1f), size = androidx.compose.ui.geometry.Size(4.dp.toPx(), size.height * 0.9f))
                        }
                    }

                    // Alerts system shortcut with unread numbers badge count
                    Box(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(36.dp)
                            .clickable {
                                activeSubScreen = SubScreen.NONE
                                viewModel.setTab(PortalTab.ALERTS)
                            }
                            .testTag("action_alerts"),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(22.dp)) {
                            val r = size.minDimension / 2f
                            // draw custom alarm bell vector
                            drawCircle(color = MaritimePrimary, radius = r * 0.7f, center = Offset(size.width * 0.5f, size.height * 0.45f), style = Stroke(width = 3.5f))
                            drawArc(
                                color = MaritimePrimary,
                                startAngle = 0f,
                                sweepAngle = 180f,
                                useCenter = false,
                                topLeft = Offset(size.width * 0.17f, size.height * 0.65f),
                                size = androidx.compose.ui.geometry.Size(size.width * 0.66f, size.height * 0.2f),
                                style = Stroke(width = 3.5f)
                            )
                        }

                        if (unreadAlertsCount > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(MaritimeError),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = unreadAlertsCount.toString(),
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaritimeSurface,
                    titleContentColor = MaritimePrimary
                ),
                modifier = Modifier.border(0.5.dp, MaritimeOutlineVariant)
            )
        },
        bottomBar = {
            if (activeSubScreen == SubScreen.NONE) {
                NavigationBar(
                    containerColor = MaritimeSurface,
                    tonalElevation = 8.dp,
                    modifier = Modifier.border(0.5.dp, MaritimeOutlineVariant)
                ) {
                    val tabs = listOf(
                        Pair(PortalTab.HOME, "Home"),
                        Pair(PortalTab.HISTORY, "Historial"),
                        Pair(PortalTab.ALERTS, "Monitoreo"),
                        Pair(PortalTab.PROFILE, "Configuración")
                    )

                    tabs.forEach { (tab, label) ->
                        val isSelected = currentTab == tab
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { viewModel.setTab(tab) },
                            icon = {
                                // Draw icons directly to guarantee pristine rendering on empty screens
                                Canvas(modifier = Modifier.size(24.dp)) {
                                    val strokeW = 4.5f
                                    val col = if (isSelected) MaritimePrimary else MaritimeOutline
                                    when (tab) {
                                        PortalTab.HOME -> {
                                            // Draw home outline polygon
                                            val path = androidx.compose.ui.graphics.Path().apply {
                                                moveTo(size.width * 0.5f, size.height * 0.15f)
                                                lineTo(size.width * 0.15f, size.height * 0.55f)
                                                lineTo(size.width * 0.15f, size.height * 0.85f)
                                                lineTo(size.width * 0.85f, size.height * 0.85f)
                                                lineTo(size.width * 0.85f, size.height * 0.55f)
                                                close()
                                            }
                                            drawPath(path = path, color = col, style = Stroke(width = strokeW))
                                        }
                                        PortalTab.HISTORY -> {
                                            // Draw clock circular representation
                                            drawCircle(color = col, radius = size.minDimension * 0.4f, style = Stroke(width = strokeW))
                                            drawLine(color = col, start = Offset(size.width * 0.5f, size.height * 0.5f), end = Offset(size.width * 0.5f, size.height * 0.25f), strokeWidth = strokeW, cap = StrokeCap.Round)
                                            drawLine(color = col, start = Offset(size.width * 0.5f, size.height * 0.5f), end = Offset(size.width * 0.70f, size.height * 0.5f), strokeWidth = strokeW, cap = StrokeCap.Round)
                                        }
                                        PortalTab.ALERTS -> {
                                            // Draw circular sonar radar representation
                                            drawCircle(color = col, radius = size.minDimension * 0.4f, style = Stroke(width = strokeW))
                                            drawCircle(color = col, radius = size.minDimension * 0.15f)
                                        }
                                        PortalTab.PROFILE -> {
                                            // Settings gear outline
                                            drawCircle(color = col, radius = size.minDimension * 0.25f, center = Offset(size.width * 0.5f, size.height * 0.5f), style = Stroke(width = strokeW))
                                            drawLine(color = col, start = Offset(size.width * 0.5f, 0f), end = Offset(size.width * 0.5f, size.height), strokeWidth = strokeW)
                                            drawLine(color = col, start = Offset(0f, size.height * 0.5f), end = Offset(size.width, size.height * 0.5f), strokeWidth = strokeW)
                                        }
                                    }
                                }
                            },
                            label = { Text(label, fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaritimePrimary,
                                unselectedIconColor = MaritimeOutline,
                                selectedTextColor = MaritimePrimary,
                                unselectedTextColor = MaritimeOutline,
                                indicatorColor = MaritimeSecondaryContainer.copy(alpha = 0.25f)
                            )
                        )
                    }
                }
            } else {
                // If a sub screen is open, display bottom bar containing a clean "Back to Home Hub" CTA
                BottomAppBar(
                    containerColor = MaritimePrimary,
                    modifier = Modifier.height(64.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { activeSubScreen = SubScreen.NONE },
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "← VOLVER AL MENÚ PRINCIPAL",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Overlays management
            if (activeSubScreen != SubScreen.NONE) {
                // Render deeper view bento states
                when (activeSubScreen) {
                    SubScreen.FORM -> {
                        RequestFormScreen(
                            onSubmitRequest = { puerto, vessel, service, date, time, obs ->
                                viewModel.submitLaunchRequest(puerto, vessel, service, date, time, obs) {
                                    activeSubScreen = SubScreen.NONE
                                    viewModel.setTab(PortalTab.HISTORY)
                                }
                            },
                            onBack = { activeSubScreen = SubScreen.NONE }
                        )
                    }
                    SubScreen.DOCUMENTS -> {
                        DocumentScreen(
                            documents = documents,
                            searchQuery = docSearchQuery,
                            onSearchChange = { viewModel.setDocSearch(it) },
                            onUploadDocument = { name, cat ->
                                viewModel.uploadMockDocument(name, cat)
                            }
                        )
                    }
                    SubScreen.REPORTS -> {
                        ReportScreen()
                    }
                    else -> {}
                }
            } else {
                // Render active bottom bar tabs content
                when (currentTab) {
                    PortalTab.HOME -> {
                        HomeScreen(
                            activeVessels = activeVessels,
                            onAddRequestClick = { activeSubScreen = SubScreen.FORM },
                            onTabSwitch = { tab -> viewModel.setTab(tab) },
                            onRadarSwitch = { vessel ->
                                viewModel.selectVessel(vessel)
                                viewModel.setTab(PortalTab.ALERTS)
                            }
                        )
                    }
                    PortalTab.HISTORY -> {
                        HistoryScreen(
                            requests = launchRequests,
                            filter = historyFilter,
                            searchQuery = historySearchQuery,
                            onFilterChange = { viewModel.setHistoryFilter(it) },
                            onSearchChange = { viewModel.setHistorySearch(it) },
                            onTrackLiveClick = { name ->
                                val match = activeVessels.firstOrNull { it.name.contains(name, ignoreCase = true) }
                                if (match != null) {
                                    viewModel.selectVessel(match)
                                }
                                viewModel.setTab(PortalTab.ALERTS)
                            },
                            onDeleteRequest = { req ->
                                viewModel.removeLaunchRequest(req)
                            }
                        )
                    }
                    PortalTab.ALERTS -> {
                        RadarScreen(
                            vessels = activeVessels,
                            selectedVessel = selectedVessel,
                            onVesselSelect = { viewModel.selectVessel(it) }
                        )
                    }
                    PortalTab.PROFILE -> {
                        ProfileScreen(
                            userEmail = corporateEmail,
                            selectedPlan = selectedPlan,
                            onPlanSelect = { viewModel.selectPlan(it) },
                            onLogoutClick = onLogout
                        )
                    }
                }
            }
        }
    }
}
