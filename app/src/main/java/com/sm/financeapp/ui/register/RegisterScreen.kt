package com.sm.financeapp.ui.register

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(
    viewModel: RegisterViewModel,
    onNavigateToLogin: () -> Unit = {},
    onRegisterSuccess: () -> Unit = {}
) {
    val fullName by viewModel.fullName.collectAsState()
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val confirmPassword by viewModel.confirmPassword.collectAsState()
    val passwordVisible by viewModel.passwordVisible.collectAsState()
    val confirmPasswordVisible by viewModel.confirmPasswordVisible.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val passwordsMatch by viewModel.passwordsMatch.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0F1A23)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            
            // Título
            Text(
                text = "Crear Cuenta",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(Modifier.height(32.dp))

            // Campo Nombre Completo
            Text(
                text = "Nombre Completo",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = fullName,
                onValueChange = { viewModel.onFullNameChanged(it) },
                placeholder = { Text("Nombre Completo", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Persona",
                        tint = Color(0xFF9AA3AE),
                        modifier = Modifier.size(20.dp)
                    )
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Correo Electrónico
            Text(
                text = "Correo Electrónico",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.onEmailChanged(it) },
                placeholder = { Text("tu@email.com", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email",
                        tint = Color(0xFF9AA3AE),
                        modifier = Modifier.size(20.dp)
                    )
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Contraseña
            Text(
                text = "Contraseña",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { viewModel.onPasswordChanged(it) },
                placeholder = { Text("Crea una contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { viewModel.onTogglePasswordVisible() }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = Color(0xFF9AA3AE)
                        )
                    }
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Confirmar Contraseña
            Text(
                text = "Confirmar Contraseña",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { viewModel.onConfirmPasswordChanged(it) },
                placeholder = { Text("Confirma tu contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { viewModel.onToggleConfirmPasswordVisible() }) {
                        Icon(
                            imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (confirmPasswordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = Color(0xFF9AA3AE)
                        )
                    }
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = if (!passwordsMatch && confirmPassword.isNotEmpty()) Color(0xFFFF4444) else Color.Transparent,
                    unfocusedBorderColor = if (!passwordsMatch && confirmPassword.isNotEmpty()) Color(0xFFFF4444) else Color(0x11414141),
                    textColor = Color.White
                )
            )

            // Mensaje de error si las contraseñas no coinciden
            if (!passwordsMatch && confirmPassword.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Las contraseñas no coinciden.",
                    color = Color(0xFFFF4444),
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.weight(1f))

            // Mensaje de error general
            if (error.isNotBlank()) {
                Text(
                    text = error,
                    color = Color(0xFFFF6B6B),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
            }

            // Botón Crear Cuenta
            Button(
                onClick = {
                    viewModel.onRegister { success ->
                        if (success) onRegisterSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(18.dp)),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2EE48D)),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text(
                        text = "Crear Cuenta",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Link para volver al login
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "¿Ya tienes una cuenta? ",
                    color = Color(0xFF9AA3AE),
                    fontSize = 14.sp
                )
                Text(
                    text = "Inicia Sesión",
                    color = Color(0xFF2EE48D),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegisterScreen() {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    val passwordsMatch = password == confirmPassword || confirmPassword.isEmpty()

    Surface(modifier = Modifier.fillMaxSize().systemBarsPadding(), color = Color(0xFF0F1A23)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            
            Text(
                text = "Crear Cuenta",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(Modifier.height(32.dp))

            // Campo Nombre Completo
            Text(
                text = "Nombre Completo",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = { Text("Nombre Completo", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Persona",
                        tint = Color(0xFF9AA3AE),
                        modifier = Modifier.size(20.dp)
                    )
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Correo Electrónico
            Text(
                text = "Correo Electrónico",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("tu@email.com", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email",
                        tint = Color(0xFF9AA3AE),
                        modifier = Modifier.size(20.dp)
                    )
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Contraseña
            Text(
                text = "Contraseña",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Crea una contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = Color(0xFF9AA3AE)
                        )
                    }
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Confirmar Contraseña
            Text(
                text = "Confirmar Contraseña",
                color = Color(0xFF9AA3AE),
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                placeholder = { Text("Confirma tu contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (confirmPasswordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = Color(0xFF9AA3AE)
                        )
                    }
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = if (!passwordsMatch && confirmPassword.isNotEmpty()) Color(0xFFFF4444) else Color.Transparent,
                    unfocusedBorderColor = if (!passwordsMatch && confirmPassword.isNotEmpty()) Color(0xFFFF4444) else Color(0x11414141),
                    textColor = Color.White
                )
            )

            // Mensaje de error si las contraseñas no coinciden
            if (!passwordsMatch && confirmPassword.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Las contraseñas no coinciden.",
                    color = Color(0xFFFF4444),
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.weight(1f))

            // Mensaje de error general
            if (error.isNotBlank()) {
                Text(
                    text = error,
                    color = Color(0xFFFF6B6B),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
            }

            // Botón Crear Cuenta
            Button(
                onClick = {
                    // simular
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(18.dp)),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2EE48D)),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text(
                        text = "Crear Cuenta",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Link para volver al login
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "¿Ya tienes una cuenta? ",
                    color = Color(0xFF9AA3AE),
                    fontSize = 14.sp
                )
                Text(
                    text = "Inicia Sesión",
                    color = Color(0xFF2EE48D),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { /* navegar */ }
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
