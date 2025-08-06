package com.example.diaaler_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.diaaler_app.screen.CallLogsScreen
import com.example.diaaler_app.screen.HomeScreen
import com.example.diaaler_app.screen.Navigation
import com.example.diaaler_app.ui.theme.Diaaler_AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Diaaler_AppTheme {
                val navController= rememberNavController()
                Navigation(navController)
            }
        }
    }
}

