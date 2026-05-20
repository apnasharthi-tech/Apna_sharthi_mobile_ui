package com.apnasarthi.app.service.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.apnasarthi.app.service.presentation.components.CartOptionSelection
import com.apnasarthi.app.service.presentation.screens.CheckoutScreen
import com.apnasarthi.app.service.presentation.screens.DashBoardScreen
import com.apnasarthi.app.service.presentation.screens.LoginScreen
import com.apnasarthi.app.service.presentation.screens.OrderEssentialScreen
import com.apnasarthi.app.service.presentation.screens.OtpScreen
import com.apnasarthi.app.service.presentation.screens.ProfileScreen
import com.apnasarthi.app.service.presentation.screens.SplashScreen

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
