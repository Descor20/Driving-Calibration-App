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
fun StartButton(start: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = { start() }, modifier = modifier.height(56.dp)) {
        Text(
            text = stringResource(R.string.start),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
    }
}
