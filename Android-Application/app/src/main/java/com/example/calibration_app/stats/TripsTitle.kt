package com.example.calibration_app.stats

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R

@Composable
fun TripsTitle(count: Int) {
    Text(
        text = stringResource(R.string.recorded_trips) + " : " + count,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}
