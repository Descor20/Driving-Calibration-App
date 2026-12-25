package com.example.calibration_app.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import java.text.DateFormat
import java.util.Date

@Composable
fun AccountInfo(memberSince: Long) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val date = DateFormat.getDateInstance(DateFormat.LONG, locale).format(Date(memberSince))

    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(text = stringResource(R.string.my_account), fontWeight = FontWeight.Bold)
        Text(text = stringResource(R.string.local_user))
        Text(
            text = stringResource(R.string.member_since, date),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
