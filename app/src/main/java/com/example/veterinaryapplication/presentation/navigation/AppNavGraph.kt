package com.example.veterinaryapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.projektneve.presentation.screens.about.AboutUsScreen
import com.example.projektneve.presentation.screens.home.HomeScreen
import com.example.projektneve.presentation.screens.splash.DefaultSplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            DefaultSplashScreen(navController = navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.AboutUs.route) {
            AboutUsScreen(navController = navController)
        }
    }
}