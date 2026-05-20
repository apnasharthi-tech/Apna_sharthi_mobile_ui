package com.apnasarthi.app.service.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apnasarthi.app.service.ui.theme.brandFooterApnaSharthi
import com.apnasarthi.app.service.ui.theme.brandFooterTextIndia
import com.apnasarthi.app.service.ui.theme.brandFooterTextTAndC
import com.apnasarthi.app.service.R

@Composable
fun BrandFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp, bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        HorizontalDivider(
            modifier = Modifier
                .padding(horizontal = 40.dp)
                .padding(bottom = 16.dp),
            color = Color(0xFFE2E8F0),
            thickness = 1.dp
        )

        Text(
            text = stringResource(R.string.brand_footer),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = brandFooterApnaSharthi,
            letterSpacing = 0.5.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = stringResource(R.string.brand_sub_footer),
            fontSize = 12.sp,
            color = brandFooterTextIndia
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = stringResource(R.string.footer_tc),
            fontSize = 11.sp,
            color = brandFooterTextTAndC
        )
    }
}