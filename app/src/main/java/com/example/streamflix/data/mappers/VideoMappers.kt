package com.example.streamflix.data.mappers

import com.example.streamflix.data.model.VideoDto
import com.example.streamflix.domain.model.Video

/**
 * Maps a VideoDto (Data Layer) object to a Video (Domain Layer) object.
 *
 * @return The mapped Video object.
 */
fun com.example.streamflix.data.model.VideoDto.toDomain(): com.example.streamflix.domain.model.Video {
    return _root_ide_package_.com.example.streamflix.domain.model.Video(
        id = this.uniqueId,
        data = this.payload ?: "Data not available"
    )
}