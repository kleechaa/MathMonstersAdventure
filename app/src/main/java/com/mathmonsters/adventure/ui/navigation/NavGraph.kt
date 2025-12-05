package com.mathmonsters.adventure.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mathmonsters.adventure.data.database.GameDatabase
import com.mathmonsters.adventure.data.repository.GameRepository
import com.mathmonsters.adventure.domain.usecases.AdaptiveDifficultyUseCase
import com.mathmonsters.adventure.domain.usecases.ProgressionUseCase
import com.mathmonsters.adventure.domain.usecases.QuestionGeneratorUseCase
import com.mathmonsters.adventure.ui.screens.HomeScreen
import com.mathmonsters.adventure.ui.screens.WorldMapScreen
import com.mathmonsters.adventure.ui.viewmodels.GameViewModel
import com.mathmonsters.adventure.ui.viewmodels.HomeViewModel
import com.mathmonsters.adventure.ui.viewmodels.WorldMapViewModel

@Composable
fun MathMonstersNavGraph(
    navController: NavHostController,
    database: GameDatabase,
    modifier: Modifier = Modifier
) {
    val repository = GameRepository(database)
    val adaptiveDifficultyUseCase = AdaptiveDifficultyUseCase(repository)
    val progressionUseCase = ProgressionUseCase(repository)
    val questionGenerator = QuestionGeneratorUseCase()
    
    val homeViewModel = HomeViewModel(repository)
    val worldMapViewModel = WorldMapViewModel(repository, progressionUseCase)
    val gameViewModel = GameViewModel(repository, adaptiveDifficultyUseCase, progressionUseCase, questionGenerator)
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = homeViewModel,
                onPlayClick = {
                    navController.navigate(Screen.WorldMap.route)
                },
                onParentsClick = {
                    navController.navigate(Screen.ParentDashboard.route)
                }
            )
        }
        
        composable(Screen.WorldMap.route) {
            WorldMapScreen(
                viewModel = worldMapViewModel,
                onRegionClick = { regionId ->
                    navController.navigate(Screen.RegionLevels.createRoute(regionId))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.RegionLevels.route,
            arguments = listOf(
                navArgument("regionId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val regionId = backStackEntry.arguments?.getString("regionId") ?: ""
            
            // RegionLevelsScreen would be implemented here
            // For now, navigate directly to a game
            navController.navigate(Screen.Game.createRoute(regionId, "level_1"))
        }
        
        composable(
            route = Screen.Game.route,
            arguments = listOf(
                navArgument("regionId") { type = NavType.StringType },
                navArgument("levelId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val regionId = backStackEntry.arguments?.getString("regionId") ?: ""
            val levelId = backStackEntry.arguments?.getString("levelId") ?: ""
            
            // GameScreen would be implemented here
            // This would show the appropriate mini-game based on level
        }
        
        composable(Screen.ParentDashboard.route) {
            // ParentDashboardScreen would be implemented here
        }
    }
}
