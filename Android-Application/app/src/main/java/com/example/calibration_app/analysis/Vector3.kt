package com.example.calibration_app.analysis

import kotlin.math.sqrt

data class Vector3(val x: Float, val y: Float, val z: Float) {
    operator fun plus(other: Vector3) = Vector3(x + other.x, y + other.y, z + other.z)
    operator fun minus(other: Vector3) = Vector3(x - other.x, y - other.y, z - other.z)
    operator fun times(factor: Float) = Vector3(x * factor, y * factor, z * factor)

    fun dot(other: Vector3) = x * other.x + y * other.y + z * other.z

    fun cross(other: Vector3) =
        Vector3(y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x)

    fun norm() = sqrt(dot(this))

    fun normalized(): Vector3 {
        val length = norm()
        return if (length == 0f) this else this * (1f / length)
    }
}
