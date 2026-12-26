package com.example.calibration_app.trip

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

/* Opens the detail page of one trip, given its id */
class TripContract : ActivityResultContract<Long, Unit>() {
    override fun createIntent(context: Context, input: Long) =
        Intent(context, TripActivity::class.java).putExtra(TripActivity.TRIP_ID, input)

    override fun parseResult(resultCode: Int, intent: Intent?) {}
}
