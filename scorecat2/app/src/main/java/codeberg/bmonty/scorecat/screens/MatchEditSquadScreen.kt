package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MatchEditSquadScreen(
    matchId: String?,
    squadId: String?,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Squad") },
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
            OutlinedTextField(
                value = "Squad Name",
                onValueChange = {},
                label = { Text("Squad Name") }
            )
            
            Text("Competitors", style = MaterialTheme.typography.titleMedium)
            Text("Match ID: ${matchId ?: "new"}")
            Text("Squad ID: ${squadId ?: "new"}")
        }
    }
}