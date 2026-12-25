package com.example.calibration_app.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.calibration_app.settings.GetDarkMode

private val LightColorScheme = lightColorScheme(
    primary = PaleOrange,
    onPrimary = DarkBrown,
    secondary = DarkBrown,
    onSecondary = Color.White,
    secondaryContainer = WarmMist,
    onSecondaryContainer = DarkBrown,
    background = Cream,
    surface = Cream,
    surfaceContainer = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = PaleOrange,
    onPrimary = DarkBrown,
    secondary = PaleOrange,
    onSecondary = DarkBrown,
    secondaryContainer = NightButton,
    onSecondaryContainer = LightSand,
    background = Night,
    surface = Night,
    surfaceContainer = NightCard
)

/* Light by default, dark only if chosen in the settings */
@Composable
fun CalibrationTheme(content: @Composable () -> Unit) {
    val dark = GetDarkMode(LocalContext.current)
    val view = LocalView.current

    // Status bar icons must stay readable
    SideEffect {
        (view.context as? Activity)?.window?.let {
            val bars = WindowCompat.getInsetsController(it, view)
            bars.isAppearanceLightStatusBars = !dark
            bars.isAppearanceLightNavigationBars = !dark
        }
    }

    MaterialTheme(
        colorScheme = if (dark) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
