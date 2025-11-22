package com.sm.financeapp.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sm.financeapp.data.repositorio.RoomUserRepository
import com.sm.financeapp.dominio.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val repo: RoomUserRepository) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _passwordVisible = MutableStateFlow(false)
    val passwordVisible: StateFlow<Boolean> = _passwordVisible

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error

    fun onEmailChanged(value: String) { _email.value = value }
    fun onPasswordChanged(value: String) { _password.value = value }
    fun onTogglePasswordVisible() { _passwordVisible.value = !_passwordVisible.value }

    fun onLogin(callback: (User?) -> Unit) {
        val e = email.value.trim()
        val p = password.value
        if (e.isEmpty() || p.isEmpty()) {
            _error.value = "Completa todos los campos"
            callback(null)
            return
        }
        _isLoading.value = true
        _error.value = ""
        viewModelScope.launch {
            // Asumir que repo tiene método authenticate(emailOrUser, password): User?
            val user = try {
                repo.authenticate(e, p)
            } catch (_: Throwable) {
                null
            }
            _isLoading.value = false
            if (user != null) {
                callback(user)
            } else {
                _error.value = "Email o contraseña incorrectos"
                callback(null)
            }
        }
    }
}