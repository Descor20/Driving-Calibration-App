package com.example.calibration_app.recording

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.common.FormatDuration
import com.example.calibration_app.ui.components.ScoreLabel

/* Shown after Stop, to check that GPS and sensors work */
@Composable
fun ResultSummary() {
    val result = RecordingState.result ?: return
    if (RecordingState.running) return
    val locale = LocalContext.current.resources.configuration.locales[0]

    Card(shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.trip_finished), fontWeight = FontWeight.Bold)
            ScoreLabel(result.score)
            Text(stringResource(R.string.result_duration, FormatDuration(result.durationMs)))
            Text(stringResource(R.string.result_distance, String.format(locale, "%.2f", result.distance / 1000f)))
            Text(stringResource(R.string.result_brakings, result.measures.brakings))
            Text(stringResource(R.string.result_accelerations, result.measures.accelerations))
            Text(stringResource(R.string.result_corners, result.measures.sharpCorners))
            Text(stringResource(R.string.result_lateral, String.format(locale, "%.1f", result.measures.maxLateral)))
            Text(stringResource(R.string.result_samples, result.samples))
        }
    }
}
