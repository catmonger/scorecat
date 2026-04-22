package codeberg.bmonty.scorecat.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onNavigateToScoreMatch: () -> Unit,
    onNavigateToMatchSetup: () -> Unit,
    onNavigateToStageSetup: () -> Unit,
    onNavigateToCompetitorSetup: () -> Unit,
    onNavigateToViewResults: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "ScoreCat",
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
        )
        
        ActionCard("Score Match", onNavigateToScoreMatch, Color.Blue)
        ActionCard("Match Setup", onNavigateToMatchSetup, Color.Green)
        ActionCard("Stage Setup", onNavigateToStageSetup, Color Purple)
        ActionCard("Competitor Setup", onNavigateToCompetitorSetup, Color.Cyan)
        ActionCard("View Results", onNavigateToViewResults, Color.orange)
        ActionCard("Settings", onNavigateToSettings, Color.DarkGray)
    }
}

@Composable
private fun ActionCard(title: String, onClick: () -> Unit, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(color),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}