package com.example.calibration_app.trip

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.common.FormatDuration
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.stats.AverageSpeed
import com.example.calibration_app.stats.FormatNumber
import com.example.calibration_app.stats.Kilometers
import com.example.calibration_app.stats.KmPerHour
import com.example.calibration_app.ui.components.ScoreLabel
import java.text.DateFormat
import java.util.Date

/* The numbers of one trip */
@Composable
fun TripDetails(trip: TripEntity) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val date = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.SHORT, locale)
        .format(Date(trip.startTime))

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = date, fontWeight = FontWeight.Bold)
            trip.score?.let {
                ScoreLabel(it)
                Text(stringResource(R.string.score_method), fontSize = 12.sp)
            }
            Text(stringResource(R.string.result_duration, FormatDuration(trip.durationMs)))
            Text(stringResource(R.string.result_distance, FormatNumber(Kilometers(trip.distance))))
            Text(stringResource(R.string.detail_average_speed, FormatNumber(AverageSpeed(trip))))
            Text(stringResource(R.string.detail_top_speed, FormatNumber(KmPerHour(trip.maxSpeed))))
            trip.brakings?.let { Text(stringResource(R.string.result_brakings, it)) }
            trip.accelerations?.let { Text(stringResource(R.string.result_accelerations, it)) }
            trip.sharpCorners?.let { Text(stringResource(R.string.result_corners, it)) }
            trip.maxLateral?.let { Text(stringResource(R.string.result_lateral, FormatNumber(it))) }
            trip.calibrated?.let {
                Text(stringResource(if (it) R.string.from_accelerometer else R.string.from_gps), fontSize = 12.sp)
            }
        }
    }
}
