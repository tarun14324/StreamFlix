package com.example.streamflix.presentation.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.streamflix.data.model.Movie
import com.example.streamflix.presentation.ui.components.MovieRow
import com.example.streamflix.presentation.ui.components.TopBar
import com.example.streamflix.presentation.ui.theme.Dimens.size80

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    moviesByCategory: Map<String, List<Movie>>,
    onMovieClick: (Movie) -> Unit
) {

    val listState = rememberLazyListState()

    val bannerMovies = moviesByCategory["Featured"] ?: emptyList()

    val topPadding = if (bannerMovies.isEmpty()) size80 else 0.dp

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(top = topPadding)
        ) {
            item {
                FeaturedBannerCarousel(
                    movies = bannerMovies,
                    onMovieClick = {}
                )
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

            item {
                Spacer(modifier = Modifier.height(size80))
            }
        }
        TopBar(
            onSearchClick = {},
            onProfileClick = {}
        )
    }
}