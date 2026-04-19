package com.yatish.booking.data.remote.book

import com.yatish.booking.data.remote.book.dto.BookRequest
import com.yatish.booking.data.remote.book.dto.BookResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface BookService {

    @POST("/book")
    suspend fun bookRide(@Body request: BookRequest): BookResponseDto

    @GET("/history")
    suspend fun getBooks(
        @Query("year") year: String,
        @Query("month") month: String,
    ): List<BookResponseDto>
}
