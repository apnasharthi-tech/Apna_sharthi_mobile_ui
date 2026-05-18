package com.example.apnasarthi.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apnasarthi.domain.model.HomeCategory
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.apnasarthi.R

@Composable
fun ServiceCategoryGrid(
    title: String = stringResource(R.string.services),
    categories: List<HomeCategory>,
    onClick: (HomeCategory) -> Unit = {}
) {

    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        // TITLE
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.heightIn(max = 500.dp)
        ) {

            items(categories) { item ->

                val interactionSource = remember { MutableInteractionSource() }
                val isPressed by interactionSource.collectIsPressedAsState()

                val scale by animateFloatAsState(
                    targetValue = if (isPressed) 0.96f else 1f,
                    animationSpec = tween(120),
                    label = "scale"
                )

                Column(
                    modifier = Modifier
                        .scale(scale)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null
                        ) {
                            onClick(item)
                        }
                        .padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // 🔵 SMALLER CARD
                    Card(
                        shape = CircleShape,
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                        modifier = Modifier.size(62.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            Color(0xFFE8F5E9),
                                            Color.White
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            // 🔵 SMALLER ICON BACKGROUND
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .background(
                                        color = Color(0xFF0F5A3D).copy(alpha = 0.12f),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = Color(0xFF0F5A3D),
                                    modifier = Modifier.size(18.dp) // 🔥 smaller icon
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = item.title,
                        fontSize = 11.5.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF334155),
                        maxLines = 2,
                        lineHeight = 13.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServiceCategoryGridPreview() {

    val sampleCategories = listOf(
        HomeCategory(1, "Order Essentials", Icons.Outlined.Home),
        HomeCategory(2, "Farming Support", Icons.Outlined.SupportAgent),
        HomeCategory(3, "Book Services", Icons.Outlined.DirectionsCar),
        HomeCategory(4, "Transport Services", Icons.Outlined.Wallet),
        HomeCategory(5, "Sell Products", Icons.Outlined.AccountCircle),
        HomeCategory(6, "Online Services", Icons.Outlined.DirectionsCar),
        HomeCategory(7, "Help & Support", Icons.Outlined.SupportAgent)
    )

    ServiceCategoryGrid(
        title = "Services",
        categories = sampleCategories,
        onClick = {}
    )
}