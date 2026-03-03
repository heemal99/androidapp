package com.example.milkman.viewmodel

import androidx.lifecycle.ViewModel
import com.example.milkman.model.UserModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class AuthState(
    val user: UserModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val signUpSuccess: Boolean = false
)

class AuthViewModel : ViewModel() {
    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    fun signUp(fullName: String, email: String, phone: String, password: String) {
        // TODO: Implement signup logic
    }

    fun login(email: String, password: String, onLoginSuccess: (String) -> Unit) {
        // TODO: Implement login logic
    }

    fun clearSignUpSuccess() {
        _authState.value = _authState.value.copy(signUpSuccess = false)
    }
}