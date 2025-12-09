package com.olumsvalit.softcl.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.preferences.PreferencesManager
import com.olumsvalit.softcl.util.CryptoManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val prefsManager = PreferencesManager(application)
    
    val isFirstLaunch = prefsManager.isFirstLaunch.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        true
    )
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    init {
        checkAuthStatus()
    }
    
    private fun checkAuthStatus() {
        viewModelScope.launch {
            prefsManager.pinFlow.collect { pin ->
                _authState.value = if (pin.isNullOrEmpty()) {
                    AuthState.NeedSetup
                } else {
                    AuthState.NeedAuth
                }
            }
        }
    }
    
    fun setupPin(pin: String) {
        viewModelScope.launch {
            val hashedPin = CryptoManager.hashPin(pin)
            prefsManager.savePin(hashedPin)
            prefsManager.setFirstLaunchComplete()
            _authState.value = AuthState.Authenticated
        }
    }
    
    fun authenticate(pin: String): Boolean {
        val hashedPin = CryptoManager.hashPin(pin)
        var isValid = false
        
        viewModelScope.launch {
            prefsManager.pinFlow.first()?.let { storedPin ->
                isValid = hashedPin == storedPin
                if (isValid) {
                    _authState.value = AuthState.Authenticated
                }
            }
        }
        
        return isValid
    }
    
    suspend fun verifyPin(pin: String): Boolean {
        val hashedPin = CryptoManager.hashPin(pin)
        val storedPin = prefsManager.pinFlow.first()
        return hashedPin == storedPin
    }
    
    fun logout() {
        _authState.value = AuthState.NeedAuth
    }
}

sealed class AuthState {
    object Loading : AuthState()
    object NeedSetup : AuthState()
    object NeedAuth : AuthState()
    object Authenticated : AuthState()
}

