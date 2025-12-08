package com.example.examensito.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object List : Screen("list")
    object Favorites : Screen("favorites")
    object Detail : Screen("detail/{characterId}") {
        fun createRoute(characterId: String) = "detail/$characterId"
    }
}
