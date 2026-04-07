package com.bob.space4bob.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Forgot : Screen("forgot")
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}