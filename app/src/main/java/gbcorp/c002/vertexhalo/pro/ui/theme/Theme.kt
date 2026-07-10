package gbcorp.c002.vertexhalo.pro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VRTXHPrimaryContainer = Color(0xFFE1E8F6)
private val VRTXHOnPrimaryContainer = Color(0xFF14284A)
private val VRTXHSecondaryContainer = Color(0xFFE1E8F6)
private val VRTXHError = Color(0xFFB3261E)

private val LightColorScheme = lightColorScheme(
    primary = VRTXHPrimary,
    onPrimary = VRTXHOnPrimary,
    primaryContainer = VRTXHPrimaryContainer,
    onPrimaryContainer = VRTXHOnPrimaryContainer,
    secondary = VRTXHAccent,
    onSecondary = VRTXHOnPrimary,
    secondaryContainer = VRTXHSecondaryContainer,
    onSecondaryContainer = VRTXHOnPrimaryContainer,
    tertiary = VRTXHAccent,
    background = VRTXHBackground,
    onBackground = VRTXHOnSurface,
    surface = VRTXHSurface,
    onSurface = VRTXHOnSurface,
    onSurfaceVariant = VRTXHMuted,
    outline = VRTXHBorder,
    surfaceVariant = VRTXHBackground,
    error = VRTXHError,
)

@Composable
fun ProductAppDNHMETheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
