package com.example.calibration_app.home

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun HomeScreen(summary: HomeSummary, memberSince: Long, record: () -> Unit, stats: () -> Unit, settings: () -> Unit, logout: () -> Unit, open: (Long) -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        HomeScreenPortrait(summary, memberSince, record, stats, settings, logout, open)
    } else {
        HomeScreenLandscape(summary, memberSince, record, stats, settings, logout, open)
    }
}
