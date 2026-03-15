package com.example.streamflix.utils

object ImageUtils {

    private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"

    fun getPosterUrl(path: String?): String {
        return "$IMAGE_BASE_URL$path"
    }
}