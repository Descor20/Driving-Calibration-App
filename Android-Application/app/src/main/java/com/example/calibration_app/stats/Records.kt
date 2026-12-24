package com.example.calibration_app.stats

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.common.FormatDuration
import com.example.calibration_app.data.TripEntity

/* Best values among all trips */
@Composable
fun Records(trips: List<TripEntity>) {
    val distance = trips.maxOfOrNull { it.distance } ?: 0f
    val duration = trips.maxOfOrNull { it.durationMs } ?: 0L
    val speed = trips.maxOfOrNull { it.maxSpeed } ?: 0f

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        RecordTile(FormatNumber(Kilometers(distance)) + " km", stringResource(R.string.longest_distance), Modifier.weight(1f))
        RecordTile(FormatDuration(duration), stringResource(R.string.longest_duration), Modifier.weight(1f))
        RecordTile(FormatNumber(KmPerHour(speed)) + " km/h", stringResource(R.string.top_speed), Modifier.weight(1f))
    }
}
