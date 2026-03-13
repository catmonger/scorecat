package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SquadSelectionScreen(
    matchId: String?,
    stageId: String?,
    onNavigateBack: () -> Unit,
    onNavigateToCompetitor: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Squad") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Match ID: ${matchId ?: "new"}")
            Text("Stage ID: ${stageId ?: "new"}", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(emptyList<String>()) { squadId ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onNavigateToCompetitor(squadId) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Squad Name", style = MaterialTheme.typography.titleMedium)
                            Text(text = "Competitors: 0")
                        }
                    }
                }
            }
        }
    }
}