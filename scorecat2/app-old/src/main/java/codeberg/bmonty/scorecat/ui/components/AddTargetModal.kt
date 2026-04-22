package codeberg.bmonty.scorecat.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codeberg.bmonty.scorecat.ui.theme.ScoreCatTheme

@Composable
fun AddTargetModal(
    onAddTarget: (Int) -> Unit,
    closeBottomSheet: () -> Unit
) {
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
            onClick = {
                closeBottomSheet()
                onAddTarget(1)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Target")
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = { closeBottomSheet() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }
    }
}

@Preview
@Composable
fun AddTargetModalPreviewLight() {
    ScoreCatTheme(darkTheme = false) {
        AddTargetModal(
            onAddTarget = { },
            closeBottomSheet = { }
        )
    }
}

@Preview
@Composable
fun AddTargetModalPreviewDark() {
    ScoreCatTheme(darkTheme = true) {
        AddTargetModal(
            onAddTarget = { },
            closeBottomSheet = { }
        )
    }
}