package codeberg.bmonty.scorecat.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme

/**
 * A loading spinner component that displays a [CircularProgressIndicator] centered in its container.
 *
 * @param modifier optional [Modifier] to be applied to the spinner
 * @param color optional color for the progress indicator; defaults to the current theme's primary color
 */
@Composable
fun LoadingSpinner(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(48.dp),
            color = color,
            strokeWidth = 4.dp
        )
    }
}

@Preview
@Composable
private fun PreviewLoadingSpinner() {
    MaterialTheme {
        LoadingSpinner()
    }
}

@Preview(uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PreviewLoadingSpinnerDark() {
    MaterialTheme {
        LoadingSpinner()
    }
}