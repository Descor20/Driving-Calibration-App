package com.example.calibration_app.contact

import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R

/* Sender's email, message and send button. No recipient is shown. */
@Composable
fun ContactForm(status: SendStatus, send: (String, String) -> Unit, lines: Int, modifier: Modifier = Modifier) {
    var email by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }

    val validEmail = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    val sending = status == SendStatus.SENDING

    LaunchedEffect(status) {
        if (status == SendStatus.SENT) message = ""
    }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.email)) },
            isError = email.isNotEmpty() && !validEmail,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text(stringResource(R.string.message)) },
            minLines = lines,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { send(email.trim(), message.trim()) },
            enabled = validEmail && message.isNotBlank() && !sending,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text(stringResource(if (sending) R.string.sending else R.string.send))
        }

        when (status) {
            SendStatus.SENT -> Text(stringResource(R.string.message_sent))
            SendStatus.FAILED -> Text(stringResource(R.string.send_failed), color = MaterialTheme.colorScheme.error)
            SendStatus.NOT_CONFIGURED -> Text(stringResource(R.string.not_configured), color = MaterialTheme.colorScheme.error)
            else -> {}
        }
        Text(text = stringResource(R.string.contact_privacy), style = MaterialTheme.typography.bodySmall)
    }
}
