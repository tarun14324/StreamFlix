package com.example.streamflix.presentation.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Represents the UI model for a single item in the Video feature.
 * This class is optimized for display in the Presentation Layer.
 */

@Parcelize
data class VideoItem(
    val id: Long,
    val url: String,
    val displayName: String,
    val duration: Long,
    val size: Long,
    val dateAdded: Long
) : Parcelable