package com.example.calibration_app.recording

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.ui.components.GyroDial
import com.example.calibration_app.ui.components.MovementLabel

/* Shown once the GPS is ready, until Stop */
@Composable
fun LiveDial() {
    val point = RecordingState.movement ?: return
    if (!RecordingState.running) return
    val current = point.lateral to point.longitudinal

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        GyroDial(current, Modifier.width(220.dp))
        MovementLabel(current)
    }
}
