package com.madrid.dexpro.di

import android.content.Context
import coil3.ImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.network.NetworkFetcher
import coil3.request.crossfade
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ImageLoaderModule {

    @Provides @Singleton
    fun provideImageLoader(
        @ApplicationContext context: Context,
        okHttp: OkHttpClient
    ): ImageLoader {
        // Desambiguación con parámetro nombrado + tipado (opcional)
        val fetcherFactory: NetworkFetcher.Factory =
            OkHttpNetworkFetcherFactory(callFactory = { okHttp })

        return ImageLoader.Builder(context)
            .components { add(fetcherFactory) }
            .crossfade(true)
            .build()
    }
}

