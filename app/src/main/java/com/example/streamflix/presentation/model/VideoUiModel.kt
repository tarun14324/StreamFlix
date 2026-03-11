package com.example.streamflix.video.presentation.model

/**
 * Represents the UI model for a single item in the Video feature.
 * This class is optimized for display in the Presentation Layer.
 */
data class VideoUiModel(
    val id: String,
    val title: String,
    val description: String
)