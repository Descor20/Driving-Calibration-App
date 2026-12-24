package com.example.calibration_app.recording

import android.os.SystemClock
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import kotlinx.coroutines.delay

/* GPS state, or what is missing with a button to solve it */
@Composable
fun StatusMessage(problem: Problem?, fix: () -> Unit) {
    var now by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    val running = RecordingState.running

    LaunchedEffect(running) {
        while (running) {
            now = SystemClock.elapsedRealtime()
            delay(1000)
        }
    }

    val lastFix = RecordingState.lastFixElapsed
    val text = when {
        running && (lastFix == 0L || now - lastFix > 5000) -> R.string.gps_waiting
        running -> R.string.gps_ok
        problem == Problem.LOCATION_DENIED -> R.string.location_denied
        problem == Problem.LOCATION_APPROXIMATE -> R.string.location_approximate
        problem == Problem.GPS_OFF -> R.string.gps_off
        RecordingState.failed -> R.string.recording_failed
        else -> R.string.ready
    }

    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(text),
            textAlign = TextAlign.Center,
            color = if (!running && problem != null) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onBackground
        )
        if (!running && problem != null) {
            OutlinedButton(onClick = { fix() }) {
                Text(
                    text = stringResource(R.string.open_settings),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}
