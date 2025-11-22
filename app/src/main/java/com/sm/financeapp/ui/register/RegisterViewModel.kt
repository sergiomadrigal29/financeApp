package com.sm.financeapp.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sm.financeapp.data.repositorio.RoomUserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

class RegisterViewModel(private val repo: RoomUserRepository) : ViewModel() {

    private val _fullName = MutableStateFlow("")
    val fullName: StateFlow<String> = _fullName

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword

    private val _passwordVisible = MutableStateFlow(false)
    val passwordVisible: StateFlow<Boolean> = _passwordVisible

    private val _confirmPasswordVisible = MutableStateFlow(false)
    val confirmPasswordVisible: StateFlow<Boolean> = _confirmPasswordVisible

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error

    // Computar si las contraseñas coinciden
    val passwordsMatch: StateFlow<Boolean> = combine(_password, _confirmPassword) { pwd, confirmPwd ->
        confirmPwd.isEmpty() || pwd == confirmPwd
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = true
    )

    fun onFullNameChanged(value: String) {
        _fullName.value = value
        _error.value = ""
    }

    fun onEmailChanged(value: String) {
        _email.value = value
        _error.value = ""
    }

    fun onPasswordChanged(value: String) {
        _password.value = value
        _error.value = ""
    }

    fun onConfirmPasswordChanged(value: String) {
        _confirmPassword.value = value
        _error.value = ""
    }

    fun onTogglePasswordVisible() {
        _passwordVisible.value = !_passwordVisible.value
    }

    fun onToggleConfirmPasswordVisible() {
        _confirmPasswordVisible.value = !_confirmPasswordVisible.value
    }

    fun onRegister(callback: (Boolean) -> Unit) {
        val name = fullName.value.trim()
        val e = email.value.trim()
        val pwd = password.value
        val confirmPwd = confirmPassword.value

        // Validaciones
        if (name.isEmpty() || e.isEmpty() || pwd.isEmpty() || confirmPwd.isEmpty()) {
            _error.value = "Completa todos los campos"
            callback(false)
            return
        }

        if (pwd != confirmPwd) {
            _error.value = "Las contraseñas no coinciden"
            callback(false)
            return
        }

        if (pwd.length < 6) {
            _error.value = "La contraseña debe tener al menos 6 caracteres"
            callback(false)
            return
        }

        // Validar formato de email básico
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
            _error.value = "Ingresa un correo electrónico válido"
            callback(false)
            return
        }

        _isLoading.value = true
        _error.value = ""

        viewModelScope.launch {
            try {
                // Verificar si el email ya existe
                val existingUser = repo.getUserByEmail(e)
                if (existingUser != null) {
                    _isLoading.value = false
                    _error.value = "Este correo electrónico ya está registrado"
                    callback(false)
                    return@launch
                }

                // Crear el usuario (en producción, deberías hashear la contraseña)
                val userId = repo.createUser(name, e, pwd)
                _isLoading.value = false
                if (userId > 0) {
                    callback(true)
                } else {
                    _error.value = "Error al crear la cuenta. Intenta nuevamente."
                    callback(false)
                }
            } catch (ex: Exception) {
                _isLoading.value = false
                _error.value = when {
                    ex.message?.contains("UNIQUE constraint", ignoreCase = true) == true -> 
                        "Este correo electrónico ya está registrado"
                    else -> "Error al crear la cuenta: ${ex.message ?: "Error desconocido"}"
                }
                callback(false)
            }
        }
    }
}

