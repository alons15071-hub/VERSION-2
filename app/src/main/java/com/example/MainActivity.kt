package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.PortalScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppScreen
import com.example.viewmodel.MaritimeViewModel

class MainActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // Instantiate State Coordinator ViewModel securely
    val viewModel = ViewModelProvider(this)[MaritimeViewModel::class.java]

    setContent {
      MyApplicationTheme {
        val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
        val splashProgress by viewModel.splashProgress.collectAsStateWithLifecycle()

        when (currentScreen) {
          AppScreen.SPLASH -> {
            SplashScreen(
              progress = splashProgress,
              modifier = Modifier.fillMaxSize()
            )
          }
          AppScreen.LOGIN -> {
            LoginScreen(
              onLoginSuccess = { email ->
                viewModel.login(email)
              },
              modifier = Modifier.fillMaxSize()
            )
          }
          AppScreen.PORTAL -> {
            PortalScreen(
              viewModel = viewModel,
              onLogout = {
                viewModel.logout()
              },
              modifier = Modifier.fillMaxSize()
            )
          }
        }
      }
    }
  }
}
