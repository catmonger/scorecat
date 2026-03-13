package codeberg.bmonty.scorecat.ui

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import codeberg.bmonty.scorecat.ui.navigation.Screen
import codeberg.bmonty.scorecat.ui.screens.*
import codeberg.bmonty.scorecat.ui.viewmodel.StageListViewModel

@Composable
fun ScoreCatApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home Screen
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToScoreMatch = { navController.navigate(Screen.CompetitorSelection.route) },
                onNavigateToMatchSetup = { navController.navigate(Screen.MatchList.route) },
                onNavigateToStageSetup = { navController.navigate(Screen.StageList.route) },
                onNavigateToCompetitorSetup = { navController.navigate(Screen.CompetitorList.route) },
                onNavigateToViewResults = { navController.navigate(Screen.MatchResults.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        // Match flows
        composable(Screen.MatchList.route) {
            MatchListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToNewMatch = { navController.navigate(Screen.MatchEdit.route) },
                onNavigateToEditMatch = { matchId ->
                    navController.navigate(Screen.MatchEdit.route.replace("{matchId}", matchId))
                },
                onNavigateToResults = { matchId ->
                    navController.navigate(Screen.MatchResults.route.replace("{matchId}", matchId))
                }
            )
        }
        
        composable(Screen.MatchEdit.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId")
            MatchEditScreen(
                matchId = matchId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEditSquad = { matchId, squadId ->
                    navController.navigate(Screen.MatchEditSquad.route
                        .replace("{matchId}", matchId)
                        .replace("{squadId}", squadId))
                }
            )
        }
        
        composable(Screen.MatchEditSquad.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId")
            val squadId = backStackEntry.arguments?.getString("squadId")
            MatchEditSquadScreen(
                matchId = matchId,
                squadId = squadId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.MatchResults.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId")
            MatchResultsScreen(
                matchId = matchId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Stage selection for scoring
        composable(Screen.StageSelection.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId").orEmpty()
            StageSelectionScreen(
                matchId = matchId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSquad = { stageId ->
                    navController.navigate(Screen.SquadSelection.route
                        .replace("{matchId}", matchId)
                        .replace("{stageId}", stageId))
                }
            )
        }
        
        composable(Screen.SquadSelection.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId").orEmpty()
            val stageId = backStackEntry.arguments?.getString("stageId").orEmpty()
            SquadSelectionScreen(
                matchId = matchId,
                stageId = stageId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCompetitor = { squadId ->
                    navController.navigate(Screen.CompetitorSelection.route
                        .replace("{matchId}", matchId)
                        .replace("{stageId}", stageId)
                        .replace("{squadId}", squadId))
                }
            )
        }
        
        composable(Screen.CompetitorSelection.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId").orEmpty()
            val stageId = backStackEntry.arguments?.getString("stageId").orEmpty()
            val squadId = backStackEntry.arguments?.getString("squadId").orEmpty()
            CompetitorSelectionScreen(
                matchId = matchId,
                stageId = stageId,
                squadId = squadId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToScoring = { competitorId ->
                    navController.navigate(Screen.Scoring.route
                        .replace("{matchId}", matchId)
                        .replace("{stageId}", stageId)
                        .replace("{squadId}", squadId)
                        .replace("{competitorId}", competitorId))
                }
            )
        }
        
        composable(Screen.Scoring.route) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId")
            val stageId = backStackEntry.arguments?.getString("stageId")
            val squadId = backStackEntry.arguments?.getString("squadId")
            val competitorId = backStackEntry.arguments?.getString("competitorId")
            ScoringScreen(
                matchId = matchId,
                stageId = stageId,
                squadId = squadId,
                competitorId = competitorId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Stage flows
        composable(Screen.StageList.route) {
            val viewModel: StageListViewModel = hiltViewModel()
            StageListScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToNewStage = { navController.navigate(Screen.StageEdit.route) },
                onNavigateToEditStage = { stageId: String ->
                    navController.navigate(Screen.StageEdit.route.replace("{stageId}", stageId))
                }
            )
        }
        
        composable(Screen.StageEdit.route) { backStackEntry ->
            val stageId = backStackEntry.arguments?.getString("stageId")
            StageEditScreen(
                stageId = stageId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Competitor flows
        composable(Screen.CompetitorList.route) {
            CompetitorListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToNewCompetitor = { navController.navigate(Screen.CompetitorEdit.route) },
                onNavigateToEditCompetitor = { competitorId ->
                    navController.navigate(Screen.CompetitorEdit.route.replace("{competitorId}", competitorId))
                }
            )
        }
        
        composable(Screen.CompetitorEdit.route) { backStackEntry ->
            val competitorId = backStackEntry.arguments?.getString("competitorId")
            CompetitorEditScreen(
                competitorId = competitorId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Settings
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
