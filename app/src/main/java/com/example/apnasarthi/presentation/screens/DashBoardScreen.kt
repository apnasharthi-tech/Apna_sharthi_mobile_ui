package com.example.apnasarthi.presentation.screens

import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.domain.model.HomeCategory
import com.example.apnasarthi.domain.model.ServiceBanner
import com.example.apnasarthi.presentation.components.BottomNavigationBar
import com.example.apnasarthi.presentation.components.BrandFooter
import com.example.apnasarthi.presentation.components.DashboardHeaderSection
import com.example.apnasarthi.presentation.components.DashboardSearchBar
import com.example.apnasarthi.presentation.components.NetworkDialog
import com.example.apnasarthi.presentation.components.OrderSuccessBottomSheet
import com.example.apnasarthi.presentation.components.ServiceCategoryGrid
import com.example.apnasarthi.presentation.components.ServiceSliderCard
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.presentation.viewmodels.OrderViewModel
import com.example.apnasarthi.utils.NetworkMonitor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.apnasarthi.R

@Composable
fun DashBoardScreen(navController: NavController) {

    val orderViewModel: OrderViewModel = viewModel()
    val context = LocalContext.current

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    var backPressedOnce by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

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

    val pressBackAgain = stringResource(R.string.prees_back_again)
    val exit = stringResource(R.string.exit)

    BackHandler {
        if (backPressedOnce) {
            (context as? ComponentActivity)?.finish()
        } else {
            backPressedOnce = true

            scope.launch {
                snackbarHostState.showSnackbar(
                    message = pressBackAgain,
                    actionLabel = exit,
                    duration = SnackbarDuration.Short
                )
            }

            scope.launch {
                delay(1500)
                backPressedOnce = false
            }
        }
    }

    var searchText by remember { mutableStateOf(TextFieldValue("")) }

    val sampleCategories = listOf(
        HomeCategory(1, stringResource(R.string.order_essentials), Icons.Outlined.Home),
        HomeCategory(2, stringResource(R.string.farming_support), Icons.Outlined.SupportAgent),
        HomeCategory(3, stringResource(R.string.book_services), Icons.Outlined.DirectionsCar),
        HomeCategory(4, stringResource(R.string.transport_services), Icons.Outlined.Wallet),
        HomeCategory(5, stringResource(R.string.sell_products), Icons.Outlined.AccountCircle),
        HomeCategory(6, stringResource(R.string.online_services), Icons.Outlined.DirectionsCar),
        HomeCategory(7, stringResource(R.string.help_support), Icons.Outlined.SupportAgent)
    )

    val banners = listOf(
        ServiceBanner(
            stringResource(R.string.transport_services),
            stringResource(R.string.fast_and_safe_ride),
            "https://images.pexels.com/photos/210182/pexels-photo-210182.jpeg",
            Color(0xFF0F5A3D)
        ), ServiceBanner(
            stringResource(R.string.order_essentials),
            stringResource(R.string.grocery_dele),
            "https://images.pexels.com/photos/264636/pexels-photo-264636.jpeg",
            Color(0xFF1E88E5)
        ), ServiceBanner(
            stringResource(R.string.book_services),
            stringResource(R.string.book_service_msg),
            "https://images.pexels.com/photos/4239146/pexels-photo-4239146.jpeg",
            Color(0xFFFF8F00)
        ), ServiceBanner(
            stringResource(R.string.sell_products),
            stringResource(R.string.sell_prod_msg),
            "https://images.pexels.com/photos/264547/pexels-photo-264547.jpeg",
            Color(0xFF8E24AA)
        ), ServiceBanner(
            stringResource(R.string.online_services),
            stringResource(R.string.online_services_msg),
            "https://images.pexels.com/photos/3184291/pexels-photo-3184291.jpeg",
            Color(0xFF3D9B66)
        )
    )

    val filteredCategories = remember(searchText.text) {
        if (searchText.text.isBlank()) {
            sampleCategories
        } else {
            sampleCategories.filter {
                it.title.contains(searchText.text, ignoreCase = true)
            }
        }
    }

    var selectedIndex by remember { mutableStateOf(0) }
    var spotlightIndex by remember { mutableStateOf(-1) }

    // SECTION INDEX
    val HOME = 0
    val SERVICES = 3

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (orderViewModel.orderPlaced) {
                OrderSuccessBottomSheet(
                    orderId = orderViewModel.orderId, onDismiss = {
                        orderViewModel.resetOrder()
                    })
            }
        }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .background(Color(0xFFF4F7F5))
        ) {

            LazyColumn(
                state = listState, overscrollEffect = null, contentPadding = PaddingValues(
                    start = 20.dp, end = 20.dp, top = 18.dp, bottom = 100.dp
                ), verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // HEADER (ALWAYS VISIBLE)
                item {
                    DashboardHeaderSection(stringResource(R.string.user)) {
                        // remove spotlight if any
                        spotlightIndex = -1

                        navController.navigate(Screen.Profile.route) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }

                // SEARCH BAR (NORMAL)
                item {
                    DashboardSearchBar(
                        value = searchText, onValueChange = { searchText = it })
                }

                // SLIDER
                item {
                    ServiceSliderCard(
                        title = stringResource(R.string.quick_service), banners = banners
                    )
                }

                // SERVICES GRID (FILTERED)
                item {
                    val toastMsg = stringResource(R.string.working)
                    ServiceCategoryGrid(
                        title = stringResource(R.string.services),
                        categories = filteredCategories,
                        onClick = { category ->
                            when (category.catId) {
                                1 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.OrderEss.route)
                                }

                                2 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.CartOption.route)
                                }

                                3 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.CartOption.route)
                                }

                                4 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.CartOption.route)
                                }

                                5 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.CartOption.route)
                                }

                                6 -> {
                                    navController.currentBackStackEntry?.savedStateHandle?.set(
                                        "service_title",
                                        category.title
                                    )

                                    navController.navigate(Screen.CartOption.route)
                                }

                                else -> {
                                    Toast.makeText(
                                        context,
                                        toastMsg,
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        })
                }

                //BOTTOM DESIGN LAYER
                item {
                    BrandFooter()
                }
            }

            // GREY OVERLAY (SPOTLIGHT MODE)
            if (spotlightIndex != -1) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.60f))
                )
            }

            // FLOATING FOCUSED SERVICES SECTION
            if (spotlightIndex == SERVICES) {

                Box(
                    modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) {

                    Column(
                        modifier = Modifier
                            .padding(horizontal = 20.dp)
                            .background(
                                Color.White, RoundedCornerShape(24.dp)
                            )
                            .padding(16.dp)
                    ) {

                        ServiceCategoryGrid(
                            title = stringResource(R.string.services),
                            categories = filteredCategories,
                            onClick = {})
                    }
                }
            }

            // BOTTOM BAR (FIXED)
            BottomNavigationBar(
                modifier = Modifier.align(Alignment.BottomCenter),
                selectedIndex = selectedIndex,
                onItemClick = { index ->

                    selectedIndex = index

                    scope.launch {

                        when (index) {

                            0 -> {
                                spotlightIndex = -1
                                listState.animateScrollToItem(0)
                            }

                            1 -> {
                                listState.animateScrollToItem(SERVICES)

                                spotlightIndex = SERVICES

                                delay(800)

                                spotlightIndex = -1
                            }

                            3 -> {
                                // remove spotlight if any
                                spotlightIndex = -1

                                navController.navigate(Screen.Profile.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    }
                })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashBoardScreenPreview() {
    DashBoardScreen(navController = rememberNavController())
}