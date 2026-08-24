package com.example.eisenhower

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.eisenhower.ui.EisenhowerApp
import com.example.eisenhower.ui.theme.EisenhowerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as EisenhowerApplication).container

        setContent {
            EisenhowerTheme {
                EisenhowerApp(container = container)
            }
        }
    }
}