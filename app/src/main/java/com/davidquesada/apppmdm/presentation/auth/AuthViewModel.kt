package com.davidquesada.apppmdm.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidquesada.apppmdm.data.repositories.AuthRepositoryImpl
import com.davidquesada.apppmdm.data.datasources.FirebaseAuthDataSource
import com.davidquesada.apppmdm.domain.usecases.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel : ViewModel() {

    // Crear las dependencias manualmente (sin Hilt)
    private val authDataSource = FirebaseAuthDataSource()
    private val authRepository = AuthRepositoryImpl(authDataSource)
    private val loginUseCase = LoginUseCase(authRepository)

    private val _loginState = MutableStateFlow<AuthState>(AuthState.Idle)
    val loginState: StateFlow<AuthState> = _loginState

    fun login(email: String, password: String) {
        _loginState.value = AuthState.Loading
        viewModelScope.launch {
            val result = loginUseCase(email, password)
            _loginState.value = if (result.isSuccess) {
                AuthState.Success("Login exitoso")
            } else {
                AuthState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }
}