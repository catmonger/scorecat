package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CompetitorListScreen(
    onNavigateBack: () -> Unit,
    onNavigateToNewCompetitor: () -> Unit,
    onNavigateToEditCompetitor: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Competitors") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToNewCompetitor) {
                Icon(Icons.Default.Add, "New Competitor")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("Search competitors...") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Tabs(
                tabs = listOf("USPSA", "PCSL")
            )
            
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(emptyList<String>()) { competitorId ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onNavigateToEditCompetitor(competitorId) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Competitor Name", style = MaterialTheme.typography.titleMedium)
                            Text(text = "Class: Open")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Tabs(tabs: List<String>) {
    TabRow(selectedTabIndex = 0) {
        tabs.forEachIndexed { index, tab ->
            Tab(
                selected = index == 0,
                onClick = {},
                text = { Text(tab) }
            )
        }
    }
}