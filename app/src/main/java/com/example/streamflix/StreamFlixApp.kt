package com.example.streamflix

import android.app.Application
import com.example.streamflix.di.modules.networkModule
import com.example.streamflix.di.modules.playerModule
import com.example.streamflix.di.modules.useCaseModule
import com.example.streamflix.di.modules.viewModelModule
import com.example.streamflix.di.modules.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class StreamFlixApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@StreamFlixApp)
            modules(appModules)
        }
    }

    private val appModules = listOf(
        networkModule,
        repositoryModule,
        useCaseModule,
        viewModelModule,
        playerModule
    )
}