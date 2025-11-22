package com.sm.financeapp.ui.login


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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onNavigateToRegister: () -> Unit = {},
    onLoginSuccess: (com.sm.financeapp.dominio.model.User?) -> Unit = {}
) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val passwordVisible by viewModel.passwordVisible.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0F1A23)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .verticalScroll(rememberScrollState()) // permite scroll
                .navigationBarsPadding()               // evita que se tape abajo
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            // Icono circular con borde
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(48.dp))
                    .background(Color(0xFF163232))
                    .border(2.dp, Color(0xFF2EE48D), RoundedCornerShape(48.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Icono de wallet simplificado
                Text(text = "💼", fontSize = 48.sp, color = Color(0xFF2EE48D), fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(20.dp))
            Text(text = "Bienvenido de nuevo", color = Color.White, fontSize = 30.sp)
            Spacer(Modifier.height(28.dp))

            // Email / usuario
            Text(text = "Email o nombre de usuario", color = Color(0xFF9AA3AE))
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.onEmailChanged(it) },
                placeholder = { Text("Ingresa tu email o usuario", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            // Password
            Text(text = "Contraseña", color = Color(0xFF9AA3AE))
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { viewModel.onPasswordChanged(it) },
                placeholder = { Text("Ingresa tu contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { viewModel.onTogglePasswordVisible() }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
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

            Spacer(Modifier.weight(1f))

            if (error.isNotBlank()) {
                Text(text = error, color = Color(0xFFFF6B6B))
                Spacer(Modifier.height(8.dp))
            }

            // Botón
            Button(
                onClick = {
                    viewModel.onLogin { user ->
                        if (user != null) onLoginSuccess(user)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(18.dp)),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2EE48D))
            ) {
                if (isLoading) CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(20.dp)) else Text("Iniciar sesión", color = Color.Black)
            }

            Spacer(Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "¿No tienes una cuenta? ", color = Color(0xFF9AA3AE))
                Text(
                    text = "Crear una cuenta",
                    color = Color(0xFF2EE48D),
                    modifier = Modifier.clickable { onNavigateToRegister() }
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

// Preview simple que no depende del ViewModel ni de Room
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLoginScreen() {
    var email by remember { mutableStateOf("usuario@ejemplo.com") }
    var password by remember { mutableStateOf("123456") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize().systemBarsPadding(), color = Color(0xFF0F1A23)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .padding(top=10.dp)
                    .size(96.dp)
                    .clip(RoundedCornerShape(48.dp))
                    .background(Color(0xFF163232))
                    .border(2.dp, Color(0xFF2EE48D), RoundedCornerShape(48.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "💼", fontSize = 48.sp, color = Color(0xFF2EE48D), fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(20.dp))
            Text(text = "Bienvenido de nuevo", color = Color.White, fontSize = 30.sp)
            Spacer(Modifier.height(28.dp))

            Text(text = "Email o nombre de usuario", color = Color(0xFF9AA3AE))
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Ingresa tu email o usuario", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color(0x11222B30),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color(0x11414141),
                    textColor = Color.White
                )
            )

            Spacer(Modifier.height(16.dp))

            Text(text = "Contraseña", color = Color(0xFF9AA3AE))
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Ingresa tu contraseña", color = Color(0xFF60707B)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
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

            Spacer(Modifier.weight(1f))

            if (error.isNotBlank()) {
                Text(text = error, color = Color(0xFFFF6B6B))
                Spacer(Modifier.height(8.dp))
            }

            Button(
                onClick = { /* simular login */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(18.dp)),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2EE48D))
            ) {
                if (isLoading) CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(20.dp)) else Text("Iniciar sesión", color = Color.Black)
            }

            Spacer(Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "¿No tienes una cuenta? ", color = Color(0xFF9AA3AE))
                Text(
                    text = "Crear una cuenta",
                    color = Color(0xFF2EE48D),
                    modifier = Modifier.padding(4.dp).clickable { /* navegar */ },
                            fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
