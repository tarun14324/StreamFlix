package com.example.streamflix.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.theme.Dimens.size16
import com.example.streamflix.presentation.ui.theme.Dimens.textSize18

@Composable
fun MovieRow(
    title: String,
    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit
) {

    AnimatedVisibility(
        visible = true,
        enter = fadeIn(animationSpec = tween(600)) + slideInVertically()
    ) {

        Column {

            Text(
                text = title,
                color = Color.White,
                fontSize = textSize18,
                modifier = Modifier.padding(start = size16, top = size16)
            )

            LazyRow(contentPadding = PaddingValues(size16)) {

                items(movies, key = { it.id }) {
                    MoviePoster(it, onMovieClick)
                }
            }
        }
    }
}