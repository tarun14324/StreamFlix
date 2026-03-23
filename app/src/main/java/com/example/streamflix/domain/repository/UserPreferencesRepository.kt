package com.example.streamflix.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val favoriteMovieId: Flow<String?>
    suspend fun setFavoriteMovie(id: String)
}