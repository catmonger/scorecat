package codeberg.bmonty.scorecat.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Creates a Typography instance with colors from LocalScoreCatColors.
 * Use this composable instead of the static Typography object to get
 * theme-aware text colors.
 */
@Composable
fun ScoreCatTypography(): Typography {
    val colors = LocalScoreCatColors.current
    val primaryTextColor = colors.PrimaryTextGray()
    
    return remember(primaryTextColor) {
        Typography(
            bodyLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp,
                color = primaryTextColor
            )
        )
    }
}

/**
 * Provides typography with colors from LocalScoreCatColors.
 * Usage: CompositionLocalProvider(LocalScoreCatTypography provides ScoreCatTypography())
 */
val LocalScoreCatTypography = compositionLocalOf { ScoreCatTypography() }

/**
 * Static Typography object for use in MaterialTheme when colors are handled elsewhere.
 * This is kept for backwards compatibility but does not provide theme-aware colors.
 */
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)