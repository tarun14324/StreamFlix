package com.example.streamflix.di.modules

import com.example.streamflix.data.remote.ApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import kotlin.jvm.java
import retrofit2.converter.gson.GsonConverterFactory


val networkModule = module {

    single {

        val interceptor = HttpLoggingInterceptor()
        val apiInterceptor = ApiKeyInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY

        OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .addInterceptor(apiInterceptor)
            .build()
    }

    single {

        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<ApiService> {
        get<Retrofit>().create(ApiService::class.java)
    }
}