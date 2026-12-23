package com.example.calibration_app.recording

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

/* Opens the recording page. It will return the recorded trip later. */
class RecordingContract : ActivityResultContract<Unit, Unit>() {
    override fun createIntent(context: Context, input: Unit) = Intent(context, RecordingActivity::class.java)

    override fun parseResult(resultCode: Int, intent: Intent?) {}
}
