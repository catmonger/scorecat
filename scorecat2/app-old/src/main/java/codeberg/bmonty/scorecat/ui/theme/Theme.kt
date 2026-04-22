package codeberg.bmonty.scorecat.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.platform.LocalContext

// Local for providing theme-aware colors throughout the UI
val LocalScoreCatColors = compositionLocalOf { ScoreCatColors(false) }

@Composable
fun ScoreCatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> darkColorScheme(
            primary = Blue80,
            secondary = BlueGrey80,
            tertiary = Cyan80
        )
        else -> lightColorScheme(
            primary = Blue40,
            secondary = BlueGrey40,
            tertiary = Cyan40
        )
    }

    val scoreCatColors = ScoreCatColors(darkTheme)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    ) {
        CompositionLocalProvider(LocalScoreCatColors provides scoreCatColors) {
            content()
        }
    }
}

/**
 * Theme-aware color provider that automatically adapts to light/dark theme.
 * Usage in composables:
 *  - val colors = LocalScoreCatColors.current
 *  - colors.ConfirmGreen() - returns green appropriate for current theme
 *  - colors.ErrorRed() - returns red appropriate for current theme
 */
class ScoreCatColors(private val isDarkTheme: Boolean) {
    // Green for successful hits, confirmations, positive scoring
    fun ConfirmGreen() = ConfirmGreen(isDarkTheme)
    fun ConfirmGreenVariant() = ConfirmGreenVariant(isDarkTheme)

    // Red for misses, errors, penalties, negative scoring
    fun ErrorRed() = ErrorRed(isDarkTheme)
    fun ErrorRedVariant() = ErrorRedVariant(isDarkTheme)

    // Orange for warnings, caution zones, intermediate states
    fun WarningOrange() = WarningOrange(isDarkTheme)
    fun WarningOrangeVariant() = WarningOrangeVariant(isDarkTheme)

    // Neutral grays for backgrounds, surfaces, text
    fun SurfaceGray() = SurfaceGray(isDarkTheme)
    fun BackgroundGray() = BackgroundGray(isDarkTheme)
    fun PrimaryTextGray() = PrimaryTextGray(isDarkTheme)
    fun SecondaryTextGray() = SecondaryTextGray(isDarkTheme)
    fun PrimaryDrawGray() = PrimaryDrawGray(isDarkTheme)
}