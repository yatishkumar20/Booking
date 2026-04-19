package com.yatish.booking.presentation.screen.bookhistory.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatish.booking.domain.usecase.book.GetBooksUseCase
import com.yatish.booking.presentation.screen.bookhistory.intent.BookHistoryScreenIntent
import com.yatish.booking.presentation.screen.bookhistory.state.BookHistoryUiState
import com.yatish.booking.presentation.screen.bookhistory.state.HistoryData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookHistoryViewModel @Inject constructor(
    private val booksUseCase: GetBooksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<BookHistoryUiState>(BookHistoryUiState.Loading)
    val uiState = _uiState.asStateFlow()


    fun onIntent(intent: BookHistoryScreenIntent) {
        when (intent) {
            BookHistoryScreenIntent.OnViewHistory -> getBooksHistory()
        }
    }

    private fun getBooksHistory() {
        viewModelScope.launch {
            booksUseCase(year = "2026", month = "04").onSuccess { result ->
                _uiState.value = BookHistoryUiState.Success(
                    HistoryData(
                        books = result.books,
                        totalCount = result.totalCount,
                        totalPrice = result.totalPrice,
                    )
                )
            }.onFailure {
                _uiState.value =
                    BookHistoryUiState.Error(message = it.message ?: "Unable to fetch history")
            }
        }
    }
}
