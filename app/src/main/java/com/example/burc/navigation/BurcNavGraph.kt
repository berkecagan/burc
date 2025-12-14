package com.example.burc.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.burc.ui.screens.HomeScreen
import com.example.burc.ui.screens.ResultsScreen
import com.example.burc.ui.screens.ZodiacDetailScreen
import com.example.burc.ui.screens.ZodiacListScreen

sealed class Route(val route: String) {
    data object Home : Route("home")
    data object Results : Route("results")
    data object ZodiacList : Route("zodiac_list")
    data class ZodiacDetail(val zodiacId: String) : Route("zodiac_detail/{zodiacId}") {
        companion object {
            const val ROUTE_PATTERN = "zodiac_detail/{zodiacId}"
            fun createRoute(zodiacId: String) = "zodiac_detail/$zodiacId"
        }
    }
}

@Composable
fun BurcNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Route.Home.route,
        modifier = modifier
    ) {
        composable(Route.Home.route) {
            HomeScreen(onZodiacClick = { zodiacId ->
                navController.navigate(Route.ZodiacDetail.createRoute(zodiacId))
            })
        }
        composable(Route.Results.route) {
            ResultsScreen()
        }
        composable(Route.ZodiacList.route) {
            ZodiacListScreen(onZodiacClick = { zodiacId ->
                navController.navigate(Route.ZodiacDetail.createRoute(zodiacId))
            })
        }
        composable(Route.ZodiacDetail.ROUTE_PATTERN) { backStackEntry ->
            val zodiacId = backStackEntry.arguments?.getString("zodiacId") ?: ""
            ZodiacDetailScreen(zodiacId = zodiacId)
        }
    }
}
