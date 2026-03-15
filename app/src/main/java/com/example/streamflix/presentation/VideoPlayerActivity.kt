package com.example.streamflix.presentation

import android.content.pm.ActivityInfo
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.streamflix.presentation.model.VideoItem
import com.example.streamflix.presentation.ui.screen.video.VideoPlayerScreen
import com.example.streamflix.utils.ExoPlayerManager
import com.example.streamflix.video.presentation.ui.theme.StreamFlixTheme
import org.koin.android.ext.android.inject

class VideoPlayerActivity : ComponentActivity() {
    private val playerManager: ExoPlayerManager by inject()
    private var playerView: PlayerView? = null
    private var exoPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val videoItem = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("video", VideoItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("video")
        }

        if (videoItem == null) {
            finish()
            return
        }

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        exoPlayer = playerManager.initializePlayer()
        playerManager.loadVideo(videoItem.url)

        setContent {
            StreamFlixTheme() {
                VideoPlayerScreen(
                    videoItem = videoItem,
                    playerManager = playerManager,
                    exoPlayer = exoPlayer!!,
                    activity = this@VideoPlayerActivity,
                    onPlayerViewCreated = { view -> playerView = view },
                    onBackClick = { finish() },
                    onFullscreenToggle = { isFullscreen ->
                        if (isFullscreen) {
                            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                            hideSystemUI()
                        } else {
                            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                            showSystemUI()
                        }
                    }
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        playerView?.onResume()
    }

    override fun onResume() {
        super.onResume()
        playerManager.play()
    }

    override fun onPause() {
        super.onPause()
        playerManager.pause()
    }

    override fun onStop() {
        super.onStop()
        playerView?.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        playerManager.release()
        exoPlayer = null
        playerView = null
    }

    private fun hideSystemUI() {
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                )
    }

    private fun showSystemUI() {
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
    }
}


