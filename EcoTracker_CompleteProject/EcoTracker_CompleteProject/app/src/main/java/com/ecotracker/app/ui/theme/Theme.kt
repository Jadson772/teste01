package com.ecotracker.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF2E7D32),
    onPrimary = androidx.compose.ui.graphics.Color.White,
    background = androidx.compose.ui.graphics.Color(0xFFF1F8E9),
    onBackground = androidx.compose.ui.graphics.Color.Black
)

@Composable
fun EcoTrackerTheme(content: @Composable () -> Unit) { MaterialTheme(colorScheme = LightColors, typography = androidx.compose.material3.Typography(), content = content) }
