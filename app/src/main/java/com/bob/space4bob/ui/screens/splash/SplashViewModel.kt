package com.bob.space4bob.ui.screens.splash

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {
    // Simulate loading resources
    var isAppReady by mutableStateOf(false)
        private set

    var isUserLoggedIn by mutableStateOf(false) // Replace with real auth check
        private set

    init {
        viewModelScope.launch {
            delay(2000) // simulate splash duration
            // Here, check auth state (SharedPreferences, DataStore, or Firebase)
            isUserLoggedIn = checkIfUserLoggedIn()
            isAppReady = true
        }
    }

    private fun checkIfUserLoggedIn(): Boolean {
        // TODO: Replace with real logic
        return false
    }
}