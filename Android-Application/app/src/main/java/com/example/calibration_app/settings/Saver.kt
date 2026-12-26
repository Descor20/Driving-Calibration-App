package com.example.calibration_app.settings

import android.content.Context

private const val PREFS = "settings"

// ----- Storage Interaction -----
private fun Prefs(context: Context) = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

fun GetDarkMode(context: Context): Boolean = Prefs(context).getBoolean("dark", false)

fun SetDarkMode(context: Context, dark: Boolean) {
    Prefs(context).edit().putBoolean("dark", dark).apply();
}

fun GetLanguage(context: Context): String = Prefs(context).getString("language", "en") ?: "en"

fun SetLanguage(context: Context, language: String) {
    Prefs(context).edit().putString("language", language).apply();
}

/* On by default. Off: no notification while recording, but the app must stay open. */
fun GetNotifications(context: Context): Boolean = Prefs(context).getBoolean("notifications", true)

fun SetNotifications(context: Context, enabled: Boolean) {
    Prefs(context).edit().putBoolean("notifications", enabled).apply();
}
