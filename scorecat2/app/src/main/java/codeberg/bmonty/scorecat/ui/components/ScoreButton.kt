package codeberg.bmonty.scorecat.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.scoreButton(color: Color): Modifier {
    val shape = RoundedCornerShape(size = 4.dp)
    return this
        .size(32.dp)
        .aspectRatio(1f)
        .background(color, shape)
        .border(1.dp, Color.Black, shape)
}
