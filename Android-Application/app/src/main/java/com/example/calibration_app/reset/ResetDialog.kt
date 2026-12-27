package com.example.calibration_app.reset

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

/* Nothing can be recovered: always ask before erasing */
@Composable
fun ResetDialog(close: () -> Unit) {
    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = { close() },
        title = { Text(stringResource(R.string.reset_data)) },
        text = { Text(stringResource(R.string.reset_warning)) },
        confirmButton = {
            TextButton(onClick = { close(); ResetData(context) }) {
                Text(stringResource(R.string.reset_confirm), color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = { close() }) { Text(stringResource(R.string.cancel)) }
        }
    )
}
