package com.example.streamflix.utils
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun StreamAsyncImage(
    imageUrl: String,
    withCrossFade: Boolean,
    crossFadeDuration: Int = 100,
    modifier: Modifier,
    contentScale: ContentScale,
    alignment: Alignment = Alignment.TopCenter,
    placeholder: Int? = null,
    error: Int? = null,
    colorFilter: ColorFilter? = null,
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current).apply {
            data(imageUrl)
            if (placeholder != null) {
                placeholder(placeholder)
            }
            if (error != null) {
                error(error)
            }
            if (withCrossFade) {
                crossfade(true)
                crossfade(crossFadeDuration)
            }
        }.build(),
        contentDescription = "",
        modifier = modifier,
        contentScale = contentScale,
        alignment = alignment,
        colorFilter = colorFilter
    )
}

@Composable
fun DaznAsyncImage(
    imageUrl: String,
    withCrossFade: Boolean,
    crossFadeDuration: Int = 100,
    modifier: Modifier,
    contentScale: ContentScale,
    alignment: Alignment = Alignment.TopCenter,
    placeholder: Painter,
    error: Painter,
    colorFilter: ColorFilter? = null,
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current).apply {
            data(imageUrl)
            if (withCrossFade) {
                crossfade(true)
                crossfade(crossFadeDuration)
            }
        }.build(),
        contentDescription = "",
        modifier = modifier,
        contentScale = contentScale,
        alignment = alignment,
        colorFilter = colorFilter,
        placeholder = placeholder,
        error = error
    )
}