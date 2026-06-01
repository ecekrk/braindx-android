package com.braindx.app.navigation

sealed class Screen(val route: String) {
    object Splash  : Screen("splash")
    object Home    : Screen("home")
    object Result  : Screen("result")
    object Metrics : Screen("metrics")
    object About   : Screen("about")
}
