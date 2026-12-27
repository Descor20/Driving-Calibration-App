package com.example.calibration_app.stats

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import com.example.calibration_app.data.TripEntity

@Composable
fun StatsScreen(trips: List<TripEntity>, open: (Long) -> Unit, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        StatsScreenPortrait(trips, open, back)
    } else {
        StatsScreenLandscape(trips, open, back)
    }
}
