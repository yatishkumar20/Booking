package com.yatish.booking.di.book

import android.content.Context
import com.google.gson.GsonBuilder
import com.yatish.booking.BuildConfig
import com.yatish.booking.data.remote.book.BookService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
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
    fun provideOkHttpClient(
        @ApplicationContext context: Context
    ): OkHttpClient {
        val builder = OkHttpClient.Builder()
        if (BuildConfig.USE_STUBS) {
            builder.addInterceptor(StubInterceptor(context))
        }

        return builder.build()
    }

    @Provides
    @Singleton
    fun provideBookRetrofit(
        okHttpClient: OkHttpClient
    ): BookService = Retrofit.Builder().apply {
        baseUrl("https://example.com")
        client(okHttpClient)
        addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
    }.build().create(BookService::class.java)

}
