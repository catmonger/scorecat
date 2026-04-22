package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MatchEditScreen(
    matchId: String?,
    onNavigateBack: () -> Unit,
    onNavigateToEditSquad: (String, String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (matchId == null) "New Match" else "Edit Match") },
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
                value = "Match Name",
                onValueChange = {},
                label = { Text("Match Name") }
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                RadioButton(
                    selected = true,
                    onClick = {}
                )
                Text("USPSA")
                
                RadioButton(
                    selected = false,
                    onClick = {}
                )
                Text("PCSL")
            }
            
            Text("Squads", style = MaterialTheme.typography.titleMedium)
            Text("Stages", style = MaterialTheme.typography.titleMedium)
            
            Text("Match ID: ${matchId ?: "new"}")
        }
    }
}