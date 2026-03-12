package com.example.streamflix.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import coil.compose.AsyncImage
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize28
import com.example.streamflix.presentation.ui.theme.Dimens.size12
import com.example.streamflix.presentation.ui.theme.Dimens.size20
import com.example.streamflix.presentation.ui.theme.Dimens.size420


@Composable
fun FeaturedBanner(
    movie: Movie,
    listState: LazyListState,
    onMovieClick: (Movie) -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(size420)
            .clickable { onMovieClick(movie) }
    ) {

        AsyncImage(
            model = movie.bannerUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    translationY =
                        listState.firstVisibleItemScrollOffset * 0.4f
                },
            contentScale = ContentScale.Crop
        )

        // Cinematic gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.6f),
                            Color.Black
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(size20)
        ) {

            Text(
                text = movie.title,
                color = Color.White,
                fontSize = fontSize28,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(size12))

            Button(
                onClick = { onMovieClick(movie) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                )
            ) {

                Icon(Icons.Default.PlayArrow, null)

                Text(
                    text = "Play",
                    color = Color.Black
                )
            }
        }
    }
}