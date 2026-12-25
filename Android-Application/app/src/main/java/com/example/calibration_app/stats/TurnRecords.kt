package com.example.calibration_app.stats

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.data.TripEntity

/* What the gyroscope measured, among all trips */
@Composable
fun TurnRecords(trips: List<TripEntity>) {
    val corners = trips.sumOf { it.sharpCorners ?: 0 }
    val lateral = trips.maxOfOrNull { it.maxLateral ?: 0f } ?: 0f
    val turnRate = trips.maxOfOrNull { it.maxTurnRate ?: 0f } ?: 0f

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        RecordTile(corners.toString(), stringResource(R.string.cornering), Modifier.weight(1f))
        RecordTile(FormatNumber(lateral) + " m/s²", stringResource(R.string.max_lateral), Modifier.weight(1f))
        RecordTile(FormatNumber(DegreesPerSecond(turnRate)) + " °/s", stringResource(R.string.max_turn_rate), Modifier.weight(1f))
    }
}
