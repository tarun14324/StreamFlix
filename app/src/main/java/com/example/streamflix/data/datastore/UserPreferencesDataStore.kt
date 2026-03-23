package com.example.streamflix.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserPreferencesDataStore(
    private val dataStore: DataStore<Preferences>
) {

    val favoriteMovieIdFlow: Flow<String?> = dataStore.data
        .map { prefs ->
            prefs[UserPreferencesKeys.FAVORITE_MOVIE_ID]
        }

    suspend fun setFavoriteMovie(id: String) {
        dataStore.edit { prefs ->
            prefs[UserPreferencesKeys.FAVORITE_MOVIE_ID] = id
        }
    }
}