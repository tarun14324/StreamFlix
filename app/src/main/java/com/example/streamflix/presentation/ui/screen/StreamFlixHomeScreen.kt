package com.example.streamflix.presentation.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.components.FeaturedBanner
import com.example.streamflix.presentation.ui.components.MovieRow
import com.example.streamflix.presentation.ui.components.TopBar

@Composable
fun StreamFlixHomeScreen(
    modifier: Modifier,
    moviesByCategory: Map<String, List<Movie>>,
    onMovieClick: (Movie) -> Unit
) {

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        item { TopBar() }
        item {
            moviesByCategory["Featured"]?.firstOrNull()?.let {
                FeaturedBanner(movie = it)
            }
        }

        moviesByCategory.forEach { (category, movies) ->

            if (category != "Featured") {
                item {
                    MovieRow(
                        title = category,
                        movies = movies,
                        onMovieClick = onMovieClick
                    )
                }
            }
        }
    }
}


