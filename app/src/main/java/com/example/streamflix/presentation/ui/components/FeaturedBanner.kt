package com.example.streamflix.presentation.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.ui.theme.Dimens.size420


@Composable
fun FeaturedBanner(movie: Movie) {

    val scrollState = rememberLazyListState()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(size420)
    ) {

        AsyncImage(
            model = movie.bannerUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    translationY = scrollState.firstVisibleItemScrollOffset * 0.5f
                },
            contentScale = ContentScale.Crop
        )
    }
}