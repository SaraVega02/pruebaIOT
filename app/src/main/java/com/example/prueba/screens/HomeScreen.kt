package com.example.prueba.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prueba.data.remote.dto.UserDto
import com.example.prueba.screens.login.AuthState
import com.example.prueba.screens.login.AuthViewModel
import com.example.prueba.ui.theme.PruebaTheme

@Composable
fun LoginContent(authState: AuthState, onLogout: () -> Unit ) {
    Column( modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mostrar datos del usuario si están disponibles
        if (authState is AuthState.Authenticated) {
            val user = (authState as AuthState.Authenticated).user
            Text("Bienvenido ${user.name}", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(20.dp))
        }
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar sesión")
        }
    }
}
@Composable
fun HomeScreen(
    vm: AuthViewModel = viewModel(),
    onLogoutDone: () -> Unit
) {
    val authState by vm.authState.collectAsState()
    // Si después de logout el estado cambia a Unauthenticated, navegar
    LaunchedEffect(authState) {
        if (authState is AuthState.Unauthenticated) {
            onLogoutDone()
        }
    }
    LoginContent(
        authState = authState,
        onLogout = { vm.logout() }
    )
}
@Composable
fun HomeContentPreviewUI(
    authState: AuthState,
    onLogout: () -> Unit = {}
) {
    LoginContent(
        authState = authState,
        onLogout = onLogout
    )
}
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    PruebaTheme {
        HomeContentPreviewUI(
            authState = AuthState.Authenticated(
                user = UserDto(
                    id = 1,
                    name = "Javier Ahumada",
                    email = "javier@example.com"
                )
            )
        )
    }
}


