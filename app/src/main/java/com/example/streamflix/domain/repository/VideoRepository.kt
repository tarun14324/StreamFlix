package com.example.streamflix.domain.repository

import com.example.streamflix.domain.model.Video

/**
 * Interface defining the contract for the Video feature's repository.
 */
interface VideoRepository {

    /**
     * Retrieves data for the Video feature.
     *
     * @return A Result object containing the Video domain model on success,
     * or an exception on failure.
     */
    suspend fun getVideoData(): Result<com.example.streamflix.domain.model.Video>
}