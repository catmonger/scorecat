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
fun MatchListScreen(
    onNavigateBack: () -> Unit,
    onNavigateToNewMatch: () -> Unit,
    onNavigateToEditMatch: (String) -> Unit,
    onNavigateToResults: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Matches") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToNewMatch) {
                Icon(androidx.compose.material.icons.Icons.Default.Add, "New Match")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(emptyList<String>()) { matchId ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onNavigateToEditMatch(matchId) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = "Match Name", style = MaterialTheme.typography.titleMedium)
                        Text(text = "USPSA • 5 Stages • 3 Squads")
                    }
                }
            }
        }
    }
}