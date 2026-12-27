package com.example.calibration_app.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.data.TripEntity

/* One curve per measure, one point per trip */
@Composable
fun Charts(trips: List<TripEntity>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ScoreCharts(trips)
        ChartCard(R.string.chart_distance, trips.map { Kilometers(it.distance) })
        ChartCard(R.string.chart_duration, trips.map { Minutes(it.durationMs) })
        ChartCard(R.string.chart_average_speed, trips.map { AverageSpeed(it) })
        ChartCard(R.string.chart_top_speed, trips.map { KmPerHour(it.maxSpeed) })
        TurnCharts(trips)
    }
}
