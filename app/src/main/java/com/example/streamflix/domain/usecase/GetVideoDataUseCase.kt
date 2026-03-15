package com.example.streamflix.domain.usecase

import com.example.streamflix.data.model.Movie
import com.example.streamflix.domain.repository.VideoRepository
import com.example.streamflix.presentation.model.VideoItem

class GetVideoDataUseCase(
    private val repository: VideoRepository
) {
    suspend operator fun invoke():  Map<String, List<Movie>>  {
        val topRatedMovies = repository.getTopRatedMovies()
        val popularMovies = repository.getPopularMovies()

        return mapOf(
            "Featured" to popularMovies,
            "Top Rated" to topRatedMovies.reversed(),
            "Trending" to topRatedMovies,
            "Popular" to popularMovies
        )
    }

}