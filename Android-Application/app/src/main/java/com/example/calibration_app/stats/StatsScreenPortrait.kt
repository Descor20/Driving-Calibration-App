package com.example.calibration_app.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.data.TripEntity

@Composable
fun StatsScreenPortrait(trips: List<TripEntity>, open: (Long) -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {
            StatsHeader(back)
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item { Records(trips) }
                item { TurnRecords(trips) }
                item { Charts(trips) }
                item { TripsTitle(trips.size) }
                items(trips.asReversed(), key = { it.id }) { TripRow(it, open) }
            }
        }
    }
}
