package com.yousefzk.comptest.navigation.nav_graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.yousefzk.comptest.navigation.DETAIL_ARGUMENT_KEY
import com.yousefzk.comptest.navigation.Home_Route
import com.yousefzk.comptest.navigation.Screen
import com.yousefzk.comptest.screens.DetailScreen
import com.yousefzk.comptest.screens.HomeScreen

fun NavGraphBuilder.homeNavGraph(
    navController: NavHostController
) {
    navigation(
        startDestination = Screen.Home.route,
        route = Home_Route,
    ) {
        composable(
            Screen.Home.route
        ) {
            HomeScreen(navController)
        }
        composable(
            Screen.Detail.route,
            arguments = listOf(
                navArgument(DETAIL_ARGUMENT_KEY) {
                    type = NavType.IntType
                })
        ) {
            DetailScreen(navController)
        }
    }
}