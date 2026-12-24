package com.example.calibration_app.sensors

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle

class GpsTracker(context: Context, private val onFix: (Location) -> Unit) : LocationListener {

    private val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    /* The caller checks the permission before */
    @SuppressLint("MissingPermission")
    fun start(): Boolean {
        if (LocationManager.GPS_PROVIDER !in manager.allProviders) return false
        manager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 0f, this)
        return true
    }

    fun stop() {
        manager.removeUpdates(this)
    }

    override fun onLocationChanged(location: Location) {
        onFix(location)
    }

    // Required before Android 11
    @Deprecated("Deprecated in Java")
    override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
    override fun onProviderEnabled(provider: String) {}
    override fun onProviderDisabled(provider: String) {}
}
