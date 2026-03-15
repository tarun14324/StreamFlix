package com.example.streamflix.di.modules

import com.example.streamflix.utils.ExoPlayerManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val playerModule = module {

    factory {
        ExoPlayerManager(androidContext())
    }
}