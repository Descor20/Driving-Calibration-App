package com.example.calibration_app.recording

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RecordingScreenPortrait(problem: Problem?, start: () -> Unit, stop: () -> Unit, fix: () -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RecordingHeader(back)
            Spacer(modifier = Modifier.weight(1f))
            Timer()
            StatusMessage(problem, fix)
            LiveDial()
            ResultSummary()
            Spacer(modifier = Modifier.weight(1f))
            RecordingButton(start, stop, Modifier.fillMaxWidth())
        }
    }
}
