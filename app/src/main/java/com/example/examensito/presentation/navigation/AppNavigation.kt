package com.example.examensito.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examensito.presentation.ui.detail.CharacterDetailScreen
import com.example.examensito.presentation.ui.favorites.FavoritesScreen
import com.example.examensito.presentation.ui.list.CharacterListScreen
import com.example.examensito.presentation.ui.splash.SplashScreen
import com.example.examensito.di.ViewModelFactory

@Composable
fun AppNavigation(factory: ViewModelFactory) {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.List.route) {
            CharacterListScreen(navController = navController, factory = factory)
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(navController = navController, factory = factory)
        }
        composable(Screen.Detail.route) { backStackEntry ->
             val charId = backStackEntry.arguments?.getString("characterId")
             
            CharacterDetailScreen(
                navController = navController, 
                factory = factory,
                characterId = charId
            )
        }
    }
}
