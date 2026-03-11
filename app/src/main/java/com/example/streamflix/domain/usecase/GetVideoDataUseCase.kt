package com.example.streamflix.domain.usecase

import com.example.streamflix.domain.model.Video
import com.example.streamflix.domain.repository.VideoRepository


/**
 * Use case that encapsulates the business logic for fetching the Video feature data.
 */
class GetVideoDataUseCase  constructor(
    private val repository: VideoRepository
) {

    /**
     * Executes the use case.
     */
    suspend operator fun invoke(): Result<Video> {
        return repository.getVideoData()
    }
}