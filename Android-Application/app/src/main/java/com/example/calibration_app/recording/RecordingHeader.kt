package com.example.calibration_app.recording

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.ui.components.RoundButton

/* Title on the left, "<" button on the top right */
@Composable
fun RecordingHeader(back: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.recording_title),
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )
        RoundButton(back) {
            Text(text = "<", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}
