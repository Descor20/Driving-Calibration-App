package com.example.calibration_app.recording

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.os.Build
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import com.example.calibration_app.R
import com.example.calibration_app.common.LocalizedContext

private const val CHANNEL = "recording"

/* Stays in the notification bar as long as the recording runs, with its duration */
fun RecordingNotification(context: Context, dismissed: PendingIntent): Notification {
    val localized = LocalizedContext(context)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(CHANNEL, localized.getString(R.string.recording_title),
            NotificationManager.IMPORTANCE_LOW)
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }
    // Brings the app back as it was
    val open = PendingIntent.getActivity(context, 0,
        context.packageManager.getLaunchIntentForPackage(context.packageName),
        PendingIntent.FLAG_IMMUTABLE)

    // No clock while waiting for the GPS
    val started = RecordingState.running && RecordingState.startElapsed != 0L
    val duration = if (started) SystemClock.elapsedRealtime() - RecordingState.startElapsed else 0L

    return NotificationCompat.Builder(context, CHANNEL)
        .setSmallIcon(R.drawable.ic_record)
        .setContentTitle(localized.getString(R.string.recording_notification))
        .setContentIntent(open)
        .setOngoing(true)
        .setOnlyAlertOnce(true)
        .setUsesChronometer(started)
        .setShowWhen(started)
        .setWhen(System.currentTimeMillis() - duration)
        .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)          // also on the lock screen
        .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
        .setDeleteIntent(dismissed)                                   // Android 14 allows swiping it away
        .build()
}
