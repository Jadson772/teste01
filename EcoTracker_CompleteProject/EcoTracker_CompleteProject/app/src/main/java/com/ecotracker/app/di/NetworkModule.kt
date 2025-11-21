package com.ecotracker.app.di

import com.ecotracker.app.data.network.OpenAQService
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module @InstallIn(SingletonComponent::class) object NetworkModule {
    @Provides @Singleton fun provideMoshi(): Moshi = Moshi.Builder().build()
    @Provides @Singleton fun provideOkHttp(): OkHttpClient { val logger = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }; return OkHttpClient.Builder().addInterceptor(logger).build() }
    @Provides @Singleton fun provideRetrofit(moshi: Moshi, client: OkHttpClient): Retrofit = Retrofit.Builder().baseUrl("https://api.openaq.org/").addConverterFactory(MoshiConverterFactory.create(moshi)).client(client).build()
    @Provides @Singleton fun provideOpenAQService(retrofit: Retrofit): OpenAQService = retrofit.create(OpenAQService::class.java)
}
