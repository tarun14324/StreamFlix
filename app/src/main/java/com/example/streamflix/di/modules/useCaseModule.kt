package com.example.streamflix.di.modules

import com.example.streamflix.domain.usecase.GetVideoDataUseCase
import org.koin.dsl.module

/**
 * Koin module that provides domain layer dependencies (use cases) for the Video feature.
 */
val useCaseModule = module {
    factory { GetVideoDataUseCase(get()) }
}