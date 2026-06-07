package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.database.AppDatabase
import com.example.database.LaunchRequest
import com.example.repository.LaunchRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// Screen Enumeration
enum class AppScreen {
    SPLASH,
    LOGIN,
    PORTAL // Main Hub containing Bottom Navigation View states
}

// Bottom Bar views inside PORTAL
enum class PortalTab {
    HOME,
    HISTORY,
    ALERTS,
    PROFILE
}

// Document Manifest Item
data class MaritimeDoc(
    val id: String,
    val name: String,
    val rId: String, // e.g., "OP-7729-2024"
    val category: String, // "Operational", "Legal", "Financial"
    val date: String,
    val status: String // "Active", "Pending", "Verified", "Expiring", "Paid", "In Review"
)

// Active Alert/Notification Item
data class MaritimeNotification(
    val id: Int,
    val type: String, // "URGENT ACTION", "BOAT ARRIVAL", "STATUS UPDATE", "WEATHER ALERT"
    val title: String,
    val body: String,
    val time: String,
    val status: String, // "Unread", "Read"
    val isCritical: Boolean = false
)

// Live Vessel Map details
data class ActiveVessel(
    val id: String,
    val name: String,
    val status: String, // "Docked", "Transit", "Approaching"
    val eta: String,
    val speed: String, // e.g. "0.2 kn"
    val location: String, // e.g. "Terminal North"
    val berth: String, // e.g. "Berth 4C"
    val progress: Float, // 0.0 to 1.0 representing discharge or route
    val xOffset: Float, // relative positioning on radar canvas
    val yOffset: Float,
    val imageUrl: String = ""
)

class MaritimeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: LaunchRepository

    // Screen navigation flow
    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Portal view bottom navigation tabs
    private val _currentTab = MutableStateFlow(PortalTab.HOME)
    val currentTab: StateFlow<PortalTab> = _currentTab.asStateFlow()

    // Database flow for Launch requests
    val launchRequests: StateFlow<List<LaunchRequest>>

    // Selected category/filter in History view
    private val _historyFilter = MutableStateFlow("All Services")
    val historyFilter: StateFlow<String> = _historyFilter.asStateFlow()

    // Search text for History screen
    private val _historySearchQuery = MutableStateFlow("")
    val historySearchQuery: StateFlow<String> = _historySearchQuery.asStateFlow()

    // Search query for Document Management screen
    private val _docSearchQuery = MutableStateFlow("")
    val docSearchQuery: StateFlow<String> = _docSearchQuery.asStateFlow()

    // Notification states
    private val _notifications = MutableStateFlow<List<MaritimeNotification>>(emptyList())
    val notifications: StateFlow<List<MaritimeNotification>> = _notifications.asStateFlow()

    // Documents pool
    private val _documents = MutableStateFlow<List<MaritimeDoc>>(emptyList())
    val documents: StateFlow<List<MaritimeDoc>> = _documents.asStateFlow()

    // Selected Plan selection
    private val _selectedPlan = MutableStateFlow("Smart Control") // default popular
    val selectedPlan: StateFlow<String> = _selectedPlan.asStateFlow()

    // Active Live Vessels
    private val _activeVessels = MutableStateFlow<List<ActiveVessel>>(emptyList())
    val activeVessels: StateFlow<List<ActiveVessel>> = _activeVessels.asStateFlow()

    // Selected Active Vessel on Radar view or detailed card
    private val _selectedVessel = MutableStateFlow<ActiveVessel?>(null)
    val selectedVessel: StateFlow<ActiveVessel?> = _selectedVessel.asStateFlow()

    // Live splash progress bar float (0 to 1)
    private val _splashProgress = MutableStateFlow(0f)
    val splashProgress: StateFlow<Float> = _splashProgress.asStateFlow()

    // User session details
    private val _corporateEmail = MutableStateFlow("")
    val corporateEmail: StateFlow<String> = _corporateEmail.asStateFlow()

    init {
        val launchDao = AppDatabase.getDatabase(application, viewModelScope).launchRequestDao()
        repository = LaunchRepository(launchDao)

        // Observe Room flow
        launchRequests = repository.allRequests
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        // Initialize lists
        setupDefaultNotifications()
        setupDefaultDocuments()
        setupDefaultVessels()
        runSplashTimer()
    }

    private fun runSplashTimer() {
        viewModelScope.launch {
            _splashProgress.value = 0f
            val durations = 2500L
            val intervals = 50L
            val steps = durations / intervals
            val increment = 1f / steps

            for (i in 1..steps) {
                delay(intervals)
                _splashProgress.value = (_splashProgress.value + increment).coerceAtMost(1f)
            }
            // Transition to Login
            _currentScreen.value = AppScreen.LOGIN
        }
    }

    fun login(email: String) {
        _corporateEmail.value = email
        _currentScreen.value = AppScreen.PORTAL
    }

    fun logout() {
        _corporateEmail.value = ""
        _currentScreen.value = AppScreen.LOGIN
        _currentTab.value = PortalTab.HOME
    }

    fun setScreen(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun setTab(tab: PortalTab) {
        _currentTab.value = tab
    }

    fun setHistoryFilter(filter: String) {
        _historyFilter.value = filter
    }

    fun setHistorySearch(query: String) {
        _historySearchQuery.value = query
    }

    fun setDocSearch(query: String) {
        _docSearchQuery.value = query
    }

    fun selectPlan(planName: String) {
        _selectedPlan.value = planName
    }

    fun selectVessel(vessel: ActiveVessel?) {
        _selectedVessel.value = vessel
    }

    // Save standard Request to local SQLite DB with high-contrast verification
    fun submitLaunchRequest(
        puerto: String,
        vesselName: String,
        serviceType: String,
        date: String,
        time: String,
        observations: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val newRequest = LaunchRequest(
                puerto = puerto,
                vesselName = vesselName,
                serviceType = serviceType,
                date = date,
                time = time,
                observations = observations,
                status = "Pending", // Default when filed by user
                timestamp = System.currentTimeMillis()
            )
            repository.insert(newRequest)

            // Auto-generate notification trigger for immediate feedback
            viewModelScope.launch(Dispatchers.Main) {
                addNotification(
                    type = "STATUS UPDATE",
                    title = "Solicitud Enviada",
                    body = "Se ha registrado la solicitud para el navío \"$vesselName\" en el puerto de $puerto.",
                    isCritical = false
                )
                onSuccess()
            }
        }
    }

    // Delete single launch request
    fun removeLaunchRequest(request: LaunchRequest) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(request)
        }
    }

    // Clear all requests (e.g. restore defaults)
    fun clearAllRequests() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.clear()
        }
    }

    // Mark notifications as Read
    fun markAllNotificationsRead() {
        _notifications.value = _notifications.value.map {
            it.copy(status = "Read")
        }
    }

    fun markNotificationRead(id: Int) {
        _notifications.value = _notifications.value.map {
            if (it.id == id) it.copy(status = "Read") else it
        }
    }

    private fun addNotification(type: String, title: String, body: String, isCritical: Boolean) {
        val nextId = (_notifications.value.maxOfOrNull { it.id } ?: 0) + 1
        val newAlert = MaritimeNotification(
            id = nextId,
            type = type,
            title = title,
            body = body,
            time = "Now",
            status = "Unread",
            isCritical = isCritical
        )
        _notifications.value = listOf(newAlert) + _notifications.value
    }

    // Document mock uploading
    fun uploadMockDocument(name: String, category: String) {
        val nextNum = (1000..9999).random()
        val nextDoc = MaritimeDoc(
            id = "DOC-${System.currentTimeMillis() % 10000}",
            name = name,
            rId = "OP-$nextNum-2026",
            category = category,
            date = "Oct 26, 2026",
            status = "Pending"
        )
        _documents.value = listOf(nextDoc) + _documents.value
        addNotification(
            type = "STATUS UPDATE",
            title = "Documento Subido",
            body = "El archivo $name se ha cargado en la categoría $category y está bajo revisión.",
            isCritical = false
        )
    }

    // Setup initial data arrays mirroring target designs
    private fun setupDefaultNotifications() {
        _notifications.value = listOf(
            MaritimeNotification(
                id = 1,
                type = "URGENT ACTION",
                title = "Expiración de Documento",
                body = "La certificación de seguridad de la lancha \"Northern Star\" expira en 48 horas. Se requiere renovación para ingresar al puerto de Callao.",
                time = "12:45 PM",
                status = "Unread",
                isCritical = true
            ),
            MaritimeNotification(
                id = 2,
                type = "BOAT ARRIVAL",
                title = "Aproximación de Ever Given II",
                body = "Llegada programada al puerto de Chancay - Terminal 03 en 2 horas. Hora estimada de atraque: 13:45.",
                time = "11:30 AM",
                status = "Unread"
            ),
            MaritimeNotification(
                id = 3,
                type = "STATUS UPDATE",
                title = "Autorización de Carga",
                body = "El manifiesto ID #99218-CH fue aprobado por autoridades portuarias del Callao. Listo para descarga.",
                time = "09:15 AM",
                status = "Read"
            ),
            MaritimeNotification(
                id = 4,
                type = "WEATHER ALERT",
                title = "Alerta de Oleajes Anómalos",
                body = "Se detectó fuerte oleaje en la bahía exterior del Callao. Operaciones de lancha podrían sufrir retrasos preventivos.",
                time = "Yesterday",
                status = "Unread"
            )
        )
    }

    private fun setupDefaultDocuments() {
        _documents.value = listOf(
            MaritimeDoc(
                id = "doc1",
                name = "Vessel Arrival Permit",
                rId = "OP-7729-2024",
                category = "Operational",
                date = "Oct 12, 2024",
                status = "Active"
            ),
            MaritimeDoc(
                id = "doc2",
                name = "Safety Manifest",
                rId = "OP-9910-2024",
                category = "Operational",
                date = "Oct 14, 2024",
                status = "Pending"
            ),
            MaritimeDoc(
                id = "doc3",
                name = "Port Concession Lease",
                rId = "LEG-001-CH",
                category = "Legal",
                date = "Jan 01, 2024",
                status = "Verified"
            ),
            MaritimeDoc(
                id = "doc4",
                name = "Environment Clearance",
                rId = "ENV-882-2024",
                category = "Legal",
                date = "Oct 28, 2024",
                status = "Expiring"
            ),
            MaritimeDoc(
                id = "doc5",
                name = "Berthing Fee Invoice",
                rId = "INV-4456102",
                category = "Financial",
                date = "Oct 10, 2024",
                status = "Paid"
            ),
            MaritimeDoc(
                id = "doc6",
                name = "Fuel Surcharge Rec.",
                rId = "INV-4456105",
                category = "Financial",
                date = "Oct 11, 2024",
                status = "In Review"
            )
        )
    }

    private fun setupDefaultVessels() {
        _activeVessels.value = listOf(
            ActiveVessel(
                id = "1",
                name = "MS MARINER",
                status = "Docked",
                eta = "14:45",
                speed = "0.2 kn",
                location = "Terminal North",
                berth = "Berth 4C",
                progress = 0.8f,
                xOffset = 0.35f,
                yOffset = 0.48f,
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuAtANvZr4rEqneZRiOvVEAm1teMXZauGJ6OD9z8NyGfj_K8eV14HHe-AcuUhzT8DvmLTmCe384wDtZUj5pMwuf7t89psK4WBwWLCO0w2BNbGak7zsU7i3X9FRZ87v9_m5p5RW5tgnZKTa8_j6TDcOhoPnM90kpjtv2w3YTStgklXNgiWfgLQGajwLKn7XuxRgM9TLS-tFgHEw4JUC8qaFlCfBaUOgiBuothHsP_6TAUtd6NHqExxyepPuIC2YpRHIKak3OAetFUS4AR"
            ),
            ActiveVessel(
                id = "2",
                name = "ANDES FREIGHTER",
                status = "Transit",
                eta = "04:30",
                speed = "14.5 kn",
                location = "Chancay Port",
                berth = "Berth 03",
                progress = 0.65f,
                xOffset = 0.65f,
                yOffset = 0.35f,
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBYXcCE8ssVx38FIlJFZYRZEWNsIcAUTYOP1mXkHgnsL8_5GNzwO_BUkTfunkp3C9PAvg9tITMGKcv8NCarwt-uduXQcbKQzdQQ2A2EeFzkq7QbM8IZ16xX7uhZt9yRTGq3F2rv03KTgu3O4Qa-QvVgOJoh-45KpPrTVRAKctmj9uQWkTAvBVxP3NolE83TQC68l-0ldBUCvVEsgqgXEUhUQOBHuOOtuiZJNR6c29Pd4CPoP70VQcmHwtnF8VK8DLEu_mcJjXvxXrHh"
            )
        )
        // Select standard MS MARINER first to mirror design screenshots
        _selectedVessel.value = _activeVessels.value.first()
    }
}
