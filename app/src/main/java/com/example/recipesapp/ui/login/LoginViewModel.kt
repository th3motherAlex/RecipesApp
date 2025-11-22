package com.example.recipesapp.ui.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    val email = mutableStateOf("")
    val password = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val isLoggedIn = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)

    fun login() {
        if (email.value.isBlank() || password.value.isBlank()) {
            errorMessage.value = "Completa todos los campos"
            return
        }
        isLoading.value = true
        errorMessage.value = null

        viewModelScope.launch {
            delay(1500)
            isLoggedIn.value = true
            isLoading.value = false
        }
    }
}
