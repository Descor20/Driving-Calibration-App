package com.example.calibration_app.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.data.SpeedPointEntity

/* The curve is optional: shown when asked */
@Composable
fun SpeedSection(durationMs: Long, points: List<SpeedPointEntity>) {
    var shown by rememberSaveable { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { shown = !shown }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(if (shown) R.string.hide_speed else R.string.show_speed))
        }
        if (shown) {
            if (points.isEmpty()) Text(stringResource(R.string.no_speed_data))
            else SpeedChart(durationMs, points)
        }
    }
}
