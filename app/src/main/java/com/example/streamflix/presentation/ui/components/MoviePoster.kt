package com.example.streamflix.presentation.ui.components

import android.content.Intent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import com.example.streamflix.data.model.Movie
import com.example.streamflix.presentation.VideoPlayerActivity
import com.example.streamflix.presentation.model.VideoItem
import com.example.streamflix.presentation.ui.theme.Dimens.size12
import com.example.streamflix.presentation.ui.theme.Dimens.size140
import com.example.streamflix.presentation.ui.theme.Dimens.size210
import com.example.streamflix.presentation.ui.theme.Dimens.size8
import com.example.streamflix.utils.ImageUtils.getPosterUrl

@Composable
fun MoviePoster(
    movie: Movie,
    onMovieClick: (Movie) -> Unit
) {

    var pressed by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val scale by animateFloatAsState(
        targetValue = if (pressed) 1.08f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy
        ),
        label = ""
    )

    Card(
        modifier = Modifier
            .padding(end = size12)
            .width(size140)
            .height(size210)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(size8)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        pressed = true
                        tryAwaitRelease()
                        pressed = false
                    }
                )
            },
        shape = RoundedCornerShape(size12)
    ) {

        AsyncImage(
            model = getPosterUrl(movie.posterPath),
            contentDescription = movie.title,
            modifier = Modifier.fillMaxSize().clickable{
                val intent = Intent(context, VideoPlayerActivity::class.java)
                intent.putExtra("video", VideoItem(
                    id = movie.id.toLong(),
                    url = "",
                    displayName = movie.title,
                    duration = 1200L,
                    size = 12,
                    dateAdded = 12L
                ))
                context.startActivity(intent)
            },
            contentScale = ContentScale.Crop
        )
    }
}