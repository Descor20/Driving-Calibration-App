package com.example.calibration_app.recording

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/* Fixed for now, it will run with the sensors */
@Composable
fun Timer() {
    Text(
        text = "00:00",
        style = TextStyle(fontSize = 72.sp, fontWeight = FontWeight.ExtraBold, fontFeatureSettings = "tnum")
    )
}
