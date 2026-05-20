package com.apnasarthi.app.service.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Otp : Screen("otp")
    object Dashboard : Screen("dashboard")
    object Profile : Screen("profile")
    object OrderEss : Screen("OrderEss")
    object Checkout : Screen("checkout")
    object CartOption : Screen("cartOption")
}