package com.yatish.booking.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object NickName : Screen("nickname/{addressType}") {
        fun createRoute(addressType: String) = "nickname/$addressType"
    }

    object Book : Screen("book")
    object BookHistory : Screen("book history")
}