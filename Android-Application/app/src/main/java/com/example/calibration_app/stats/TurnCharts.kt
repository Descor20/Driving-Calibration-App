package com.example.calibration_app.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.data.TripEntity

/* Only the trips recorded with the gyroscope */
@Composable
fun TurnCharts(trips: List<TripEntity>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ChartCard(R.string.chart_corners, trips.mapNotNull { it.sharpCorners?.toFloat() })
        ChartCard(R.string.chart_lateral, trips.mapNotNull { it.maxLateral })
    }
}
