package com.example.apnasarthi.presentation.screens

import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.overscroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.example.apnasarthi.domain.model.CartItem
import com.example.apnasarthi.presentation.components.NetworkDialog
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.presentation.viewmodels.CartViewModel
import com.example.apnasarthi.ui.theme.Background
import com.example.apnasarthi.ui.theme.PrimaryGreen
import com.example.apnasarthi.ui.theme.SurfaceWhite
import com.example.apnasarthi.ui.theme.TextPrimary
import com.example.apnasarthi.ui.theme.TextSecondary
import com.example.apnasarthi.ui.theme.thirdGreen
import com.example.apnasarthi.utils.CommonUtils
import com.example.apnasarthi.utils.NetworkMonitor
import kotlinx.coroutines.launch
import com.example.apnasarthi.R
import com.example.apnasarthi.utils.CommonUtils.getBitmapFronString
import com.example.apnasarthi.utils.isHindiHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderEssentialScreen(navController: NavController) {

    val cartViewModel: CartViewModel = viewModel()
    val cart = cartViewModel.cart

    val context = LocalContext.current
    val networkMonitor = remember { NetworkMonitor(context) }
    val isConnected by networkMonitor.isConnected.collectAsState()

    //NETWORK DIALOG
    if (!isConnected) {
        NetworkDialog(
            onRetry = {
                // manual refresh
                networkMonitor.checkNow()
            }
        )
    }

    val gridState = rememberLazyGridState()
    val flingBehavior = rememberSnapFlingBehavior(lazyGridState = gridState)

    val title = navController
        .previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("service_title")
        ?: stringResource(R.string.order_essentials)

    val categories = if (isHindiHelper()) CommonUtils.categoriesHi else CommonUtils.categoriesEn

    var selectedCategory by remember {
        mutableStateOf(categories.first())
    }

    var searchQuery by remember { mutableStateOf("") }

    // ---------------- FILTERED ITEMS ----------------
    val filteredItems = remember(searchQuery, selectedCategory) {
        if (searchQuery.isBlank()) {
            selectedCategory.items
        } else {
            selectedCategory.items.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                        it.quantity.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val cartItemsCount by remember {
        derivedStateOf {
            cart.values.sum()
        }
    }

    val cartTotalPrice by remember {
        derivedStateOf {
            if (isHindiHelper()) {
                CommonUtils.categoriesHi
                    .flatMap { it.items }
                    .sumOf { item ->
                        (cart[item.name] ?: 0) * item.price
                    }
            } else {
                CommonUtils.categoriesEn
                    .flatMap { it.items }
                    .sumOf { item ->
                        (cart[item.name] ?: 0) * item.price
                    }
            }
        }
    }

    fun getCartDetails(): List<CartItem> {
        val category =
            if (isHindiHelper()) CommonUtils.categoriesHi
            else CommonUtils.categoriesEn

        return category
            .flatMap { it.items }
            .mapNotNull { item ->
                val qty = cart[item.name] ?: 0
                if (qty > 0) {
                    CartItem(
                        name = item.name,
                        price = item.price,
                        quantity = qty
                    )
                } else null
            }
    }

    Scaffold(
        containerColor = Background,
        // ---------------- TOP BAR ----------------
        topBar = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .background(Background)
            ) {

                // ---------------- TOP ROW (BACK + TITLE) ----------------
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(0.dp, 12.dp, 0.dp, 0.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // BACK BUTTON
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = Color(0xFF111827),
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { navController.popBackStack() }
                        )
                    }

                    Spacer(Modifier.width(6.dp))

                    Column {

                        Text(
                            text = title,
                            color = TextPrimary,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = stringResource(R.string.fresh_essential_fast_del),
                            color = TextSecondary,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // ---------------- SEARCH BAR ----------------
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            stringResource(R.string.search_item),
                            color = TextSecondary
                        )
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = TextSecondary
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .height(52.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceWhite,
                        unfocusedContainerColor = SurfaceWhite,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    singleLine = true
                )
            }
        },

        // ---------------- BOTTOM CART BAR ----------------
        bottomBar = {
            Surface(
                color = SurfaceWhite,
                tonalElevation = 10.dp,
                shadowElevation = 16.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = "$cartItemsCount ${stringResource(R.string.items)}",
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )

                        Text(
                            text = "₹$cartTotalPrice ${stringResource(R.string.total)}",
                            color = TextSecondary
                        )
                    }

                    Button(
                        onClick = {
                            val items = getCartDetails()
                            val total = cartTotalPrice

                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("cart_items", items)

                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("cart_total", total)

                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("service_title", title)

                            navController.navigate(Screen.Checkout.route)

                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = thirdGreen
                        ),
                        enabled = cartItemsCount > 0
                    ) {
                        Icon(Icons.Outlined.ShoppingCart, null)
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.checkout))
                    }
                }
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            Spacer(Modifier.height(12.dp))

            // ---------------- CATEGORY ROW ----------------
            LazyRow(
                state = listState,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                itemsIndexed(categories) { index, category ->

                    val selected = selectedCategory == category

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (selected) PrimaryGreen else SurfaceWhite,
                        shadowElevation = if (selected) 5.dp else 1.dp,
                        modifier = Modifier.clickable {

                            selectedCategory = category

                            scope.launch {

                                val layoutInfo = listState.layoutInfo
                                val visibleItems = layoutInfo.visibleItemsInfo

                                val itemInfo = visibleItems.find { it.index == index }

                                if (itemInfo != null) {

                                    val viewportCenter =
                                        (layoutInfo.viewportStartOffset + layoutInfo.viewportEndOffset) / 2

                                    val itemCenter =
                                        itemInfo.offset + (itemInfo.size / 2)

                                    val scrollOffset = itemCenter - viewportCenter

                                    listState.animateScrollBy(scrollOffset.toFloat())

                                } else {
                                    listState.animateScrollToItem(index)
                                }
                            }
                        }
                    ) {

                        Text(
                            text = category.title,
                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            ),
                            color = if (selected) Color.White else TextPrimary,
                            fontWeight = FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                selectedCategory.title,
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Normal,
                color = TextPrimary
            )

            Spacer(Modifier.height(12.dp))

            // ---------------- PRODUCT GRID ----------------
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                state = gridState,
                flingBehavior = flingBehavior,
                modifier = Modifier
                    .fillMaxSize()
                    .overscroll(null)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(
                    top = 12.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredItems) { item ->
                    val quantity = cart[item.name] ?: 0
                    Card(
                        modifier = Modifier
                            .padding(vertical = 2.dp)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column {
                            // ================= IMAGE =================
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(110.dp)
                                    .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color(0xFFF8FAFC),
                                                Color(0xFFEFF6FF)
                                            )
                                        )
                                    )
                            ) {

                                // IMAGE
                                val bitmap = remember(item.name) {
                                    getBitmapFronString(item.image)
                                }

                                AsyncImage(
                                    model = bitmap,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(12.dp),
                                    contentScale = ContentScale.Fit,
                                    colorFilter = ColorFilter.tint(
                                        Color.White,
                                        blendMode = BlendMode.DstIn
                                    )
                                )

                                // TOP GRADIENT OVERLAY (gives premium look)
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(40.dp)
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0x22000000),
                                                    Color.Transparent
                                                )
                                            )
                                        )
                                )

                                // BADGE (premium floating style)
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(10.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(Color(0xFF111827))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.fresh),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            // ================= CONTENT =================
                            Column(
                                modifier = Modifier.padding(10.dp)
                            ) {

                                // NAME
                                Text(
                                    text = item.name,
                                    color = Color(0xFF0F172A),
                                    fontWeight = FontWeight.SemiBold,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(Modifier.height(2.dp))

                                Text(
                                    text = "${item.quantity} ${item.type}",
                                    color = Color(0xFF94A3B8),
                                    style = MaterialTheme.typography.labelSmall
                                )

                                Spacer(Modifier.height(8.dp))

                                // PRICE
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = "₹${item.price}",
                                        color = PrimaryGreen,
                                        fontWeight = FontWeight.Bold,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Spacer(Modifier.width(6.dp))

                                    Text(
                                        text = stringResource(R.string.best_price),
                                        color = Color(0xFF94A3B8),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }

                                Spacer(Modifier.height(10.dp))

                                // ================= CTA =================
                                if (quantity == 0) {

                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(36.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(PrimaryGreen)
                                            .clickable {
                                                cartViewModel.updateItem(item.name, 1)
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "+ ${stringResource(R.string.add)}",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    }

                                } else {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(36.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color(0xFFF1F5F9))
                                    ) {

                                        Row(
                                            modifier = Modifier.fillMaxSize(),
                                            horizontalArrangement = Arrangement.SpaceEvenly,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {

                                            Text(
                                                "-",
                                                modifier = Modifier.clickable {
                                                    val current = cart[item.name] ?: 0
                                                    cartViewModel.updateItem(item.name, current - 1)
                                                },
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PrimaryGreen
                                            )

                                            Text(
                                                text = quantity.toString(),
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color(0xFF0F172A)
                                            )

                                            Text(
                                                "+",
                                                modifier = Modifier.clickable {
                                                    val current = cart[item.name] ?: 0
                                                    cartViewModel.updateItem(item.name, current + 1)
                                                },
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PrimaryGreen
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderEssentialScreenPreview() {

    OrderEssentialScreen(
        navController = rememberNavController()
    )
}