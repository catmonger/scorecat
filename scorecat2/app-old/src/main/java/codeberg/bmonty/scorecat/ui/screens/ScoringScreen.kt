package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScoringScreen(
    matchId: String?,
    stageId: String?,
    squadId: String?,
    competitorId: String?,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scoring") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(androidx.compose.material.icons.Icons.Default.Check, "Complete")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Match ID: ${matchId ?: "new"}", style = MaterialTheme.typography.titleMedium)
            Text("Stage ID: ${stageId ?: "new"}")
            Text("Squad ID: ${squadId ?: "new"}")
            Text("Competitor ID: ${competitorId ?: "new"}")
            
            Text("Targets will be loaded here", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
