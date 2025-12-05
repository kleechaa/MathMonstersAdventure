package com.mathmonsters.adventure.ui.navigation

/**
 * Navigation destinations for the app
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object WorldMap : Screen("world_map")
    object RegionLevels : Screen("region/{regionId}") {
        fun createRoute(regionId: String) = "region/$regionId"
    }
    object Game : Screen("game/{regionId}/{levelId}") {
        fun createRoute(regionId: String, levelId: String) = "game/$regionId/$levelId"
    }
    object ParentDashboard : Screen("parent_dashboard")
    object Settings : Screen("settings")
}
