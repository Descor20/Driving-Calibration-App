package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreenPortrait(summary: HomeSummary, memberSince: Long, record: () -> Unit, stats: () -> Unit, settings: () -> Unit, logout: () -> Unit, open: (Long) -> Unit) {
    HomeBackground {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                HomeHeader(memberSince, settings, logout)
                HeadlineFigures(summary)
                TripCount(summary.tripCount)
                TileGrid(summary, record)
                RecentTrips(summary.recent, open)
            }
            Spacer(modifier = Modifier.height(12.dp))
            NavBar(record, stats, settings)
        }
    }
}
