package com.yatish.booking.di.network

import com.google.gson.GsonBuilder
import com.yatish.booking.data.remote.location.AqiService
import com.yatish.booking.data.remote.location.ReverseGeocodeService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    @LocationHttpClient
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    @AQIRetrofit
    fun provideAQIRetrofit(@LocationHttpClient okHttpClient: OkHttpClient): AqiService = Retrofit.Builder().apply {
        baseUrl("https://api.waqi.info/")
        client(okHttpClient)
        addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
    }.build().create(AqiService::class.java)

    @Provides
    @Singleton
    @ReverseGeocoderRetrofit
    fun provideReverseGeocoderRetrofit(@LocationHttpClient okHttpClient: OkHttpClient): ReverseGeocodeService = Retrofit.Builder().apply {
        baseUrl("https://api-bdc.net/data/")
        client(okHttpClient)
        addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
    }.build().create(ReverseGeocodeService::class.java)

}
