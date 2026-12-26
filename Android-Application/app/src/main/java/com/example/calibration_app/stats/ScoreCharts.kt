package com.example.calibration_app.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.data.TripEntity

/* Only the trips which have a score */
@Composable
fun ScoreCharts(trips: List<TripEntity>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ChartCard(R.string.chart_score, trips.mapNotNull { it.score?.toFloat() })
        ChartCard(R.string.braking, trips.mapNotNull { it.brakings?.toFloat() })
        ChartCard(R.string.acceleration, trips.mapNotNull { it.accelerations?.toFloat() })
    }
}
