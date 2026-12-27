package com.example.calibration_app.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R

@Composable
fun SettingsScreenLandscape(language: String, setLanguage: (String) -> Unit, dark: Boolean, setDark: (Boolean) -> Unit, notifications: Boolean, setNotifications: (Boolean) -> Unit, contact: () -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SettingsHeader(back)
            Spacer(modifier = Modifier.height(24.dp))
            Column(
                modifier = Modifier.fillMaxWidth(0.7f).weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SwitchSetting(R.string.dark_mode, dark, setDark)
                SwitchSetting(R.string.notifications, notifications, setNotifications,
                    if (notifications) null else R.string.notifications_off_hint)
                LanguageSetting(language, setLanguage)
            }
            ResetButton()
            ContactButton(contact)
        }
    }
}
