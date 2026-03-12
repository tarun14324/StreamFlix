package com.example.streamflix.utils

import com.example.streamflix.presentation.model.Movie
import com.example.streamflix.presentation.model.Profile

object Demo {

    val profiles = listOf(
        Profile(1, "Alex", "https://i.pravatar.cc/300?img=1"),
        Profile(2, "Emma", "https://i.pravatar.cc/300?img=2"),
        Profile(3, "Kids", "https://i.pravatar.cc/300?img=3"),
        Profile(4, "Guest", "https://i.pravatar.cc/300?img=4")
    )

    val sampleMovies = listOf(
        Movie(
            id = 1,
            title = "Space Odyssey",
            posterUrl = "https://picsum.photos/300/450",
            bannerUrl = "https://picsum.photos/1200/600"
        ),
        Movie(
            id = 2,
            title = "Cyber City",
            posterUrl = "https://picsum.photos/301/450",
            bannerUrl = "https://picsum.photos/1201/600"
        ),
        Movie(
            id = 3,
            title = "Space Odyssey",
            posterUrl = "https://picsum.photos/300/450",
            bannerUrl = "https://picsum.photos/1200/600"
        ),
        Movie(
            id = 4,
            title = "Cyber City",
            posterUrl = "https://picsum.photos/301/450",
            bannerUrl = "https://picsum.photos/1201/600"
        )
    )

    val movies = mapOf(
        "Featured" to sampleMovies,
        "Trending" to sampleMovies,
        "Popular" to sampleMovies
    )
}