package com.yatish.booking.di.network

import com.google.gson.GsonBuilder
import com.yatish.booking.data.remote.location.AqiService
import com.yatish.booking.data.remote.location.ReverseGeocodeService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    @AQIRetrofit
    fun provideAQIRetrofit(): AqiService = Retrofit.Builder().apply {
        baseUrl("https://api.waqi.info/")
        addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
    }.build().create(AqiService::class.java)

    @Provides
    @Singleton
    @ReverseGeocoderRetrofit
    fun provideReverseGeocoderRetrofit(): ReverseGeocodeService = Retrofit.Builder().apply {
        baseUrl("https://api-bdc.net/data/")
        addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
    }.build().create(ReverseGeocodeService::class.java)

}
