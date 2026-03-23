package com.example.streamflix.utils

import com.example.streamflix.data.model.Movie
import com.example.streamflix.data.model.StreamCarouselData
import com.example.streamflix.presentation.model.Profile
import com.example.streamflix.utils.ImageUtils.getPosterUrl

object Demo {

    val profiles = listOf(
        Profile(1, "Alex", "https://i.pravatar.cc/300?img=1"),
        Profile(2, "Emma", "https://i.pravatar.cc/300?img=2"),
        Profile(3, "Kids", "https://i.pravatar.cc/300?img=3"),
        Profile(4, "Guest", "https://i.pravatar.cc/300?img=4")
    )

    fun Movie.toCarouselData(isFavorite: Boolean = false): StreamCarouselData {
        return StreamCarouselData(
            id = this.id.toString(),
            name = this.title,
            imageUrl = getPosterUrl(this.posterPath),
            favorite = isFavorite
        )
    }
}