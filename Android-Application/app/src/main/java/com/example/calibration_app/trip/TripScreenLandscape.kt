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

/* Details on the left, speed curve on the right */
@Composable
fun TripScreenLandscape(trip: TripEntity?, points: List<SpeedPointEntity>, movements: List<MotionPointEntity>, delete: () -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {
            TripHeader(back)
            Spacer(modifier = Modifier.height(12.dp))
            if (trip != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                        TripDetails(trip)
                        Spacer(modifier = Modifier.height(12.dp))
                        DeleteSection(delete)
                    }
                    Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                        SpeedSection(trip.durationMs, points)
                        Spacer(modifier = Modifier.height(12.dp))
                        ReplaySection(movements)
                    }
                }
            }
        }
    }
}
