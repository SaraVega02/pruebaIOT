package com.example.prueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.prueba.ui.theme.PruebaTheme
import com.example.prueba.nav.AppNavGraph
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen() // sin keepSplash ni delay manual
        super.onCreate(savedInstanceState)
        setContent {
            PruebaTheme {
                AppNavGraph()
            }
        }
    }
}