package com.example.calibration_app.stats

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

/* Opens the statistics page */
class StatsContract : ActivityResultContract<Unit, Unit>() {
    override fun createIntent(context: Context, input: Unit) = Intent(context, StatsActivity::class.java)

    override fun parseResult(resultCode: Int, intent: Intent?) {}
}
