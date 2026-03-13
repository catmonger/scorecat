package codeberg.bmonty.scorecat.ui.theme

import androidx.compose.ui.graphics.Color

// Semantic colors for scoring - automatically adapt to light/dark theme
// These are defined as functions that return the appropriate color based on theme

// Green for successful hits, confirmations, positive scoring
fun ConfirmGreen(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFF66BB6A)  // Medium green for dark mode
    else -> Color(0xFF2E7D32)         // Darker green for light mode (better contrast)
}

fun ConfirmGreenVariant(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFF81C784)  // Lighter green variant for dark mode
    else -> Color(0xFF43A047)         // Medium green variant for light mode
}

// Red for misses, errors, penalties, negative scoring
fun ErrorRed(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFEF5350)  // Bright red for dark mode
    else -> Color(0xFFC62828)         // Darker red for light mode (better contrast)
}

fun ErrorRedVariant(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFE57373)  // Lighter red variant for dark mode
    else -> Color(0xFFE53935)         // Medium red variant for light mode
}

// Orange for warnings, caution zones, intermediate states
fun WarningOrange(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFFFA726)  // Amber for dark mode
    else -> Color(0xFFEF6C00)         // Darker orange for light mode
}

fun WarningOrangeVariant(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFFFCA28)  // Lighter amber variant
    else -> Color(0xFFF57C00)         // Medium orange variant
}

// Neutral grays for backgrounds, surfaces, text
fun SurfaceGray(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFF1A1A1A)  // Near black for dark mode surface
    else -> Color(0xFFF5F5F5)         // Near white for light mode surface
}

fun BackgroundGray(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFF121212)  // True black background for dark mode
    else -> Color(0xFFFAFAFA)         // Pure white background for light mode
}

fun PrimaryTextGray(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFE0E0E0)  // Light gray text for dark mode
    else -> Color(0xFF212121)         // Dark gray text for light mode
}

fun PrimaryDrawGray(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFE0E0E0)  // Light gray text for dark mode
    else -> Color(0xFF212121)         // Dark gray text for light mode
}

fun SecondaryTextGray(isDarkTheme: Boolean): Color = when {
    isDarkTheme -> Color(0xFFA0A0A0)  // Medium gray for dark mode secondary text
    else -> Color(0xFF757575)         // Medium gray for light mode secondary text
}

// Material3 primary color - professional blue for a modern tech/sports feel
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650A4)
val PurpleGrey40 = Color(0xFF625B71)
val Pink40 = Color(0xFF7D5260)

// Alternative primary colors - modern blue palette for tech/sports app
val Blue80 = Color(0xFF4FC3F7)
val BlueGrey80 = Color(0xFF81D4FA)
val Cyan80 = Color(0xFF29B6F6)

val Blue40 = Color(0xFF0288D1)
val BlueGrey40 = Color(0xFF0288D1)
val Cyan40 = Color(0xFF039BE5)