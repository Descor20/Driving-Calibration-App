package com.example.calibration_app.recording

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.example.calibration_app.settings.GetNotifications

/* What prevents the recording */
enum class Problem { LOCATION_DENIED, LOCATION_APPROXIMATE, GPS_OFF }

private fun Granted(context: Context, permission: String) =
    ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

/* The precise location is required to measure the speed */
fun HasPreciseLocation(context: Context) = Granted(context, Manifest.permission.ACCESS_FINE_LOCATION)

fun HasApproximateLocation(context: Context) = Granted(context, Manifest.permission.ACCESS_COARSE_LOCATION)

fun IsGpsOn(context: Context): Boolean =
    (context.getSystemService(Context.LOCATION_SERVICE) as LocationManager)
        .isProviderEnabled(LocationManager.GPS_PROVIDER)

/* Only what is still missing. Notifications are optional, and only if enabled in the settings. */
fun MissingPermissions(context: Context): Array<String> {
    val res = mutableListOf<String>()
    if (!HasPreciseLocation(context)) {
        // Android 12+ requires both to be asked together
        res += Manifest.permission.ACCESS_FINE_LOCATION
        res += Manifest.permission.ACCESS_COARSE_LOCATION
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && GetNotifications(context)
        && !Granted(context, Manifest.permission.POST_NOTIFICATIONS)) {
        res += Manifest.permission.POST_NOTIFICATIONS
    }
    return res.toTypedArray()
}

// ----- Phone settings -----
fun OpenAppSettings(context: Context) {
    context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)))
}

fun OpenLocationSettings(context: Context) {
    context.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
}
