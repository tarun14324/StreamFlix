package com.example.streamflix.presentation

/**
 * Defines the one-off events that the ViewModel can send to the UI.
 * These events are meant to be consumed only once (e.g., navigation, snackbar).
 */
sealed interface VideoEvent {
    // Example: data class NavigateToDetails(val screenId: String) : VideoEvent
}