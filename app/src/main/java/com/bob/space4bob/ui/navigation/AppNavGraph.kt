package com.bob.space4bob.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bob.space4bob.ui.screens.home.HomeScreen
import com.bob.space4bob.ui.screens.login.LoginScreen
import com.bob.space4bob.ui.screens.splash.SplashScreen
import com.bob.space4bob.ui.screens.splash.SplashViewModel

@Composable
fun AppNavGraph(viewModel: SplashViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route){
        composable(Screen.Splash.route){
            SplashScreen(navController)

            // Navigate after splash
            LaunchedEffect(viewModel.isAppReady) {
                if (viewModel.isAppReady) {
                    if (viewModel.isUserLoggedIn) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                }
            }
        }
        composable(Screen.Login.route){
            LoginScreen(navController)
        }
        composable(Screen.Home.route){
            HomeScreen(navController)
        }
    }
}