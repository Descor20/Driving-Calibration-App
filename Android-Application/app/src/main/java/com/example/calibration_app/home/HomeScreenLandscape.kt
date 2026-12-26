package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreenLandscape(summary: HomeSummary, memberSince: Long, record: () -> Unit, stats: () -> Unit, settings: () -> Unit, logout: () -> Unit, open: (Long) -> Unit) {
    HomeBackground {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    HomeHeader(memberSince, settings, logout)
                    HeadlineFigures(summary)
                    TripCount(summary.tripCount)
                    RecentTrips(summary.recent, open)
                }
                Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                    TileGrid(summary, record)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            NavBar(record, stats, settings)
        }
    }
}
