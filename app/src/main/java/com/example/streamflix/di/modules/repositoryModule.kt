package com.example.streamflix.di.modules

import com.example.streamflix.data.repository.VideoRepositoryImpl
import com.example.streamflix.domain.repository.VideoRepository
import org.koin.dsl.module

/**
 * Koin module that provides data layer dependencies for the Video feature.
 */
val repositoryModule = module {

    factory<VideoRepository> { VideoRepositoryImpl(get()) }
}