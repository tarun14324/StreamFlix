package com.example.streamflix.video.presentation.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun VideoPlayerScreen(url: String) {

    val context = LocalContext.current

    val player = ExoPlayer.Builder(context).build()

    val mediaItem = MediaItem.fromUri(url)

    player.setMediaItem(mediaItem)
    player.prepare()
    player.play()

    AndroidView(
        factory = {
            PlayerView(context).apply {
                this.player = player
            }
        }
    )
}