package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StageEditScreen(
    stageId: String?,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (stageId == null) "New Stage" else "Edit Stage") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(androidx.compose.material.icons.Icons.Default.ArrowBack, "Back")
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
                value = "Stage Name",
                onValueChange = {},
                label = { Text("Stage Name") }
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
            
            Text("Targets", style = MaterialTheme.typography.titleMedium)
            Text("Stage ID: ${stageId ?: "new"}")
        }
    }
}