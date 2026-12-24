package com.example.calibration_app.home

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R

/* Floating bar at the bottom: home, record, statistics, settings */
@Composable
fun NavBar(record: () -> Unit, stats: () -> Unit, settings: () -> Unit) {
    Row(
        modifier = Modifier.background(MaterialTheme.colorScheme.surfaceContainer, CircleShape).padding(6.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        NavItem(R.drawable.ic_home, R.string.home, true) { }
        NavItem(R.drawable.ic_record, R.string.recording_title, false, record)
        NavItem(R.drawable.ic_stats, R.string.stats_title, false, stats)
        NavItem(R.drawable.ic_settings, R.string.settings, false, settings)
    }
}
