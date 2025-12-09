package com.olumsvalit.softcl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.olumsvalit.softcl.navigation.NavGraph
import com.olumsvalit.softcl.navigation.Screen
import com.olumsvalit.softcl.ui.theme.OlympusVaultTheme
import com.olumsvalit.softcl.viewmodel.AuthState
import com.olumsvalit.softcl.viewmodel.AuthViewModel
import com.olumsvalit.softcl.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    
    private val authViewModel: AuthViewModel by viewModels()
    private val settingsViewModel: SettingsViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge (automatically handles window insets)
        enableEdgeToEdge()
        
        setContent {
            val theme by settingsViewModel.theme.collectAsState()
            val isDarkTheme = theme == "dark"
            
            OlympusVaultTheme(darkTheme = isDarkTheme) {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->
                    val navController = rememberNavController()
                    val authState by authViewModel.authState.collectAsState()
                    
                    val startDestination = when (authState) {
                        is AuthState.Authenticated -> Screen.MainHall.route
                        else -> Screen.Auth.route
                    }
                    
                    NavGraph(
                        navController = navController,
                        startDestination = startDestination,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}