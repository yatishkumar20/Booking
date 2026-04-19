package com.yatish.booking.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.yatish.booking.presentation.screen.book.BookScreen
import com.yatish.booking.presentation.screen.bookhistory.BookHistoryScreen
import com.yatish.booking.presentation.screen.map.state.AddressType
import com.yatish.booking.presentation.screen.map.ui.MapScreen
import com.yatish.booking.presentation.screen.nickname.NickNameScreen

@Composable
fun AppNavHost(
    navHostController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navHostController,
        startDestination = Screen.Home.route,
    ) {
        composable(Screen.Home.route) {
            MapScreen(navHostController)
        }
        composable(
            route = Screen.NickName.route,
            arguments = listOf(
                navArgument("addressType") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val addressType =
                backStackEntry.arguments?.getString("addressType") ?: AddressType.FROM.name
            NickNameScreen(
                navHostController = navHostController,
                addressType = addressType,
            )
        }
        composable(
            route = Screen.Book.route,
        ) { backStackEntry ->
            BookScreen(navHostController = navHostController)
        }
        composable(
            route = Screen.BookHistory.route,
        ) {
            BookHistoryScreen(navHostController = navHostController)
        }
    }
}