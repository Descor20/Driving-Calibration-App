package com.example.calibration_app.trip

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import com.example.calibration_app.data.SpeedPointEntity
import com.example.calibration_app.data.TripEntity

@Composable
fun TripScreen(trip: TripEntity?, points: List<SpeedPointEntity>, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        TripScreenPortrait(trip, points, back)
    } else {
        TripScreenLandscape(trip, points, back)
    }
}
