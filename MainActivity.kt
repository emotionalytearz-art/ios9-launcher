package com.example.ios9launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ios9launcher.ui.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var apps by remember { mutableStateOf<List<AppModel>>(emptyList()) }
            LaunchedEffect(Unit) { apps = loadApps(this@MainActivity) }

            androidx.compose.foundation.layout.Box(
                Modifier
                    .fillMaxSize()
                    // Градиент в духе дефолтных обоев iOS 9
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF0D1B4C), Color(0xFF3B2B6B), Color(0xFF7A3B8F))
                        )
                    )
                    .safeDrawingPadding()
            ) {
                HomeScreen(apps)
            }
        }
    }

    // Кнопка "назад" на лаунчере ничего не делает — как Home в iOS
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {}
}
