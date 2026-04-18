package com.yatish.booking.domain.usecase.book

import com.yatish.booking.domain.model.book.BookParams
import com.yatish.booking.domain.repository.book.BookRepository
import javax.inject.Inject

class BookUseCase  @Inject constructor(
    private val repository: BookRepository
) {
    suspend operator fun invoke(params: BookParams) = repository.bookRide(bookParams = params)
}
