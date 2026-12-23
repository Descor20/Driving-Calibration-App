package com.example.calibration_app.home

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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(WarmMist, SkyMist)))
    ) {
        Scaffold(containerColor = Color.Transparent) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                content()
            }
        }
    }
}
