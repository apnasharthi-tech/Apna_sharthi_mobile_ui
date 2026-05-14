package com.example.apnasarthi.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.presentation.ui.rememberImeState
import com.example.apnasarthi.ui.theme.Background
import com.example.apnasarthi.ui.theme.PrimaryGreen
import com.example.apnasarthi.ui.theme.SurfaceWhite
import com.example.apnasarthi.ui.theme.TextPrimary
import com.example.apnasarthi.ui.theme.TextSecondary
import com.example.apnasarthi.utils.CommonUtils
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.apnasarthi.utils.NetworkMonitor

@Composable
fun CartOptionSelection(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val keyboardController = LocalSoftwareKeyboardController.current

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
        ?: "Order Essentials"

    val categories = when (title) {
        "Farming Support" -> CommonUtils.farmCategories
        "Book Services" -> CommonUtils.bookCategories
        "Transport Services" -> CommonUtils.transportCategories
        "Sell Products" -> CommonUtils.sellCategories
        "Online Services" -> CommonUtils.onlineCategories
        else -> CommonUtils.farmCategories
    }

    var selectedCategory by remember {
        mutableStateOf(categories.first())
    }

    val listState = rememberLazyListState()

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

    val selectedItems = remember { mutableStateMapOf<String, Boolean>() }

    // ALWAYS use full list for selected items (NOT filtered)
    val selectedList = selectedItems.keys.mapNotNull { name ->
        categories
            .flatMap { it.items }
            .find { it.name == name }
    }

    val total = selectedList.sumOf { it.price }

    var isCheckoutOpen by remember { mutableStateOf(false) }

    var customerName by remember { mutableStateOf("") }
    var customerPhone by remember { mutableStateOf("") }
    var customerAddress by remember { mutableStateOf("") }
    var customerPickupAddress by remember { mutableStateOf("") }
    var customerDropAddress by remember { mutableStateOf("") }

    val imeState = rememberImeState()
    val bottomPadding by animateDpAsState(
        targetValue = if (imeState.value) 280.dp else 0.dp,
        label = ""
    )

    Scaffold(
        containerColor = Background,
        contentWindowInsets = WindowInsets(0),
        // ---------------- TOP BAR ----------------
        topBar = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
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
                            contentDescription = "Back",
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
                            text = "Essentials delivered fast",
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
                            "Search groceries, fruits, dairy...",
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
            CartBottomBar(
                title = title,
                total = total,
                selectedList = selectedList,
                isOpen = isCheckoutOpen,
                onOpen = { isCheckoutOpen = true },
                onClose = { isCheckoutOpen = false },

                customerName = customerName,
                onNameChange = { customerName = it },

                customerPhone = customerPhone,
                onPhoneChange = { customerPhone = it },

                customerPickupAddress = customerPickupAddress,
                customerDropAddress = customerDropAddress,

                onPickupAddressChange = { customerPickupAddress = it },
                onDropAddressChange = { customerDropAddress = it },

                customerAddress = customerAddress,
                onAddressChange = { customerAddress = it },

                onPlaceOrder = { message ->
                    val phone = CommonUtils.phone
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse(
                            "https://wa.me/$phone?text=${Uri.encode(message)}"
                        )
                    }

                    context.startActivity(intent)

                    scope.launch {
                        delay(800)
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(0) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }
            )
        }

    ) { paddingValues ->
        // ADD THIS HERE (VERY IMPORTANT PLACE)
        BackHandler(enabled = isCheckoutOpen) {
            isCheckoutOpen = false
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(
                    bottom = bottomPadding
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            keyboardController?.hide()
                            if (isCheckoutOpen) {
                                isCheckoutOpen = false
                            }
                        }
                    )
                }
                .background(Color(0xFFF5F6F8))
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
            if (title == "Transport Services" || title == "Online Services") {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    state = gridState,
                    flingBehavior = flingBehavior,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredItems) { item ->
                        val isSelected = selectedItems[item.name] == true
                        val emoji = when (item.name) {
                            "Bike Ride" -> "🏍️"
                            "Auto Ride" -> "🛺"
                            "Car Ride" -> "🚗"
                            else -> "\uD83C\uDFDB\uFE0F"
                        }
                        val rideTime = when (item.name) {
                            "Bike Ride" -> "2 min away"
                            "Auto Ride" -> "4 min away"
                            "Car Ride" -> "6 min away"
                            else -> "Easy to learn"
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    // SINGLE SELECTION
                                    selectedItems.clear()
                                    selectedItems[item.name] = true
                                },
                            shape = RoundedCornerShape(28.dp),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    if (isSelected)
                                        Color(0xFF0F172A)
                                    else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = if (isSelected) 10.dp else 3.dp
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {

                                // TOP BADGE
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {

                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .background(
                                                if (isSelected)
                                                    Color(0xFF1E293B)
                                                else Color(0xFFF1F5F9)
                                            )
                                            .padding(horizontal = 10.dp, vertical = 5.dp)
                                    ) {

                                        Text(
                                            text = rideTime,
                                            color =
                                                if (isSelected)
                                                    Color.White
                                                else Color(0xFF475569),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }

                                Spacer(Modifier.height(10.dp))

                                // VEHICLE ICON
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected)
                                                Color(0xFF1E293B)
                                            else Color(0xFFF8FAFC)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = emoji,
                                        fontSize = 42.sp
                                    )
                                }

                                Spacer(Modifier.height(18.dp))

                                // TITLE
                                Text(
                                    text = item.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color =
                                        if (isSelected)
                                            Color.White
                                        else Color(0xFF0F172A),
                                    textAlign = TextAlign.Center
                                )

                                Spacer(Modifier.height(6.dp))

                                // SUBTITLE
                                if (title == "Online Services") {
                                    Text(
                                        text = "Fast & easy to learn",
                                        style = MaterialTheme.typography.bodySmall,
                                        color =
                                            if (isSelected)
                                                Color(0xFFCBD5E1)
                                            else Color(0xFF64748B),
                                        textAlign = TextAlign.Center
                                    )
                                } else {
                                    Text(
                                        text = "Comfortable & fast ride",
                                        style = MaterialTheme.typography.bodySmall,
                                        color =
                                            if (isSelected)
                                                Color(0xFFCBD5E1)
                                            else Color(0xFF64748B),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                Spacer(Modifier.height(14.dp))

                                // BUTTON
                                Button(
                                    onClick = {
                                        // SINGLE SELECTION
                                        selectedItems.clear()
                                        selectedItems[item.name] = true
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp),
                                    shape = RoundedCornerShape(18.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor =
                                            if (isSelected)
                                                PrimaryGreen
                                            else Color(0xFFF1F5F9),
                                        contentColor =
                                            if (isSelected)
                                                Color.White
                                            else Color(0xFF0F172A)
                                    )
                                ) {
                                    if (title == "Online Services") {
                                        Text(
                                            text =
                                                if (isSelected)
                                                    "Selected"
                                                else "Choose Service",
                                            fontWeight = FontWeight.Bold
                                        )
                                    } else {
                                        Text(
                                            text =
                                                if (isSelected)
                                                    "Selected"
                                                else "Choose Ride",
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    state = gridState,
                    flingBehavior = flingBehavior,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(
                        top = 12.dp,
                        bottom = 100.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredItems) { item ->
                        val isSelected = selectedItems[item.name] == true
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = if (isSelected) 10.dp else 3.dp
                            ),
                            border = if (isSelected)
                                androidx.compose.foundation.BorderStroke(
                                    1.5.dp,
                                    PrimaryGreen.copy(alpha = 0.4f)
                                )
                            else null
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {
                                // IMAGE AREA
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(95.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0xFFF8FAFC),
                                                    Color(0xFFF1F5F9)
                                                )
                                            )
                                        )
                                ) {
                                    // ICON
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .size(58.dp)
                                            .clip(CircleShape)
                                            .background(Color.White),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "🚜",
                                            fontSize = 28.sp
                                        )
                                    }

                                    // BADGE
                                    if (isSelected) {

                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(8.dp)
                                                .size(22.dp)
                                                .clip(CircleShape)
                                                .background(PrimaryGreen),
                                            contentAlignment = Alignment.Center
                                        ) {

                                            Text(
                                                text = "✓",
                                                color = Color.White,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                Spacer(Modifier.height(12.dp))

                                // TITLE
                                Text(
                                    text = item.name,
                                    color = Color(0xFF111827),
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyLarge,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(Modifier.height(3.dp))

                                // SUBTITLE
                                Text(
                                    text = "Bests provided",
                                    color = Color(0xFF6B7280),
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1
                                )

                                Spacer(Modifier.height(10.dp))

                                // PRICE + RATING
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    if (title != "Book Services") {
                                        Text(
                                            text = "₹${item.price}",
                                            color = Color(0xFF111827),
                                            fontWeight = FontWeight.ExtraBold,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                    }

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {

                                        Text(
                                            text = "⭐",
                                            fontSize = 11.sp
                                        )

                                        Spacer(Modifier.width(2.dp))

                                        Text(
                                            text = "4.9",
                                            color = Color(0xFF6B7280),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }

                                Spacer(Modifier.height(12.dp))

                                // BUTTON
                                Button(
                                    onClick = {
                                        if (isSelected) {
                                            selectedItems.remove(item.name)
                                        } else {
                                            selectedItems[item.name] = true
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(42.dp),
                                    shape = RoundedCornerShape(14.dp),
                                    elevation = ButtonDefaults.buttonElevation(
                                        defaultElevation = 0.dp
                                    ),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor =
                                            if (isSelected)
                                                Color(0xFF111827)
                                            else
                                                PrimaryGreen
                                    )
                                ) {
                                    Text(
                                        text =
                                            if (isSelected)
                                                "Added"
                                            else
                                                "+ Add",
                                        color = Color.White,
                                        fontWeight = FontWeight.SemiBold,
                                        style = MaterialTheme.typography.bodyMedium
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

@Preview(showBackground = true)
@Composable
fun CartOptionSelectionPreview() {
    CartOptionSelection(
        navController = rememberNavController()
    )
}