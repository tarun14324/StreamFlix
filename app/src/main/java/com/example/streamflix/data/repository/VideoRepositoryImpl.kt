package com.example.streamflix.data.repository

import com.example.streamflix.data.model.Movie
import com.example.streamflix.data.remote.ApiService
import com.example.streamflix.domain.repository.VideoRepository

class VideoRepositoryImpl(
    private val api: ApiService
) : VideoRepository {

//    override suspend fun getVideoDetails(): VideoItem {
//        val response = api.getPopularVideos()
//        return response.results
//        return VideoItem(
//            id = movieId.toLong(),
//            displayName = trailer.name,
//            duration= 0L,
//            size = response.results.size.toLong(),
//            dateAdded = 2L,
//            url = "https://www.youtube.com/watch?v=${trailer.key}"
//        )
//    }

    override suspend fun getPopularMovies(): List<Movie> {
        return api.getPopularVideos().movies
    }

    override suspend fun getTopRatedMovies(): List<Movie> {
        return api.getTopRatedMovies().movies
    }

}