package com.olumsvalit.softcl.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.preferences.PreferencesManager
import com.olumsvalit.softcl.util.CryptoManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    
    private val prefsManager = PreferencesManager(application)
    
    val theme = prefsManager.themeFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        "dark"
    )
    
    fun changePin(newPin: String) {
        viewModelScope.launch {
            val hashedPin = CryptoManager.hashPin(newPin)
            prefsManager.savePin(hashedPin)
        }
    }
    
    fun changeTheme(theme: String) {
        viewModelScope.launch {
            prefsManager.setTheme(theme)
        }
    }
}

