package com.example.calibration_app.profile

import android.content.Context

/* Local profile only: its creation date is the first launch of the app */
fun GetAccountCreation(context: Context): Long {
    val prefs = context.getSharedPreferences("account", Context.MODE_PRIVATE)
    val saved = prefs.getLong("created", 0L)
    if (saved != 0L) return saved

    val now = System.currentTimeMillis()
    prefs.edit().putLong("created", now).apply();
    return now
}
