package com.example.helloandroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

// Esquema de colores estilo Starlink (siempre oscuro)
private val StarlinkColorScheme = darkColorScheme(
    primary = StarlinkBlue,
    onPrimary = StarlinkWhite,
    secondary = StarlinkLightBlue,
    onSecondary = StarlinkWhite,
    background = StarlinkBlack,
    onBackground = StarlinkWhite,
    surface = StarlinkDarkGray,
    onSurface = StarlinkWhite,
    surfaceVariant = StarlinkCardGray,
    onSurfaceVariant = StarlinkGray,
    error = StarlinkError,
    onError = StarlinkWhite,
    outline = StarlinkLightGray
)

@Composable
fun HelloAndroidTheme(
    content: @Composable () -> Unit
) {
    // Siempre usa tema oscuro estilo Starlink
    MaterialTheme(
        colorScheme = StarlinkColorScheme,
        typography = Typography,
        content = content
    )
}