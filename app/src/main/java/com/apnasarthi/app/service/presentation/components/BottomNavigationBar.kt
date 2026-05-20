package com.apnasarthi.app.service.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.apnasarthi.app.service.domain.model.BottomNavItem
import com.apnasarthi.app.service.ui.theme.thirdGreen
import com.apnasarthi.app.service.R
import androidx.compose.ui.res.stringResource

@Composable
fun BottomNavigationBar(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    onItemClick: (Int) -> Unit
) {

    val items = listOf(
        BottomNavItem(
            stringResource(R.string.home),
            Icons.Outlined.Home
        ),
       BottomNavItem(
            stringResource(R.string.services),
            Icons.Outlined.SupportAgent
        ),
        BottomNavItem(
            stringResource(R.string.wallet),
            Icons.Outlined.Wallet
        ),
        BottomNavItem(
            stringResource(R.string.profile),
            Icons.Outlined.AccountCircle
        )
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color.White)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, item ->

            val selected = selectedIndex == index

            val color by animateColorAsState(
                targetValue = if (selected) thirdGreen else Color(0xFF9E9E9E),
                animationSpec = tween(200)
            )

            val scale by animateFloatAsState(
                targetValue = if (selected) 1.1f else 1f,
                animationSpec = tween(200)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onItemClick(index) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(34.dp)
                ) {

                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(
                                    thirdGreen.copy(alpha = 0.12f),
                                    CircleShape
                                )
                        )
                    }

                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = color,
                        modifier = Modifier.scale(scale)
                    )
                }

                Text(
                    text = item.title,
                    color = color,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}