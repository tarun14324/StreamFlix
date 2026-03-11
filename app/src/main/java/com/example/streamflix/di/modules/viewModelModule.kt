package com.example.streamflix.di.modules

import com.example.streamflix.presentation.VideoViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin module that provides presentation layer dependencies (ViewModel) for the Video feature.
 */
val viewModelModule = module {
    viewModel { VideoViewModel(get()) }
}