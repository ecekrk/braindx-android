package com.braindx.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.braindx.app.ui.screens.*
import com.braindx.app.viewmodel.AnalysisViewModel

data class BottomNavItem(val label: String, val icon: ImageVector, val screen: Screen)

val bottomNavItems = listOf(
    BottomNavItem("Analiz",    Icons.Default.Home,      Screen.Home),
    BottomNavItem("Metrikler", Icons.Default.Analytics, Screen.Metrics),
    BottomNavItem("Hakkında",  Icons.Default.Info,      Screen.About)
)

@Composable
fun BrainDxNavGraph() {
    val navController = rememberNavController()
    val viewModel: AnalysisViewModel = viewModel()
    val navBackStack by navController.currentBackStackEntryAsState()
    val currentDest = navBackStack?.destination

    val showBottomBar = bottomNavItems.any { it.screen.route == currentDest?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        val selected = currentDest?.hierarchy?.any { it.route == item.screen.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon  = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController     = navController,
            startDestination  = Screen.Splash.route,
            modifier          = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen { navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }}
            }
            composable(Screen.Home.route) {
                HomeScreen(viewModel = viewModel) {
                    navController.navigate(Screen.Result.route)
                }
            }
            composable(Screen.Result.route) {
                ResultScreen(viewModel = viewModel) {
                    viewModel.reset()
                    navController.popBackStack()
                }
            }
            composable(Screen.Metrics.route) { MetricsScreen() }
            composable(Screen.About.route)   { AboutScreen() }
        }
    }
}
