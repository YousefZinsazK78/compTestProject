package com.yousefzk.comptest.navigation.nav_graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.yousefzk.comptest.navigation.Home_Route
import com.yousefzk.comptest.navigation.Root_Route
import com.yousefzk.comptest.navigation.Screen

@Composable
fun SetupScreen(navController: NavHostController) {

    NavHost(
        startDestination = Home_Route,
        navController = navController,
        route = Root_Route,
    ) {

        homeNavGraph(navController = navController)
        authNavGraph(navController = navController)

    }

}
