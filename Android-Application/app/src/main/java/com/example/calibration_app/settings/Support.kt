package com.example.calibration_app.settings

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.calibration_app.R

const val SUPPORT_EMAIL = "kylian.drif@gmail.com"

/* Opens the mail app with the support address */
fun ContactSupport(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$SUPPORT_EMAIL"))
    intent.putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.support_subject))
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.no_mail_app, SUPPORT_EMAIL), Toast.LENGTH_LONG).show()
    }
}
