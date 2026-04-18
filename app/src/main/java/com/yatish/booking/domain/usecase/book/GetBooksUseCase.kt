package com.yatish.booking.domain.usecase.book

import com.yatish.booking.domain.repository.book.BookRepository
import javax.inject.Inject

class GetBooksUseCase @Inject constructor(
    private val repository: BookRepository
) {
    suspend operator fun invoke(year: String, month: String) =
        repository.getBooks(year = year, month = month)
}
