package com.example.calibration_app.common

import android.content.Context
import android.content.res.Configuration
import com.example.calibration_app.settings.GetLanguage
import java.util.Locale

/* The language comes from the settings (English by default), not from the phone */
fun LocalizedContext(context: Context): Context {
    val configuration = Configuration(context.resources.configuration)
    configuration.setLocale(Locale(GetLanguage(context)))
    return context.createConfigurationContext(configuration)
}
