package com.yatish.booking.data.repository.book

import com.yatish.booking.data.remote.book.BookService
import com.yatish.booking.data.remote.book.dto.toBook
import com.yatish.booking.data.remote.book.dto.toBookHistory
import com.yatish.booking.data.remote.book.dto.toBookRequest
import com.yatish.booking.domain.model.book.Book
import com.yatish.booking.domain.model.book.BookHistory
import com.yatish.booking.domain.model.book.BookParams
import com.yatish.booking.domain.repository.book.BookRepository
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    private val bookService: BookService,
) : BookRepository {
    override suspend fun bookRide(bookParams: BookParams): Result<Book> {
        return try {
            val result =  bookService.bookRide(bookParams.toBookRequest()).toBook()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBooks(
        year: String,
        month: String
    ): Result<BookHistory> {
        return try {
            val result =  bookService.getBooks(year = year, month = month).toBookHistory()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
