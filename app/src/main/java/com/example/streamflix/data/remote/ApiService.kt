package com.example.streamflix.data.remote

import com.example.streamflix.data.model.MoviesResponse
import retrofit2.http.GET

interface ApiService {

    //    @GET("movie/{movie_id}/videos")
//    suspend fun getMovieVideos(
//        @Path("movie_id") movieId: String,
//        @Query("api_key") apiKey: String
//    ): VideoResponse
    @GET("movie/popular")
    suspend fun getPopularVideos(): MoviesResponse

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(): MoviesResponse
}