package codeberg.bmonty.scorecat.ui.navigation

sealed class Screen(val route: String) {
    // Home
    data object Home : Screen("home")
    
    // Match flows
    data object MatchList : Screen("match/list")
    data object MatchEdit : Screen("match/edit/{matchId}")
    data object MatchEditSquad : Screen("match/edit-squad/{matchId}/{squadId}")
    data object MatchResults : Screen("match/results/{matchId}")
    
    // Stage selection for scoring
    data object StageSelection : Screen("score/stage/{matchId}")
    data object SquadSelection : Screen("score/squad/{matchId}/{stageId}")
    data object CompetitorSelection : Screen("score/competitor/{matchId}/{stageId}/{squadId}")
    
    // Scoring
    data object Scoring : Screen("scoring/{matchId}/{stageId}/{squadId}/{competitorId}")
    
    // Stage flows
    data object StageList : Screen("stage/list")
    data object StageEdit : Screen("stage/edit/{stageId}")
    
    // Competitor flows
    data object CompetitorList : Screen("competitor/list")
    data object CompetitorEdit : Screen("competitor/edit/{competitorId}")
    
    // Settings
    data object Settings : Screen("settings")
}
