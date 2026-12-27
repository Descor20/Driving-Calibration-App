package com.example.calibration_app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import kotlin.math.abs

/* The two values of the dial, in words */
@Composable
fun MovementLabel(current: Pair<Float, Float>) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val turn = String.format(locale, "%.1f", abs(current.first))
    val change = String.format(locale, "%.1f", abs(current.second))
    val side = stringResource(if (current.first < 0) R.string.dial_left else R.string.dial_right)
    val pace = stringResource(if (current.second < 0) R.string.dial_braking else R.string.dial_accelerating)

    Text(text = "$side $turn m/s²  ·  $pace $change m/s²", fontSize = 14.sp)
}
