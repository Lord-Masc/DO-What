package com.example.wishlist.Data

sealed class Screen(
    val route: String
) {
    object HomeScreen: Screen(route = "Home_screen")
    object AddScreen:Screen(route="Add_screen")
}