package com.example.streamflix.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope


import com.example.streamflix.domain.usecase.GetVideoDataUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * Manages the business logic and state for the Video feature.
 */

class VideoViewModel  constructor(
    private val getVideoDataUseCase: com.example.streamflix.domain.usecase.GetVideoDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(_root_ide_package_.com.example.streamflix.presentation.VideoState())
    val state = _state.asStateFlow()

    private val _event = MutableSharedFlow<com.example.streamflix.presentation.VideoEvent>()
    val event = _event.asSharedFlow()

    init {
        loadInitialData()
    }

    fun onAction(action: VideoAction) {
        when (action) {
            else -> {
            }
        }
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            getVideoDataUseCase()
                .onSuccess {
                }
                .onFailure {
                }

            _state.update { it.copy(isLoading = false) }
        }
    }
}