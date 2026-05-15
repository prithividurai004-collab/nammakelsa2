package com.example.nammakelsa.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.nammakelsa.presentation.screens.AvailabilityScreen
import com.example.nammakelsa.presentation.screens.BookingScreen
import com.example.nammakelsa.presentation.screens.EditProfileScreen
import com.example.nammakelsa.presentation.screens.GalleryScreen
import com.example.nammakelsa.presentation.screens.HomeScreen
import com.example.nammakelsa.presentation.screens.LoginScreen
import com.example.nammakelsa.presentation.screens.ProfileScreen
import com.example.nammakelsa.presentation.screens.SearchScreen
import com.example.nammakelsa.presentation.screens.SplashScreen
import com.example.nammakelsa.presentation.screens.WorkerProfileScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onNext = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.WorkerProfile.route) {
            WorkerProfileScreen(navController = navController)
        }
        composable(Screen.Search.route) {
            SearchScreen(navController = navController)
        }
        composable(Screen.EditProfile.route) {
            EditProfileScreen(navController = navController)
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(navController = navController)
        }
        composable(Screen.Availability.route) {
            AvailabilityScreen(navController = navController)
        }
        composable(Screen.Booking.route) {
            BookingScreen(navController = navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}
