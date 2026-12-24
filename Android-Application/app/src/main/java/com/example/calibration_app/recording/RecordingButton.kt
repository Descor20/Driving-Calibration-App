package com.example.calibration_app.recording

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R

@Composable
fun RecordingButton(start: () -> Unit, stop: () -> Unit, modifier: Modifier = Modifier) {
    val running = RecordingState.running
    // Stop stays greyed until the first GPS position. A signal lost later does not lock it again.
    val gpsReady = RecordingState.lastFixElapsed != 0L

    Button(
        onClick = { if (running) stop() else start() },
        enabled = !running || gpsReady,
        modifier = modifier.height(72.dp)
    ) {
        Text(
            text = stringResource(if (running) R.string.stop else R.string.start),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
    }
}
