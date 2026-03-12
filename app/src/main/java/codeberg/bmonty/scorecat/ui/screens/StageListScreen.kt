package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StageListScreen(
    onNavigateBack: () -> Unit,
    onNavigateToNewStage: () -> Unit,
    onNavigateToEditStage: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stages") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(androidx.compose.material.icons.Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToNewStage) {
                Icon(androidx.compose.material.icons.Icons.Default.Add, "New Stage")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(emptyList<String>()) { stageId ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onNavigateToEditStage(stageId) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = "Stage Name", style = MaterialTheme.typography.titleMedium)
                        Text(text = "USPSA • 5 Targets")
                    }
                }
            }
        }
    }
}