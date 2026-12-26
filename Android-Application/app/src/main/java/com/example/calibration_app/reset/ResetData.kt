package com.example.calibration_app.reset

import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import com.example.calibration_app.R
import com.example.calibration_app.data.GetDatabase
import com.example.calibration_app.home.HomeActivity
import com.example.calibration_app.recording.RecordingState
import kotlin.concurrent.thread

/* Erases the trips, the settings and the local account, then opens the home page again */
fun ResetData(context: Context) {
    // The trip being recorded would be saved after the reset
    if (RecordingState.running) {
        Toast.makeText(context, R.string.reset_while_recording, Toast.LENGTH_LONG).show()
        return
    }
    thread {
        GetDatabase(context).clearAllTables()
        for (name in listOf("settings", "account")) {
            context.getSharedPreferences(name, Context.MODE_PRIVATE).edit().clear().commit()
        }
        Handler(Looper.getMainLooper()).post {
            context.startActivity(
                Intent(context, HomeActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        }
    }
}
