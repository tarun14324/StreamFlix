package com.example.streamflix.data.repository


import com.example.streamflix.domain.repository.VideoRepository


/**
 * Concrete implementation of the repository for the Video feature.
 */
class DefaultVideoRepository  constructor() :
    VideoRepository {

    override suspend fun getVideoData(): Result<com.example.streamflix.domain.model.Video> {
        return try {
            val domainModel = _root_ide_package_.com.example.streamflix.domain.model.Video(
                id = "1",
                data = "Sample data from repository"
            )
            Result.success(domainModel)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}