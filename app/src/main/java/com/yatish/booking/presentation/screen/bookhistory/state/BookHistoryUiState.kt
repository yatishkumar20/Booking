package com.yatish.booking.presentation.screen.bookhistory.state

import com.yatish.booking.domain.model.book.Book


sealed class BookHistoryUiState {
    object Loading : BookHistoryUiState()
    class Success(val data: HistoryData) : BookHistoryUiState()
    class Error(val message: String) : BookHistoryUiState()
}

data class HistoryData(
    val books: List<Book> = emptyList(),
    val totalCount: Int = 0,
    val totalPrice: Double = 0.0,
)
