package com.example.streamflix.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.streamflix.presentation.ui.screen.home.HomeScreen
import com.example.streamflix.presentation.ui.screen.profile.AddProfileScreen
import com.example.streamflix.presentation.ui.screen.profile.ProfileSelectionScreen
import com.example.streamflix.presentation.ui.screen.splash.SplashScreen
import com.example.streamflix.presentation.viewmodel.HomeScreenViewModel
import com.example.streamflix.utils.Demo.profiles
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavGraph(modifier: Modifier) {

        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route
        ) {

            // Splash
            composable(Screen.Splash.route) {

                SplashScreen {

                    navController.navigate(Screen.ProfileSelection.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }

                }
            }

            // Profile Selection
            composable(Screen.ProfileSelection.route) {

                ProfileSelectionScreen(
                    profiles = profiles,

                    onProfileSelected = {

                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.ProfileSelection.route) { inclusive = true }
                        }

                    },

                    onAddProfile = {
                        navController.navigate(Screen.AddProfile.route)
                    }
                )
            }

            // Add Profile Screen
            composable(Screen.AddProfile.route) {

                AddProfileScreen(
                    onBack = { navController.popBackStack() },
                    onProfileCreated = { name , url->
                        navController.popBackStack()
                    }
                )
            }

            // Home
            composable(Screen.Home.route) {
                val viewModel : HomeScreenViewModel = koinViewModel()
                val list = viewModel.uiState.collectAsStateWithLifecycle()
                HomeScreen(
                    modifier = modifier,
                    moviesByCategory = list.value,
                    onMovieClick = { movie ->
                        navController.navigate(
                            Screen.MovieDetails.createRoute(movie.id)
                        )
                    }
                )
            }

            // Movie Details
            composable(Screen.MovieDetails.route) { backStackEntry ->

                val movieId =
                    backStackEntry.arguments
                        ?.getString("movieId")
                        ?.toIntOrNull()

                movieId?.let {

                }
            }
        }
    }
