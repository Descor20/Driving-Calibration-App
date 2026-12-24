package com.example.calibration_app.recording

import android.os.SystemClock
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.calibration_app.common.FormatDuration
import kotlinx.coroutines.delay

@Composable
fun Timer() {
    var now by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    val running = RecordingState.running

    // Stays at 00:00 until the GPS is ready
    val started = running && RecordingState.startElapsed != 0L

    LaunchedEffect(running) {
        while (running) {
            now = SystemClock.elapsedRealtime()
            delay(500)
        }
    }
    Text(
        text = FormatDuration(if (started) now - RecordingState.startElapsed else 0L),
        style = TextStyle(fontSize = 72.sp, fontWeight = FontWeight.ExtraBold, fontFeatureSettings = "tnum")
    )
}
