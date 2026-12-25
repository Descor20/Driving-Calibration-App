package com.example.calibration_app.common

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.example.calibration_app.settings.GetDarkMode
import com.example.calibration_app.settings.GetLanguage

/* Base of every page: applies the language, rebuilds the page when a setting changes */
abstract class BaseActivity : ComponentActivity() {
    private var dark = false
    private var language = ""

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocalizedContext(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        dark = GetDarkMode(this)
        language = GetLanguage(this)
    }

    override fun onResume() {
        super.onResume()
        if (dark != GetDarkMode(this) || language != GetLanguage(this)) recreate()
    }
}
