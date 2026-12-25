package com.example.calibration_app.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

/* Accelerometer and gyroscope. No permission is needed for them. */
class MotionSensors(context: Context) : SensorEventListener {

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

    // Only counted for now, the detection will use the values
    override fun onSensorChanged(event: SensorEvent) {
        samples++
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    companion object {
        const val PERIOD_US = 20_000      // 50 Hz
    }
}
