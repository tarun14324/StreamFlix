package com.example.streamflix.presentation.ui.screen.video

import android.content.Context
import android.media.AudioManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cast
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PictureInPicture
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.streamflix.presentation.viewmodel.VideoPlayerUiState
import com.example.streamflix.presentation.viewmodel.VideoPlayerViewModel
import com.example.streamflix.presentation.model.VideoItem
import com.example.streamflix.presentation.ui.theme.Dimens.size12
import com.example.streamflix.presentation.ui.theme.Dimens.size16
import com.example.streamflix.presentation.ui.theme.Dimens.size24
import com.example.streamflix.presentation.ui.theme.Dimens.size32
import com.example.streamflix.presentation.ui.theme.Dimens.size50
import com.example.streamflix.presentation.ui.theme.Dimens.size8
import com.example.streamflix.utils.ExoPlayerManager
import com.example.streamflix.utils.enterPipMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun VideoPlayerScreen(
    videoItem: VideoItem,
    playerManager: ExoPlayerManager,
    exoPlayer: ExoPlayer,
    activity: ComponentActivity,
    onPlayerViewCreated: (PlayerView) -> Unit,
    onBackClick: () -> Unit,
    onFullscreenToggle: (Boolean) -> Unit
) {
    // Get video title from videoItem
    val videoTitle = videoItem.displayName
    val viewModel: VideoPlayerViewModel = koinViewModel()
    val uiState by viewModel.uiState.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                viewModel.updatePlaying(isPlaying)
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_BUFFERING -> viewModel.updateLoading(true)
                    Player.STATE_READY -> {
                        viewModel.updateLoading(false)
                        viewModel.updatePosition(exoPlayer.currentPosition, exoPlayer.duration)
                    }
                    Player.STATE_ENDED -> {
                        viewModel.updatePlaying(false)
                        viewModel.updateLoading(false)
                    }
                    Player.STATE_IDLE -> viewModel.updateLoading(false)
                }
            }

            override fun onPlayerError(error: PlaybackException) {
                viewModel.updateError(error.message ?: "Playback error")
                viewModel.updateLoading(false)
            }
        }

        exoPlayer.addListener(listener)

        // Update position periodically (only when not dragging)
        while (true) {
            delay(100)
            val currentState = viewModel.uiState.value
            if (!currentState.isDragging) {
                // Update position for both playing and paused videos
                viewModel.updatePosition(exoPlayer.currentPosition, exoPlayer.duration)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = {
                        viewModel.showControls()
                        coroutineScope.launch {
                            delay(3000)
                            viewModel.hideControls()
                        }
                    }
                )
            }
    ) {
        // ExoPlayer View
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = false
                    onPlayerViewCreated(this)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Loading indicator
        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Error message
        uiState.error?.let { error ->
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(size16),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Controls overlay
        if (uiState.showControls) {
            LaunchedEffect(uiState.showControls) {
                delay(3000)
                viewModel.hideControls()
            }

            VideoPlayerControls(
                uiState = uiState,
                viewModel = viewModel,
                playerManager = playerManager,
                exoPlayer = exoPlayer,
                videoTitle = videoTitle,
                activity = activity,
                onBackClick = onBackClick,
                onFullscreenToggle = onFullscreenToggle,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun VideoPlayerControls(
    uiState: VideoPlayerUiState,
    viewModel: VideoPlayerViewModel,
    playerManager: ExoPlayerManager,
    exoPlayer: ExoPlayer,
    videoTitle: String,
    activity: ComponentActivity,
    onBackClick: () -> Unit,
    onFullscreenToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    var showSpeedDialog by remember { mutableStateOf(false) }
    var showVolumeDialog by remember { mutableStateOf(false) }
    var showCastDialog by remember { mutableStateOf(false) }

    // AudioManager for volume control
    val audioManager = remember {
        context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    }

    Box(
        modifier = modifier
            .background(Color.Black.copy(alpha = 0.7f))
    ) {
        // Top bar with back button, title, cast, and profile
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = size16, vertical = size12),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            // Title in center
            Text(
                text = videoTitle,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            // Cast and Profile icons
            Row {
                IconButton(onClick = {
                    showCastDialog = true
                }) {
                    Icon(
                        imageVector = Icons.Default.Cast,
                        contentDescription = "Cast",
                        tint = Color.White
                    )
                }
                IconButton(onClick = {
                    Toast.makeText(context, "Profile settings", Toast.LENGTH_SHORT).show()
                }) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        tint = Color.White
                    )
                }
            }
        }

        // Bottom controls - Netflix style layout
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = size16, vertical = size24)
        ) {
            // Upper controls row: Picture-in-picture, Speed, Speaker
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Picture-in-picture icon (left)
                IconButton(onClick = {
                    activity.enterPipMode()
                }) {
                    Icon(
                        imageVector = Icons.Default.PictureInPicture,
                        contentDescription = "Picture in Picture",
                        tint = Color.White
                    )
                }

                // Speed indicator (center)
                TextButton(
                    onClick = { showSpeedDialog = true },
                    modifier = Modifier.padding(horizontal = size8)
                ) {
                    Text(
                        text = "${uiState.playbackSpeed.toInt()}x",
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                // Speaker icon (right) - shows mute/unmute and volume control
                IconButton(onClick = {
                    showVolumeDialog = true
                }) {
                    Icon(
                        imageVector = if (uiState.isMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Volume",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(size12))

            // Progress bar with red color (Netflix style)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Show seek position while dragging, otherwise show current position
                val displayPosition = if (uiState.isDragging) uiState.seekPosition else uiState.currentPosition
                // Slider value should follow drag position, otherwise use current position
                val sliderValue = if (uiState.isDragging) uiState.seekPosition.toFloat() else uiState.currentPosition.toFloat()

                Text(
                    text = formatTime(displayPosition),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.width(size50)
                )

                Slider(
                    value = sliderValue,
                    onValueChange = { newValue ->
                        // Update seek position while dragging (don't seek yet)
                        val seekPos = newValue.toLong().coerceIn(0L, uiState.duration)
                        if (!uiState.isDragging) {
                            // Initialize dragging state
                            viewModel.setDragging(true)
                            viewModel.setSeekPosition(seekPos)
                        } else {
                            // Update seek position while dragging
                            viewModel.setSeekPosition(seekPos)
                        }
                    },
                    onValueChangeFinished = {
                        // Seek to the final position when user releases
                        val finalPosition = uiState.seekPosition
                        viewModel.setDragging(false)
                        playerManager.seekTo(finalPosition)
                        viewModel.updatePosition(finalPosition, uiState.duration)
                    },
                    valueRange = 0f..uiState.duration.toFloat().coerceAtLeast(1f),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = size8),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFE50914), // Red thumb (Netflix red)
                        activeTrackColor = Color(0xFFE50914), // Red progress bar
                        inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                    )
                )

                Text(
                    text = formatTime(uiState.duration),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.width(size50)
                )
            }

            Spacer(modifier = Modifier.height(size16))

            // Lower controls row: Shuffle, Previous, Pause, Next, Loop
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Shuffle (left)
                IconButton(onClick = {
                    viewModel.toggleShuffle()
                    Toast.makeText(context,
                        if (uiState.isShuffleEnabled) "Shuffle off" else "Shuffle on",
                        Toast.LENGTH_SHORT
                    ).show()
                }) {
                    Icon(
                        imageVector = Icons.Default.Shuffle,
                        contentDescription = "Shuffle",
                        tint = if (uiState.isShuffleEnabled) Color(0xFFE50914) else Color.White
                    )
                }

                // Previous/Previous track
                IconButton(
                    onClick = {
                        playerManager.seekBackward(10_000L)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.SkipPrevious,
                        contentDescription = "Previous",
                        tint = Color.White
                    )
                }

                // Play/Pause (center)
                IconButton(
                    onClick = {
                        if (uiState.isPlaying) {
                            playerManager.pause()
                        } else {
                            playerManager.play()
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (uiState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (uiState.isPlaying) "Pause" else "Play",
                        tint = Color.White,
                        modifier = Modifier.size(size32)
                    )
                }

                // Next/Next track
                IconButton(
                    onClick = {
                        playerManager.seekForward(10_000L)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.SkipNext,
                        contentDescription = "Next",
                        tint = Color.White
                    )
                }

                // Loop/Repeat (right)
                IconButton(onClick = {
                    viewModel.toggleRepeat()
                    val newRepeatMode = (uiState.repeatMode + 1) % 3
                    val repeatText = when (newRepeatMode) {
                        0 -> "Repeat off"
                        1 -> "Repeat one"
                        else -> "Repeat all"
                    }
                    Toast.makeText(context, repeatText, Toast.LENGTH_SHORT).show()
                }) {
                    Icon(
                        imageVector = Icons.Default.Repeat,
                        contentDescription = "Repeat",
                        tint = if (uiState.repeatMode == 0) Color(0xFFE50914) else Color.White
                    )
                }
            }
        }
    }

    // Speed selection dialog
    if (showSpeedDialog) {
        SpeedSelectionDialog(
            currentSpeed = uiState.playbackSpeed,
            onSpeedSelected = { speed ->
                playerManager.setPlaybackSpeed(speed)
                viewModel.updatePlaybackSpeed(speed)
                showSpeedDialog = false
            },
            onDismiss = { showSpeedDialog = false }
        )
    }

    // Volume control dialog
    if (showVolumeDialog) {
        VolumeControlDialog(
            currentVolume = uiState.volume,
            isMuted = uiState.isMuted,
            audioManager = audioManager,
            onVolumeChange = { volume ->
                setDeviceVolume(audioManager, volume)
                viewModel.setVolume(volume)
            },
            onMuteToggle = {
                toggleDeviceMute(audioManager, viewModel)
            },
            onDismiss = { showVolumeDialog = false }
        )
    }

    // Cast dialog
    if (showCastDialog) {
        CastDialog(
            onDismiss = { showCastDialog = false },
            onCastSelected = { deviceName ->
                Toast.makeText(context, "Casting to $deviceName", Toast.LENGTH_SHORT).show()
                showCastDialog = false
            }
        )
    }
}


// Helper function to set device volume
private fun setDeviceVolume(audioManager: AudioManager, volume: Int) {
    val maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    val volumeLevel = (maxVolume * volume / 100).coerceIn(0, maxVolume)
    audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, volumeLevel, 0)
}

