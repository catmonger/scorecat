package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CompetitorEditScreen(
    competitorId: String?,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (competitorId == null) "New Competitor" else "Edit Competitor") },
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
                value = "Competitor Name",
                onValueChange = {},
                label = { Text("Name") }
            )
            
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("First Name") }
            )
            
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("Last Name") }
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                RadioButton(
                    selected = true,
                    onClick = {}
                )
                Text("Open")
                
                RadioButton(
                    selected = false,
                    onClick = {}
                )
                Text("Production")
                
                RadioButton(
                    selected = false,
                    onClick = {}
                )
                Text("Limited")
                
                RadioButton(
                    selected = false,
                    onClick = {}
                )
                Text("Revolver")
            }
            
            Text("Competitor ID: ${competitorId ?: "new"}")
        }
    }
}