package com.example.calibration_app.recording

import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.location.Location
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.os.SystemClock
import android.util.Log
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.example.calibration_app.analysis.ComputeScore
import com.example.calibration_app.analysis.DrivingAnalyzer
import com.example.calibration_app.analysis.Vector3
import com.example.calibration_app.data.MotionPointEntity
import com.example.calibration_app.data.SaveTrip
import com.example.calibration_app.data.SpeedPointEntity
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.sensors.GpsTracker
import com.example.calibration_app.sensors.MotionSensors
import com.example.calibration_app.settings.GetNotifications

/*
 * With notifications: foreground service, keeps recording with the screen off.
 * Without: plain service, Android only lets it run while the app is open.
 */
class RecordingService : Service() {

    private var motion: MotionSensors? = null
    private var analyzer = DrivingAnalyzer()
    private val movements = mutableListOf<MotionPointEntity>()
    private var gps: GpsTracker? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private var previous: Location? = null
    private var notify = true      // the setting, read when the recording starts
    private var distance = 0f
    private var maxSpeed = 0f
    private val speeds = mutableListOf<SpeedPointEntity>()

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> if (!RecordingState.running) begin()
            ACTION_STOP -> end()
            ACTION_SHOW -> if (RecordingState.running) showAgain() else stopSelf()
            else -> stopSelf()
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        // Stopped by Android and not by the Stop button: keep what was recorded
        if (RecordingState.running && RecordingState.startElapsed != 0L) save()
        release()
        RecordingState.running = false
        super.onDestroy()
    }

    // Posts the notification again: swiped away, or the clock has just started
    private fun showAgain() {
        if (!notify) return
        getSystemService(NotificationManager::class.java)
            .notify(NOTIFICATION_ID, RecordingNotification(this, dismissedIntent()))
    }

    private fun dismissedIntent(): PendingIntent = PendingIntent.getService(
        this, 0, Intent(this, RecordingService::class.java).setAction(ACTION_SHOW),
        PendingIntent.FLAG_IMMUTABLE
    )

    private fun begin() {
        try {
            notify = GetNotifications(this)
            if (notify) {
                val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION else 0
                ServiceCompat.startForeground(this, NOTIFICATION_ID, RecordingNotification(this, dismissedIntent()), type)
            }

            val power = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = power.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "calibration_app:recording")
                .apply { acquire(MAX_DURATION_MS) }

            analyzer = DrivingAnalyzer()
            val sensors = MotionSensors(
                this,
                { values, time -> analyzer.onAcceleration(Vector3(values[0], values[1], values[2]), time) },
                { values, time ->
                    analyzer.onRotation(Vector3(values[0], values[1], values[2]), time)
                    keepMovement()
                }
            )
            val tracker = GpsTracker(this) { onFix(it) }
            motion = sensors
            gps = tracker
            if (!sensors.start() || !tracker.start()) {
                fail()
                return
            }
        } catch (e: Exception) {
            Log.e("RECORDING", "Cannot start", e)
            fail()
            return
        }

        distance = 0f
        maxSpeed = 0f
        previous = null
        speeds.clear()
        movements.clear()
        RecordingState.movement = null
        RecordingState.result = null
        RecordingState.failed = false
        RecordingState.lastFixElapsed = 0L
        RecordingState.startElapsed = 0L      // the clock waits for the GPS
        RecordingState.running = true
    }

    private fun onFix(location: Location) {
        val first = RecordingState.startElapsed == 0L
        RecordingState.lastFixElapsed = SystemClock.elapsedRealtime()
        // First position: the trip really starts now
        if (first) {
            RecordingState.startElapsed = RecordingState.lastFixElapsed
            motion?.reset()
            analyzer.reset()
            showAgain()
        }
        // An imprecise fix would corrupt the distance
        if (location.accuracy > MAX_ACCURACY_M) return

        analyzer.onSpeed(location.speed, RecordingState.lastFixElapsed)
        speeds.add(SpeedPointEntity(timeMs = RecordingState.lastFixElapsed - RecordingState.startElapsed,
            speed = location.speed))
        if (location.speed > maxSpeed) maxSpeed = location.speed

        val last = previous
        // A stopped car must not gain distance from GPS noise
        if (last != null && location.speed > 0.5f) {
            distance += last.distanceTo(location)
        }
        previous = location
    }

    // Five points per second, once the trip has started
    private fun keepMovement() {
        if (RecordingState.startElapsed == 0L) return
        val now = SystemClock.elapsedRealtime()
        val time = now - RecordingState.startElapsed
        val last = movements.lastOrNull()
        if (last != null && time - last.timeMs < MOVEMENT_PERIOD_MS) return

        val point = MotionPointEntity(timeMs = time, lateral = analyzer.lateral,
            longitudinal = analyzer.longitudinal)
        movements.add(point)
        RecordingState.movement = point
    }

    private fun fail() {
        RecordingState.failed = true
        stopSelf()
    }

    private fun end() {
        if (RecordingState.running) {
            val measures = analyzer.measures()
            RecordingState.result = TripResult(
                SystemClock.elapsedRealtime() - RecordingState.startElapsed,
                distance,
                motion?.samples ?: 0,
                measures,
                ComputeScore(measures.penalty, distance)
            )
            RecordingState.running = false
            // A trip without any GPS position has not really started
            if (RecordingState.startElapsed != 0L) save()
        }
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun save() {
        val duration = SystemClock.elapsedRealtime() - RecordingState.startElapsed
        val measures = analyzer.measures()
        SaveTrip(this, TripEntity(startTime = System.currentTimeMillis() - duration,
            durationMs = duration, distance = distance, maxSpeed = maxSpeed,
            sharpCorners = measures.sharpCorners, maxLateral = measures.maxLateral,
            maxTurnRate = measures.maxTurnRate,
            brakings = measures.brakings, accelerations = measures.accelerations,
            score = ComputeScore(measures.penalty, distance), calibrated = measures.calibrated), speeds.toList(), movements.toList())
    }

    private fun release() {
        motion?.stop()
        gps?.stop()
        wakeLock?.let { if (it.isHeld) it.release() }
        wakeLock = null
    }

    companion object {
        private const val ACTION_START = "start"
        private const val ACTION_STOP = "stop"
        private const val ACTION_SHOW = "show"
        private const val NOTIFICATION_ID = 1
        private const val MOVEMENT_PERIOD_MS = 200L
        private const val MAX_ACCURACY_M = 30f
        private const val MAX_DURATION_MS = 6 * 60 * 60 * 1000L

        fun start(context: Context) {
            val intent = Intent(context, RecordingService::class.java).setAction(ACTION_START)
            // A foreground service is obliged to show a notification
            if (GetNotifications(context)) ContextCompat.startForegroundService(context, intent)
            else context.startService(intent)
        }

        fun stop(context: Context) {
            context.startService(Intent(context, RecordingService::class.java).setAction(ACTION_STOP))
        }
    }
}
