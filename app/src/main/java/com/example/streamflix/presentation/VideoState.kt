package com.example.streamflix.presentation

import com.example.streamflix.video.presentation.model.VideoUiModel

/**
 * Represents the state of the Video screen.
 *
 * @property isLoading True if data is currently being loaded.
 * @property items The list of UI models to be displayed.
 */
data class VideoState(
    val isLoading: Boolean = false,
    val items: List<VideoUiModel> = emptyList()
)