package com.example.calibration_app.contact

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

enum class SendStatus { IDLE, SENDING, SENT, FAILED, NOT_CONFIGURED }

/* Kept outside the page, so a rotation does not lose a message being sent */
object ContactSender {
    var status by mutableStateOf(SendStatus.IDLE)
        private set

    fun reset() {
        if (status != SendStatus.SENDING) status = SendStatus.IDLE
    }

    fun send(email: String, message: String) {
        if (status == SendStatus.SENDING) return
        if (FORM_ID.isEmpty()) {
            status = SendStatus.NOT_CONFIGURED
            return
        }
        status = SendStatus.SENDING
        thread {
            status = if (Post(email, message)) SendStatus.SENT else SendStatus.FAILED
        }
    }
}

private fun Post(email: String, message: String): Boolean {
    var connection: HttpURLConnection? = null
    return try {
        val body = JSONObject().put("email", email).put("message", message).toString()
        connection = URL("https://formspree.io/f/$FORM_ID").openConnection() as HttpURLConnection
        connection.requestMethod = "POST"
        connection.connectTimeout = 10000
        connection.readTimeout = 10000
        connection.doOutput = true
        connection.setRequestProperty("Content-Type", "application/json")
        connection.setRequestProperty("Accept", "application/json")
        connection.outputStream.use { it.write(body.toByteArray()) }
        connection.responseCode in 200..299
    } catch (e: IOException) {
        false
    } finally {
        connection?.disconnect()
    }
}
