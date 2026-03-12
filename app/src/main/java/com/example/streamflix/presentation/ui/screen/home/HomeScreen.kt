package com.example.streamflix.presentation.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.components.FeaturedBanner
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

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        LazyColumn(
            state = listState
        ) {

            item {

                moviesByCategory["Featured"]?.getOrNull(2)?.let {

                    FeaturedBanner(
                        movie = it,
                        listState = listState,
                        onMovieClick = onMovieClick
                    )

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

            item {
                Spacer(modifier = Modifier.height(size80))
            }
        }

        // Overlay TopBar
        TopBar(
            onSearchClick = {},
            onProfileClick = {}
        )
    }
}


