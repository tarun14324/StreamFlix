package com.example.streamflix.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.streamflix.data.model.Movie
import com.example.streamflix.domain.usecase.GetVideoDataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeScreenViewModel (
    private val getVideoDataUseCase: GetVideoDataUseCase
): ViewModel(){

    private val _uiState = MutableStateFlow<Map<String, List<Movie>>>(emptyMap())
    val uiState: StateFlow<Map<String, List<Movie>>> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = getVideoDataUseCase()
        }
    }

}