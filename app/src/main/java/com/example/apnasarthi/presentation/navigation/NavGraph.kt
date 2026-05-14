package com.example.apnasarthi.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.apnasarthi.presentation.components.CartOptionSelection
import com.example.apnasarthi.presentation.screens.CheckoutScreen
import com.example.apnasarthi.presentation.screens.DashBoardScreen
import com.example.apnasarthi.presentation.screens.LoginScreen
import com.example.apnasarthi.presentation.screens.OrderEssentialScreen
import com.example.apnasarthi.presentation.screens.OtpScreen
import com.example.apnasarthi.presentation.screens.ProfileScreen
import com.example.apnasarthi.presentation.screens.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Otp.route) {
            OtpScreen(navController)
        }

        composable(Screen.Dashboard.route) {
            DashBoardScreen(navController)
        }

        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }

        composable(Screen.OrderEss.route) {
            OrderEssentialScreen(navController)
        }

        composable(Screen.Checkout.route) {
            CheckoutScreen(navController)
        }

        composable(Screen.CartOption.route) {
            CartOptionSelection(navController)
        }

    }
}
