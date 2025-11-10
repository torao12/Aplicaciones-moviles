package com.example.myapplicationexamen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplicationexamen.ViewModel.ThemeViewModel
import com.example.myapplicationexamen.Presentation.Views.DashboardScreen
import com.example.myapplicationexamen.Presentation.Views.FormScreen
import com.example.myapplicationexamen.ViewModel.ThemeViewModelFactory
import com.example.myapplicationexamen.Presentation.Views.ThemeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val themeViewModel: ThemeViewModel = viewModel(
                factory = ThemeViewModelFactory(this)
            )
            val isDark by themeViewModel.isDarkTheme.collectAsState()

            MaterialTheme(
                colorScheme = if (isDark) darkColorScheme() else lightColorScheme()
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(themeViewModel)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                onNavigateToTheme = { navController.navigate("theme") },
                onNavigateToForm = { navController.navigate("form") }
            )
        }
        composable("theme") {
            ThemeScreen(
                viewModel = themeViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable("form") {
            FormScreen(onBack = { navController.popBackStack() })
        }
    }
}