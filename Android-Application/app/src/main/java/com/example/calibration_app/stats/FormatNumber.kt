package com.example.calibration_app.stats

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/* One decimal, written the way of the chosen language */
@Composable
fun FormatNumber(value: Float): String =
    String.format(LocalContext.current.resources.configuration.locales[0], "%.1f", value)
