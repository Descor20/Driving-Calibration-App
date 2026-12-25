package com.example.calibration_app.home

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.ui.theme.DarkBrown
import com.example.calibration_app.ui.theme.Peach
import com.example.calibration_app.ui.theme.Sage

/* Two rows of tiles with alternate widths */
@Composable
fun TileGrid(summary: HomeSummary, record: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            EventTile(R.drawable.ic_braking, summary.braking, R.string.braking,
                Peach, DarkBrown, Modifier.weight(1.4f))
            EventTile(R.drawable.ic_cornering, summary.cornering, R.string.cornering,
                MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.onSecondary, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StartTile(record, Modifier.weight(1f))
            EventTile(R.drawable.ic_acceleration, summary.acceleration, R.string.acceleration,
                Sage, DarkBrown, Modifier.weight(1.4f))
        }
    }
}
