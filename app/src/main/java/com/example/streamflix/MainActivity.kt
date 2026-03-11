package com.example.streamflix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.screen.StreamFlixHomeScreen
import com.example.streamflix.video.presentation.ui.theme.StreamFlixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sampleMovies = listOf(
                Movie(
                    id = 1,
                    title = "Space Odyssey",
                    posterUrl = "https://picsum.photos/300/450",
                    bannerUrl = "https://picsum.photos/1200/600"
                ),
                Movie(
                    id = 2,
                    title = "Cyber City",
                    posterUrl = "https://picsum.photos/301/450",
                    bannerUrl = "https://picsum.photos/1201/600"
                ),
                Movie(
                    id = 3,
                    title = "Space Odyssey",
                    posterUrl = "https://picsum.photos/300/450",
                    bannerUrl = "https://picsum.photos/1200/600"
                ),
                Movie(
                    id = 4,
                    title = "Cyber City",
                    posterUrl = "https://picsum.photos/301/450",
                    bannerUrl = "https://picsum.photos/1201/600"
                )
            )

            val movies = mapOf(
                "Featured" to sampleMovies,
                "Trending" to sampleMovies,
                "Popular" to sampleMovies
            )

            StreamFlixTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StreamFlixHomeScreen(modifier = Modifier.padding(innerPadding),
                        moviesByCategory =movies){}
                }
            }
        }
    }
}

