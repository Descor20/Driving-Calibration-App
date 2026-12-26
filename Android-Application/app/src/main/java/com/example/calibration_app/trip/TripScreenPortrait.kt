package com.example.calibration_app.trip

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.data.MotionPointEntity
import com.example.calibration_app.data.SpeedPointEntity
import com.example.calibration_app.data.TripEntity

@Composable
fun TripScreenPortrait(trip: TripEntity?, points: List<SpeedPointEntity>, movements: List<MotionPointEntity>, delete: () -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TripHeader(back)
            if (trip != null) {
                TripDetails(trip)
                SpeedSection(trip.durationMs, points)
                ReplaySection(movements)
                DeleteSection(delete)
            }
        }
    }
}
