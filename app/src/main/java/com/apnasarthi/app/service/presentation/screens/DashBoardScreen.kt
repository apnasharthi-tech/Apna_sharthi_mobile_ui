package com.apnasarthi.app.service.presentation.screens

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
import com.apnasarthi.app.service.domain.model.HomeCategory
import com.apnasarthi.app.service.domain.model.ServiceBanner
import com.apnasarthi.app.service.presentation.components.BottomNavigationBar
import com.apnasarthi.app.service.presentation.components.BrandFooter
import com.apnasarthi.app.service.presentation.components.DashboardHeaderSection
import com.apnasarthi.app.service.presentation.components.DashboardSearchBar
import com.apnasarthi.app.service.presentation.components.NetworkDialog
import com.apnasarthi.app.service.presentation.components.OrderSuccessBottomSheet
import com.apnasarthi.app.service.presentation.components.ServiceCategoryGrid
import com.apnasarthi.app.service.presentation.components.ServiceSliderCard
import com.apnasarthi.app.service.presentation.navigation.Screen
import com.apnasarthi.app.service.presentation.viewmodels.OrderViewModel
import com.apnasarthi.app.service.utils.NetworkMonitor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.apnasarthi.app.service.R
import com.apnasarthi.app.service.domain.model.SupportAgent
import com.apnasarthi.app.service.presentation.components.SupportDialog
import com.apnasarthi.app.service.utils.isHindiHelper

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
            1,
            stringResource(R.string.transport_services),
            stringResource(R.string.fast_and_safe_ride),
            "https://images.pexels.com/photos/11449516/pexels-photo-11449516.jpeg?_gl=1*1sdr479*_ga*MTAwMTQ4NzkuMTc3OTEwNDMzMg..*_ga_8JE65Q40S6*czE3NzkxMDY4MjQkbzIkZzEkdDE3NzkxMDcwMTQkajU5JGwwJGgw",
            Color(0xFF0F5A3D)
        ), ServiceBanner(
            2,
            stringResource(R.string.order_essentials),
            stringResource(R.string.grocery_dele),
            "https://images.pexels.com/photos/33427409/pexels-photo-33427409.jpeg?_gl=1*15xjlnr*_ga*MTAwMTQ4NzkuMTc3OTEwNDMzMg..*_ga_8JE65Q40S6*czE3NzkxMDY4MjQkbzIkZzEkdDE3NzkxMDcxMTgkajYwJGwwJGgw",
            Color(0xFF1E88E5)
        ), ServiceBanner(
            3,
            stringResource(R.string.book_services),
            stringResource(R.string.book_service_msg),
            "https://images.pexels.com/photos/11444459/pexels-photo-11444459.jpeg?_gl=1*skma23*_ga*MTAwMTQ4NzkuMTc3OTEwNDMzMg..*_ga_8JE65Q40S6*czE3NzkxMDY4MjQkbzIkZzEkdDE3NzkxMDcxOTkkajU5JGwwJGgw",
            Color(0xFFFF8F00)
        ), ServiceBanner(
            4,
            stringResource(R.string.sell_products),
            stringResource(R.string.sell_prod_msg),
            "https://images.pexels.com/photos/14883250/pexels-photo-14883250.jpeg?_gl=1*1pinlvq*_ga*MTAwMTQ4NzkuMTc3OTEwNDMzMg..*_ga_8JE65Q40S6*czE3NzkxMDY4MjQkbzIkZzEkdDE3NzkxMDcyODQkajU5JGwwJGgw",
            Color(0xFF8E24AA)
        ), ServiceBanner(
            5,
            stringResource(R.string.online_services),
            stringResource(R.string.online_services_msg),
            "https://images.pexels.com/photos/34776278/pexels-photo-34776278.jpeg?_gl=1*1f53y5r*_ga*MTAwMTQ4NzkuMTc3OTEwNDMzMg..*_ga_8JE65Q40S6*czE3NzkxMDY4MjQkbzIkZzEkdDE3NzkxMDczNzYkajMzJGwwJGgw",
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

    var showSupportDialog by remember { mutableStateOf(false) }
    val agent = if (isHindiHelper()) {
        SupportAgent(
            name = "विक्की विक्रांत लोव",
            email = "vickyvikrant98525@gmail.com",
            phone = "+91 8340756546",
            address = "ग्राम अंजनी, थाना जहानाबाद, पोस्ट बड़ा मंडी बिगहा, जहानाबाद, बिहार (पटना) - 804454, भारत"
        )
    } else {
        SupportAgent(
            name = "Vicky Vikrant Lov",
            email = "vickyvikrant98525@gmail.com",
            phone = "+91 8340756546",
            address = "Gram Anjani P S Jehanabad P O Bara Mandi Bigha Jehanabad Bihar Patna - 804454 Bihar - India"
        )
    }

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
                state = listState, contentPadding = PaddingValues(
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
                    ) { it ->
                        when (it) {
                            1 -> {
                                val bannerId = it
                                val baner = banners.firstOrNull { it.bannerId == bannerId }?.title
                                navController.currentBackStackEntry?.savedStateHandle?.set(
                                    "service_title",
                                    baner
                                )

                                navController.navigate(Screen.CartOption.route)
                            }

                            2 -> {
                                val bannerId = it
                                val baner = banners.firstOrNull { it.bannerId == bannerId }?.title
                                navController.currentBackStackEntry?.savedStateHandle?.set(
                                    "service_title",
                                    baner
                                )

                                navController.navigate(Screen.OrderEss.route)
                            }

                            3 -> {
                                val bannerId = it
                                val baner = banners.firstOrNull { it.bannerId == bannerId }?.title
                                navController.currentBackStackEntry?.savedStateHandle?.set(
                                    "service_title",
                                    baner
                                )

                                navController.navigate(Screen.CartOption.route)
                            }

                            4 -> {
                                val bannerId = it
                                val baner = banners.firstOrNull { it.bannerId == bannerId }?.title
                                navController.currentBackStackEntry?.savedStateHandle?.set(
                                    "service_title",
                                    baner
                                )

                                navController.navigate(Screen.CartOption.route)
                            }

                            5 -> {
                                val bannerId = it
                                val baner = banners.firstOrNull { it.bannerId == bannerId }?.title
                                navController.currentBackStackEntry?.savedStateHandle?.set(
                                    "service_title",
                                    baner
                                )

                                navController.navigate(Screen.CartOption.route)
                            }

                            else -> {}
                        }
                    }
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

                                7 -> {
                                    showSupportDialog = true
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

            SupportDialog(
                showSupportDialog, agent, { showSupportDialog = false }
            )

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