package com.example.calibration_app.recording

import android.content.Context

private fun Prefs(context: Context) = context.getSharedPreferences("trips", Context.MODE_PRIVATE)

fun GetTripCount(context: Context): Int = Prefs(context).getInt("count", 0)

/* Called each time a recording is stopped */
fun AddTrip(context: Context) {
    Prefs(context).edit().putInt("count", GetTripCount(context) + 1).apply();
}
