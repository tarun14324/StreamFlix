package com.example.streamflix.domain.usecase

import com.example.streamflix.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class GetFavoriteMovieUseCase(
    private val repo: UserPreferencesRepository
) {
    operator fun invoke(): Flow<String?> = repo.favoriteMovieId
}