package com.example.calibration_app.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

/* Accelerometer and gyroscope. No permission is needed for them. */
class MotionSensors(
    context: Context,
    private val onAcceleration: (FloatArray, Long) -> Unit,
    private val onRotation: (FloatArray, Long) -> Unit
) : SensorEventListener {

    private val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    var samples = 0
        private set

    /* false if the phone has no accelerometer or no gyroscope */
    fun start(): Boolean {
        samples = 0
        val accelerometer = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) ?: return false
        val gyroscope = manager.getDefaultSensor(Sensor.TYPE_GYROSCOPE) ?: return false
        manager.registerListener(this, accelerometer, PERIOD_US)
        manager.registerListener(this, gyroscope, PERIOD_US)
        return true
    }

    /* Forget what was measured before the GPS was ready */
    fun reset() {
        samples = 0
    }

    fun stop() {
        manager.unregisterListener(this)
    }

    // Values in the phone frame, time in nanoseconds
    override fun onSensorChanged(event: SensorEvent) {
        samples++
        when (event.sensor.type) {
            Sensor.TYPE_ACCELEROMETER -> onAcceleration(event.values, event.timestamp)
            Sensor.TYPE_GYROSCOPE -> onRotation(event.values, event.timestamp)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    companion object {
        const val PERIOD_US = 20_000      // 50 Hz
    }
}
