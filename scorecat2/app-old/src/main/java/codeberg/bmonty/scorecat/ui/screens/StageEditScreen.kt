package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codeberg.bmonty.scorecat.ui.theme.ScoreCatTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StageEditScreen(
    stageId: String?,
    onNavigateBack: () -> Unit
) {
    val bottomSheetState = remember { ModalBottomSheetState(skipPartiallyExpanded = true) }
    
    ModalBottomSheetLayout(
        sheetState = bottomSheetState,
        sheetContent = {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add Target", style = MaterialTheme.typography.titleLarge)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Target Type", style = MaterialTheme.typography.titleMedium)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    RadioButton(
                        selected = true,
                        onClick = {}
                    )
                    Text("Steel")
                    
                    RadioButton(
                        selected = false,
                        onClick = {}
                    )
                    Text("Paper")
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = { bottomSheetState.hide() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Target")
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                TextButton(
                    onClick = { bottomSheetState.hide() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancel")
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(if (stageId == null) "New Stage" else "Edit Stage") },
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
        
        // Floating Action Button for adding targets
        FloatingActionButton(
            onClick = { bottomSheetState.show() },
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Target")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StageEditScreenPreviewLight() {
    ScoreCatTheme(darkTheme = false) {
        StageEditScreen(
            stageId = null,
            onNavigateBack = {}
        )
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun StageEditScreenPreviewDark() {
    ScoreCatTheme(darkTheme = true) {
        StageEditScreen(
            stageId = "stage_123",
            onNavigateBack = {}
        )
    }
}