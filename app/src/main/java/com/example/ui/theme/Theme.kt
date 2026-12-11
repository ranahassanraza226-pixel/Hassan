package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HassanPanelColorScheme = darkColorScheme(
    primary = PanelCrimson,
    onPrimary = Color.White,
    primaryContainer = PanelEmblemBg,
    onPrimaryContainer = PanelRoseAccent,
    secondary = PanelRoseAccent,
    onSecondary = PanelBgDeep,
    secondaryContainer = PanelSecondaryBtnBg,
    onSecondaryContainer = PanelSecondaryBtnText,
    tertiary = PanelEmerald,
    onTertiary = PanelBgDeep,
    background = PanelBgDeep,
    onBackground = PanelTextPrimary,
    surface = PanelCardTop,
    onSurface = PanelTextPrimary,
    surfaceVariant = PanelStatusSurface,
    onSurfaceVariant = PanelTextMuted,
    outline = PanelBorderSubtle,
    outlineVariant = PanelSecondaryBtnBorder
)

@Composable
fun HassanPanelTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HassanPanelColorScheme,
        typography = PanelTypography,
        content = content
    )
}
