package com.example.calibration_app.home

import com.example.calibration_app.data.TripEntity

/* What the home page shows. Empty until trips are recorded. */
data class HomeSummary(
    val tripCount: Int = 0,
    val recent: List<TripEntity> = emptyList(),
    val lastScore: Int? = null,
    val totalKm: Double = 0.0,
    val braking: Int = 0,
    val acceleration: Int = 0,
    val cornering: Int = 0
)
