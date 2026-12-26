package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.stats.TripRow

/* The three last trips */
@Composable
fun RecentTrips(trips: List<TripEntity>, open: (Long) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = stringResource(R.string.recent_trips), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        if (trips.isEmpty()) {
            Text(text = stringResource(R.string.no_trip))
        }
        for (trip in trips) {
            TripRow(trip, open)
        }
    }
}
