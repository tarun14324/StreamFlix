package com.example.streamflix.utils

import android.content.Context
import android.net.Uri
import androidx.annotation.OptIn
import androidx.core.net.toUri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultDataSourceFactory
import androidx.media3.datasource.okhttp.OkHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import okhttp3.OkHttpClient

class ExoPlayerManager(
    private val context: Context
) {
    private var player: ExoPlayer? = null
    private var currentUri: String? = null

    @OptIn(UnstableApi::class)
    fun initializePlayer(): ExoPlayer {
        if (player == null) {
            val okHttpClient = OkHttpClient()
            val dataSourceFactory = DefaultDataSourceFactory(
                context,
                OkHttpDataSource.Factory(okHttpClient)
            )

            player = ExoPlayer.Builder(context)
                .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
                .build()
                .apply {
                    repeatMode = Player.REPEAT_MODE_OFF
                    playWhenReady = false
                }
        }
        return player!!
    }

    fun loadVideo(url: String) {
        if (currentUri == url) return
        currentUri = url

        player?.apply {
            setMediaItem(MediaItem.fromUri(url.toUri()))
            prepare()
        }
    }

    fun play() = player?.play()
    fun pause() = player?.pause()
    fun seekTo(position: Long) = player?.seekTo(position)

    fun seekForward(deltaMs: Long = 10_000L) {
        player?.let {
            val newPos = (it.currentPosition + deltaMs).coerceAtMost(it.duration)
            it.seekTo(newPos)
        }
    }

    fun seekBackward(deltaMs: Long = 10_000L) {
        player?.let {
            val newPos = (it.currentPosition - deltaMs).coerceAtLeast(0)
            it.seekTo(newPos)
        }
    }

    fun setPlaybackSpeed(speed: Float) {
        player?.let {
            it.playbackParameters = it.playbackParameters.withSpeed(speed)
        }
    }

    fun release() {
        player?.release()
        player = null
        currentUri = null
    }
}