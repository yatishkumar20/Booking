package com.yatish.booking.presentation.screen.bookhistory.intent

sealed interface BookHistoryScreenIntent {
    data object OnViewHistory : BookHistoryScreenIntent
}
