package com.example.nammakelsa.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object Search : Screen("search")
    object WorkerProfile : Screen("worker_profile/{workerId}") {
        fun createRoute(workerId: String) = "worker_profile/$workerId"
    }
    object EditProfile : Screen("edit_profile")
    object Gallery : Screen("gallery")
    object Availability : Screen("availability")
    object Chat : Screen("chat/{receiverId}") {
        fun createRoute(receiverId: String) = "chat/$receiverId"
    }
    object Booking : Screen("booking")
    object Profile : Screen("profile")
}
