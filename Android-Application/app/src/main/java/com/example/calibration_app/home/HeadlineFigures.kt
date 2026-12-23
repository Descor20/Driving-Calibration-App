package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.ui.theme.DarkBrown

/* Two large figures: last score (with its bar) and total distance */
@Composable
fun HeadlineFigures(summary: HomeSummary) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(32.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f)) {
            BigFigure(summary.lastScore?.toString() ?: "–", "/100")
            LinearProgressIndicator(
                progress = { (summary.lastScore ?: 0) / 100f },
                modifier = Modifier.fillMaxWidth(),
                color = DarkBrown
            )
            Text(stringResource(R.string.last_score))
        }
        Column(modifier = Modifier.weight(1f)) {
            BigFigure(String.format("%.1f", summary.totalKm), "km")
            Text(stringResource(R.string.total_distance))
        }
    }
}
