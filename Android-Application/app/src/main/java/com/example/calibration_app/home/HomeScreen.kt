package com.example.calibration_app.home

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun HomeScreen(summary: HomeSummary, record: () -> Unit, method: () -> Unit, settings: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        HomeScreenPortrait(summary, record, method, settings)
    } else {
        HomeScreenLandscape(summary, record, method, settings)
    }
}
