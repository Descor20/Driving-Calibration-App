package com.example.calibration_app.recording

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.calibration_app.R
import com.example.calibration_app.common.LocalizedContext

private const val CHANNEL = "recording"

/* Android requires it while recording with the screen off */
fun RecordingNotification(context: Context): Notification {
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

    return NotificationCompat.Builder(context, CHANNEL)
        .setSmallIcon(R.drawable.ic_record)
        .setContentTitle(localized.getString(R.string.recording_notification))
        .setContentIntent(open)
        .setOngoing(true)
        .build()
}
