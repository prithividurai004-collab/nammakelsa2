package com.example.nammakelsa.navigation

sealed class BottomNav(val route: String) {
    object Home : BottomNav("home")
    object Search : BottomNav("search")
    object Bookings : BottomNav("bookings")
    object Profile : BottomNav("profile")
}