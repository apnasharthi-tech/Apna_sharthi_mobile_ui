package com.apnasarthi.app.service.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlin.math.abs
import com.apnasarthi.app.service.R
import com.apnasarthi.app.service.domain.model.ServiceBanner

@Composable
fun ServiceSliderCard(
    title: String = stringResource(R.string.quick_service),
    banners: List<ServiceBanner>,
    onClick: (Int) -> Unit
) {

    val listState = rememberLazyListState()
    var currentPage by remember { mutableStateOf(0) }

    val pageCount = banners.size

    // AUTO SLIDE (FIXED + STABLE)
    LaunchedEffect(pageCount) {
        if (pageCount > 0) {
            while (true) {
                delay(2500)

                val nextIndex = (currentPage + 1) % pageCount
                currentPage = nextIndex

                listState.animateScrollToItem(nextIndex)
            }
        }
    }

    // IMPROVED SCROLL TRACKING
    LaunchedEffect(listState.isScrollInProgress) {

        val layoutInfo = listState.layoutInfo
        val center = (layoutInfo.viewportStartOffset + layoutInfo.viewportEndOffset) / 2

        val visibleItem = layoutInfo.visibleItemsInfo.minByOrNull {
            abs((it.offset + it.size / 2) - center)
        }

        visibleItem?.let {
            currentPage = it.index
        }
    }

    Column(modifier = Modifier.padding(vertical = 8.dp)) {

        // TITLE
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // SLIDER
        LazyRow(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(pageCount) { index ->

                val item = banners[index]

                val isSelected = index == currentPage
                val scale = if (isSelected) 1f else 0.94f
                val alpha = if (isSelected) 1f else 0.75f

                Box(
                    modifier = Modifier
                        .width(320.dp)
                        .fillMaxHeight()
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                            this.alpha = alpha
                        }
                        .clip(RoundedCornerShape(22.dp))
                ) {

                    // IMAGE
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable {
                                onClick(item.bannerId)
                            }
                    )

                    // DARK OVERLAY
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                androidx.compose.ui.graphics.Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.75f)
                                    )
                                )
                            )
                    )

                    // TEXT
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {

                        Text(
                            text = item.title,
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = item.description,
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // DOT INDICATORS (IMPROVED COLOR)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pageCount) { index ->

                val isSelected = index == currentPage

                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (isSelected) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (isSelected)
                                Color(0xFF19B97A)
                            else
                                Color.Gray.copy(alpha = 0.4f)
                        )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServiceSliderCardPreview() {

    val banners = listOf(
        ServiceBanner(1,
            "Book Ride",
            "Fast & safe rides near you",
            "https://images.pexels.com/photos/210182/pexels-photo-210182.jpeg",
            Color(0xFF0F5A3D)
        ),
        ServiceBanner(2,
            "Order Essentials",
            "Daily groceries at your doorstep",
            "https://images.pexels.com/photos/264636/pexels-photo-264636.jpeg",
            Color(0xFF1E88E5)
        ),
        ServiceBanner(3,
            "Book Services",
            "Electrician, Plumber, Carpenter",
            "https://images.pexels.com/photos/4239146/pexels-photo-4239146.jpeg",
            Color(0xFFFF8F00)
        ),
        ServiceBanner(4,
            "Sell Products",
            "Earn money from home easily",
            "https://images.pexels.com/photos/264547/pexels-photo-264547.jpeg",
            Color(0xFF8E24AA)
        )
    )

    ServiceSliderCard(
        title = "Quick Service Access",
        banners = banners,
        onClick = {}
    )
}