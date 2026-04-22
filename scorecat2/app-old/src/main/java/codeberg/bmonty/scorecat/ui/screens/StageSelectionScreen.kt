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
fun StageSelectionScreen(
    matchId: String?,
    onNavigateBack: () -> Unit,
    onNavigateToSquad: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Stage") },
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
            Text("Match ID: ${matchId ?: "new"}", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(emptyList<String>()) { stageId ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onNavigateToSquad(stageId) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Stage Name", style = MaterialTheme.typography.titleMedium)
                            Text(text = "Targets: 0")
                        }
                    }
                }
            }
        }
    }
}