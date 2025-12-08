package com.example.examensito

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.examensito.presentation.theme.ExamensitoTheme
import com.example.examensito.presentation.navigation.AppNavigation
import com.example.examensito.di.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val appContainer = (application as HpApp).container
        val factory = ViewModelFactory(appContainer.characterRepository)
        
        setContent {
            ExamensitoTheme {
               AppNavigation(factory = factory)
            }
        }
    }
}