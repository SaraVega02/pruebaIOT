package com.example.prueba.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.prueba.screens.login.AuthViewModel
import com.example.prueba.screens.login.AuthState
import com.example.prueba.nav.Route
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun RegisterScreen(
    nav: NavController,
    viewModel: AuthViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pwd by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val state by viewModel.authState.collectAsState()

    LaunchedEffect(state) {
        if (state is AuthState.Unauthenticated) {
            // Registro exitoso, navegar a Login
            nav.navigate(Route.Login.path) {
                popUpTo(Route.Register.path) { inclusive = true }
            }
        }
        if (state is AuthState.Error) {
            error = (state as AuthState.Error).message
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Crear cuenta", fontSize = MaterialTheme.typography.headlineMedium.fontSize)
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = pwd,
            onValueChange = { pwd = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(16.dp))
        error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        Button(
            onClick = {
                if (name.isBlank() || email.isBlank() || pwd.isBlank()) {
                    error = "Completa todos los campos"
                } else {
                    error = null
                    viewModel.register(
                        name = name,
                        email = email,
                        pass = pwd,
                        onSuccess = {
                            nav.navigate(Route.Login.path) {
                                popUpTo(Route.Register.path) { inclusive = true }
                            }
                        },
                        onFail = { msg -> error = msg }
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Crear cuenta")
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(
            onClick = { nav.navigate(Route.Login.path) }
        ) {
            Text("Ya tengo una cuenta")
        }
    }
}
