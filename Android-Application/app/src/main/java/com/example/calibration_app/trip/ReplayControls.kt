package com.example.calibration_app.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.common.FormatDuration

/* Time slider, play or pause, and speed x1, x4, x16 */
@Composable
fun ReplayControls(
    position: Long, end: Long, playing: Boolean, rate: Int,
    play: () -> Unit, seek: (Long) -> Unit, nextRate: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Slider(
            value = position.toFloat(),
            onValueChange = { seek(it.toLong()) },
            valueRange = 0f..end.coerceAtLeast(1L).toFloat()
        )
        Text(text = FormatDuration(position) + " / " + FormatDuration(end))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = play) {
                Text(stringResource(if (playing) R.string.pause else R.string.play))
            }
            OutlinedButton(onClick = nextRate) {
                Text("x$rate")
            }
        }
    }
}
