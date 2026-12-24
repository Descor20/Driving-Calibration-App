package com.example.calibration_app.contact

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

/* Opens the contact page */
class ContactContract : ActivityResultContract<Unit, Unit>() {
    override fun createIntent(context: Context, input: Unit) = Intent(context, ContactActivity::class.java)

    override fun parseResult(resultCode: Int, intent: Intent?) {}
}
