package com.example.calibration_app.stats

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
import java.text.DateFormat
import java.util.Date

/* Date, duration, distance and sharp corners of one trip */
@Composable
fun TripRow(trip: TripEntity, open: (Long) -> Unit, modifier: Modifier = Modifier) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val date = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale)
        .format(Date(trip.startTime))

    Card(onClick = { open(trip.id) }, modifier = modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = date, fontWeight = FontWeight.Bold)
            Text(text = FormatDuration(trip.durationMs) + "  ·  " + FormatNumber(Kilometers(trip.distance)) + " km")
            trip.sharpCorners?.let { Text(text = stringResource(R.string.result_corners, it), fontSize = 12.sp) }
        }
    }
}
