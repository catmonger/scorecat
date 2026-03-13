package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import codeberg.bmonty.R
import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.ui.viewmodel.StageListState
import codeberg.bmonty.scorecat.ui.viewmodel.StageListViewModel

@Composable
fun StageListScreen(
    viewModel: StageListViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToNewStage: () -> Unit,
    onNavigateToEditStage: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    StageListScreen(state, onNavigateBack, onNavigateToNewStage, onNavigateToEditStage)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StageListScreen(
    state: StageListState,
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
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToNewStage) {
                Icon(Icons.Default.Add, "New Stage")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.stages, key = { it.id }) { stage ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onNavigateToEditStage(stage.id) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = stage.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = "${stage.type.name} • ${stage.targets.size} targets")
                    }
                }
            }
        }
    }
}
