package com.example.calibration_app.settings

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

/* Opens the settings page */
class SettingsContract : ActivityResultContract<Unit, Unit>() {
    override fun createIntent(context: Context, input: Unit) = Intent(context, SettingsActivity::class.java)

    override fun parseResult(resultCode: Int, intent: Intent?) {}
}
