package com.example.streamflix.data.datastore

import androidx.datastore.preferences.core.stringPreferencesKey
object UserPreferencesKeys {
    val FAVORITE_MOVIE_ID = stringPreferencesKey("favorite_movie_id")
}