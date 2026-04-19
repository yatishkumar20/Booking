package com.yatish.booking.domain.repository.book

import com.yatish.booking.domain.model.book.Book
import com.yatish.booking.domain.model.book.BookHistory
import com.yatish.booking.domain.model.book.BookParams

interface BookRepository {
    suspend fun bookRide(bookParams: BookParams): Result<Book>
    suspend fun getBooks(year: String, month: String): Result<BookHistory>
}
