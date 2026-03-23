package com.example.streamflix.data.model

data class StreamCarouselData(
    val id: String?,
    val name: String?,
    val imageUrl: String?,
    val favorite: Boolean? = false,
    val color: String? = null,
) {
    companion object {
        val empty = StreamCarouselData("", "", "")
    }
}