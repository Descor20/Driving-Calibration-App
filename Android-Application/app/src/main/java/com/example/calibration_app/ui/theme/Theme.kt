package com.example.calibration_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PaleOrange,
    onPrimary = DarkBrown,
    background = Cream,
    surface = Cream
)

/* Light only for now, the dark variant comes with the settings page */
@Composable
fun CalibrationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
