package com.yousefzk.comptest.navigation

const val DETAIL_ARGUMENT_KEY = "id"

const val Authenticaiton_Route = "authentication"
const val Root_Route = "root"
const val Home_Route = "home"


sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Detail : Screen("detail_screen/{$DETAIL_ARGUMENT_KEY}") {
        fun passId(id: Int): String {
            return this.route.replace(oldValue = "{$DETAIL_ARGUMENT_KEY}", newValue = id.toString())
        }
    }

    object Login : Screen("login_screen")
    object SignUp : Screen("signup_screen")
}