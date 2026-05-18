package com.example.apnasarthi.domain.model

import android.os.Parcelable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.parcelize.Parcelize

data class ServiceItem(val name: String)

data class HomeCategory(
    var catId: Int? = 0,
    val title: String,
    val icon: ImageVector
)

data class ServiceBanner(
    val title: String,
    val description: String,
    val imageUrl: String,
    val color: Color
)

data class BottomNavItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

data class Category(
    val title: String,
    val items: List<EssentialItem>
)

data class EssentialItem(
    val name: String,
    val price: Double,
    val quantity: String,
    val type: String? = "",
    val image: String? = null
)

@Parcelize
data class CartItem(
    val name: String,
    val price: Double,
    val quantity: Int
) : Parcelable