package com.example.calibration_app.profile

import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

@Composable
fun ProfileMenu(open: Boolean, memberSince: Long, close: () -> Unit, settings: () -> Unit, reset: () -> Unit, logout: () -> Unit) {
    DropdownMenu(expanded = open, onDismissRequest = { close() }) {
        AccountInfo(memberSince)
        HorizontalDivider()
        DropdownMenuItem(text = { Text(stringResource(R.string.settings)) }, onClick = { settings() })
        DropdownMenuItem(
            text = { Text(stringResource(R.string.reset_data), color = MaterialTheme.colorScheme.error) },
            onClick = { reset() }
        )
        DropdownMenuItem(text = { Text(stringResource(R.string.log_out)) }, onClick = { logout() })
    }
}
