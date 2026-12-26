package com.example.calibration_app.settings

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R
import com.example.calibration_app.reset.ResetDialog

/* Above the contact button */
@Composable
fun ResetButton() {
    var asking by rememberSaveable { mutableStateOf(false) }

    OutlinedButton(onClick = { asking = true }) {
        Text(text = stringResource(R.string.reset_data), color = MaterialTheme.colorScheme.error)
    }
    if (asking) ResetDialog { asking = false }
}
