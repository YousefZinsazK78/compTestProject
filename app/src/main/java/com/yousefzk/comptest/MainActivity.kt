package com.yousefzk.comptest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.yousefzk.comptest.navigation.nav_graph.SetupScreen
import com.yousefzk.comptest.ui.theme.CompTestTheme

class MainActivity : ComponentActivity() {
    lateinit var navController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompTestTheme {
                navController = rememberNavController()

                SetupScreen(navController = navController)
            }
        }
    }
}
