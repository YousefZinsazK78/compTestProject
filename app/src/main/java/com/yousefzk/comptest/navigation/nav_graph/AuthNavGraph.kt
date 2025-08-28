package com.yousefzk.comptest.navigation.nav_graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.yousefzk.comptest.navigation.Authenticaiton_Route
import com.yousefzk.comptest.navigation.Screen
import com.yousefzk.comptest.screens.LoginScreen
import com.yousefzk.comptest.screens.SignUpScreen

fun NavGraphBuilder.authNavGraph(navController : NavHostController) {
    navigation(
        startDestination = Screen.Login.route,
        route = Authenticaiton_Route
    ) {
        composable(route = Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(route = Screen.SignUp.route) {
            SignUpScreen(navController)
        }
    }
}