package com.example.streamflix.presentation.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview
import com.example.streamflix.presentation.VideoAction
import com.example.streamflix.presentation.VideoEvent
import com.example.streamflix.presentation.VideoState
import com.example.streamflix.presentation.VideoViewModel

/**
 * Composable entry point for the Video feature.
 */
@Composable
fun VideoRoot(
    viewModel: VideoViewModel = koinViewModel(),
    onEvent: (VideoEvent) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            onEvent(event)
        }
    }

    VideoScreen(
        state = state,
        onAction = { viewModel.onAction(it) }
    )
}

/**
 * A stateless composable that draws the UI for the Video feature.
 */
@Composable
private fun VideoScreen(
    state: VideoState,
    onAction: (VideoAction) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
           // VideoPlayerScreen(state.items)
            Text(state.items.indices.toString())
        }
    }
}
@Preview(showBackground = true)
@Composable
private fun PreviewVideoScreen() {
    VideoScreen(
        state = _root_ide_package_.com.example.streamflix.presentation.VideoState(isLoading = false),
        onAction = {}
    )
}