package com.apnasarthi.app.service.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.apnasarthi.app.service.R

@Composable
fun SkipSection(
    text: String = stringResource(R.string.skip),
    onSkip: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.or),
            color = Color.Gray.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(14.dp))

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .background(
                    color = Color.White.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(50.dp)
                )
                .clickable {
                    onSkip()
                }
                .padding(
                    horizontal = 26.dp,
                    vertical = 12.dp
                )
        ) {

            Text(
                text = text,
                color = Color(0xFF0F5A3D)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SkipSectionPreview() {

    SkipSection(
        onSkip = {}
    )
}