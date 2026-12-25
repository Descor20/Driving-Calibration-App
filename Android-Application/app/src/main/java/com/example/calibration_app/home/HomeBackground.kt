package com.example.calibration_app.home

import com.example.calibration_app.ui.theme.NightBlue
import com.example.calibration_app.ui.theme.Night
import androidx.compose.ui.graphics.luminance
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.calibration_app.ui.theme.SkyMist
import com.example.calibration_app.ui.theme.WarmMist

/* Soft gradient from top to bottom */
@Composable
fun HomeBackground(content: @Composable () -> Unit) {
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val gradient = if (dark) listOf(Night, NightBlue) else listOf(WarmMist, SkyMist)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradient))
    ) {
        Scaffold(containerColor = Color.Transparent, contentColor = MaterialTheme.colorScheme.onBackground) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                content()
            }
        }
    }
}
