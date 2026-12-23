package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.ui.components.RoundButton

@Composable
fun HomeHeader(method: () -> Unit) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            RoundButton(method) {
                Icon(painterResource(R.drawable.ic_info), contentDescription = stringResource(R.string.method))
            }
        }
        Text(text = stringResource(R.string.hello), fontSize = 32.sp, fontWeight = FontWeight.Light)
        Text(text = stringResource(R.string.home_title), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        Text(text = stringResource(R.string.home_subtitle), fontSize = 18.sp)
    }
}
