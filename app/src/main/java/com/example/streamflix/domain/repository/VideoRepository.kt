package com.example.streamflix.domain.repository

import com.example.streamflix.data.model.Movie
import com.example.streamflix.presentation.model.VideoItem

interface VideoRepository {
    // suspend fun getVideoDetails(): VideoItem

    suspend fun getPopularMovies(): List<Movie>
    suspend fun getTopRatedMovies(): List<Movie>
}