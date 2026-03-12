package com.example.streamflix.presentation.ui.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Home : Screen("home")
    object ProfileSelection : Screen("profile_selection")
    object AddProfile : Screen("add_profile")

    object MovieDetails : Screen("movieDetails/{movieId}") {
        fun createRoute(movieId: Int) = "movieDetails/$movieId"
    }
}