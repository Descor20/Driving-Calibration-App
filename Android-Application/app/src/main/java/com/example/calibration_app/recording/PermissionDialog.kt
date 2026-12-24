package com.example.calibration_app.recording

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

/* Why the location is needed, shown before the system question */
@Composable
fun PermissionDialog(accept: () -> Unit, cancel: () -> Unit) {
    AlertDialog(
        onDismissRequest = { cancel() },
        title = { Text(stringResource(R.string.permission_title)) },
        text = { Text(stringResource(R.string.permission_text)) },
        confirmButton = { TextButton(onClick = { accept() }) { Text(stringResource(R.string.continue_button)) } },
        dismissButton = { TextButton(onClick = { cancel() }) { Text(stringResource(R.string.cancel)) } }
    )
}
