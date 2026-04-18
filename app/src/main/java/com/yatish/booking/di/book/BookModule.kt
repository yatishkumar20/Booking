package com.yatish.booking.di.book

import com.yatish.booking.data.repository.book.BookRepositoryImpl
import com.yatish.booking.domain.repository.book.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class BookModule {

    @Binds
    @Singleton
    abstract fun bindLocationRepository(
        bookRepositoryImpl: BookRepositoryImpl
    ): BookRepository
}