// Helper function to toggle mute
private fun toggleDeviceMute(audioManager: AudioManager, viewModel: VideoPlayerViewModel) {
    viewModel.toggleMute()
    if (viewModel.uiState.value.isMuted) {
        audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 0, 0)
    } else {
        val maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val volume = viewModel.uiState.value.volume
        val volumeLevel = (maxVolume * volume / 100).coerceIn(0, maxVolume)
        audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, volumeLevel, 0)
    }
}

@Composable
fun SpeedSelectionDialog(
    currentSpeed: Float,
    onSpeedSelected: (Float) -> Unit,
    onDismiss: () -> Unit
) {
    val speeds = listOf(0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 1.75f, 2.0f)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Playback Speed") },
        text = {
            Column {
                speeds.forEach { speed ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSpeedSelected(speed) }
                            .padding(vertical = size12),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = currentSpeed == speed,
                            onClick = { onSpeedSelected(speed) }
                        )
                        Spacer(modifier = Modifier.width(size8))
                        Text("${speed}x")
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun VolumeControlDialog(
    currentVolume: Int,
    isMuted: Boolean,
    audioManager: AudioManager,
    onVolumeChange: (Int) -> Unit,
    onMuteToggle: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Volume Control") },
        text = {
            Column(
                modifier = Modifier.padding(vertical = size8)
            ) {
                // Mute toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onMuteToggle() }
                        .padding(vertical = size12),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isMuted) Icons.Default.VolumeOff else Icons.Default.VolumeUp,
                        contentDescription = "Mute",
                        modifier = Modifier.size(size24)
                    )
                    Spacer(modifier = Modifier.width(size12))
                    Text(if (isMuted) "Unmute" else "Mute")
                }

                Spacer(modifier = Modifier.height(size16))

                // Volume slider
                Text("Volume: $currentVolume%")
                Slider(
                    value = currentVolume.toFloat(),
                    onValueChange = { onVolumeChange(it.toInt()) },
                    valueRange = 0f..100f,
                    enabled = !isMuted,
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.primary,
                        activeTrackColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun CastDialog(
    onDismiss: () -> Unit,
    onCastSelected: (String) -> Unit
) {
    // Simulated cast devices list
    val castDevices = listOf(
        "Living Room TV",
        "Bedroom Chromecast",
        "Kitchen Display"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Cast to Device") },
        text = {
            Column {
                if (castDevices.isEmpty()) {
                    Text("No devices found")
                } else {
                    castDevices.forEach { device ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onCastSelected(device) }
                                .padding(vertical = size12),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Cast,
                                contentDescription = "Cast",
                                modifier = Modifier.size(size24)
                            )
                            Spacer(modifier = Modifier.width(size12))
                            Text(device)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

fun formatTime(milliseconds: Long): String {
    val totalSeconds = milliseconds / 1000
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60

    return when {
        hours > 0 -> String.format("%d:%02d:%02d", hours, minutes, seconds)
        else -> String.format("%d:%02d", minutes, seconds)
    }
}