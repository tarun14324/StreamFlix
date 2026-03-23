package com.example.streamflix.data.repository

import com.example.streamflix.data.datastore.UserPreferencesDataStore
import com.example.streamflix.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class UserPreferencesRepositoryImpl(
    private val dataStore: UserPreferencesDataStore
) : UserPreferencesRepository {

    override val favoriteMovieId: Flow<String?> =
        dataStore.favoriteMovieIdFlow

    override suspend fun setFavoriteMovie(id: String) {
        dataStore.setFavoriteMovie(id)
    }
}