package com.yatish.booking.di.network

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AQIRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ReverseGeocoderRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocationHttpClient
