package com.example.apnasarthi.presentation.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCartCheckout
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.domain.model.CartItem
import com.example.apnasarthi.presentation.components.CartItemCard
import com.example.apnasarthi.presentation.components.CustomerDetailsCard
import com.example.apnasarthi.presentation.components.NetworkDialog
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.presentation.viewmodels.OrderViewModel
import com.example.apnasarthi.ui.theme.*
import com.example.apnasarthi.utils.CommonUtils
import com.example.apnasarthi.utils.NetworkMonitor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavController) {

    val title = navController
        .previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("service_title")
        ?: "Order Essentials"

    val orderViewModel: OrderViewModel = viewModel()

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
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

    val navBackStackEntry = navController.previousBackStackEntry
    var orderId by remember { mutableStateOf("") }

    val items = navBackStackEntry
        ?.savedStateHandle
        ?.get<List<CartItem>>("cart_items") ?: emptyList()

    val total = navBackStackEntry
        ?.savedStateHandle
        ?.get<Double>("cart_total") ?: 0.0

    var customerName by remember { mutableStateOf("") }
    var customerPhone by remember { mutableStateOf("") }
    var customerAddress by remember { mutableStateOf("") }
    var customerPickupAddress by remember { mutableStateOf("") }
    var customerDropAddress by remember { mutableStateOf("") }

    val isFormValid =
        customerName.isNotBlank() &&
                customerPhone.isNotBlank() &&
                customerAddress.isNotBlank() &&
                customerPhone.length >= 10

    Scaffold(
        containerColor = Background,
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
                            text = "Checkout",
                            color = TextPrimary,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        },

        // ---------------- BOTTOM CART BAR ----------------
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 20.dp,
                shadowElevation = 12.dp,
                shape = RoundedCornerShape(
                    topStart = 32.dp,
                    topEnd = 32.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .imePadding()
                        .heightIn(max = 600.dp)
                        .verticalScroll(rememberScrollState())
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 18.dp)
                ) {

                    // HEADER SECTION
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Green Icon Circle
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .background(
                                    Color(0x1425D366),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.ShoppingCartCheckout,
                                contentDescription = null,
                                tint = Color(0xFF25D366),
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "Ready to Place Order",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = "Fast confirmation via WhatsApp",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Total Card
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHighest
                        ) {

                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                ),
                                horizontalAlignment = Alignment.End
                            ) {

                                Text(
                                    text = "TOTAL",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Text(
                                    text = "₹$total",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // INFO CARD
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFFF6F7F9)
                    ) {

                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(
                                        Color(0x1425D366),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = "✓",
                                    color = Color(0xFF25D366),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {

                                Text(
                                    text = "Secure Order Confirmation",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Your order details will be shared on WhatsApp and confirmed instantly by our team.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    // MAIN BUTTON
                    Button(
                        onClick = {
                            // Generate Order ID
                            orderId = "ORD-${(1000..9999).random()}"

                            // 2. Save state for dashboard
                            orderViewModel.markOrderPlaced(orderId)

                            val phone = CommonUtils.phone

                            val message = buildString {

                                append("🛒 *ORDER CONFIRMATION REQUEST FOR ( $title )*\n")
                                append("══════════════════════\n\n")

                                // CUSTOMER DETAILS (NEW)
                                append("👤 *Customer Details*\n")
                                append("• Name    : $customerName\n")
                                append("• Phone   : $customerPhone\n")
                                append("• Address : $customerAddress\n\n")

                                // Header
                                append("Thank you for choosing *ApnaSarthi* ️\n")
                                append("Please find your order details below.\n\n")

                                // Order Info
                                append("📦 *Order Information*\n")
                                append("• Order ID : $orderId\n")
                                append("• Status   : Awaiting Confirmation\n\n")

                                // Receipt Header
                                append("🧾 *ORDER RECEIPT*\n")
                                append("──────────────────────\n")

                                // Items
                                items.forEach { item ->

                                    val itemTotal = item.price * item.quantity

                                    append(
                                        item.name.take(14).padEnd(16) +
                                                "${item.quantity}x".padEnd(6) +
                                                "₹$itemTotal\n"
                                    )
                                }

                                append("──────────────────────\n")

                                // Total
                                append(
                                    "*${"Grand Total".padEnd(22)}₹$total*\n"
                                )

                                append("══════════════════════\n\n")

                                // Footer
                                append("Kindly confirm the order and share delivery details.\n\n")

                                append("Thank you,\n")
                                append("*ApnaSarthi Team*")
                            }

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
                        },
                        enabled = isFormValid,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF25D366)
                        )
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.ShoppingCartCheckout,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = "Place Order via WhatsApp",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // TRUST TEXT
                    Text(
                        text = "100% secure & instant order confirmation",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF5F6F8))
                .verticalScroll(rememberScrollState())
        ) {

            Spacer(Modifier.height(12.dp))

            // CART SECTION
            Text(
                text = "Your Cart",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            CartItemCard(items = items)

            Spacer(modifier = Modifier.height(24.dp))

            // CUSTOMER DETAILS CARD
            CustomerDetailsCard(
                title = title,
                customerName = customerName,
                onNameChange = { customerName = it },

                customerPhone = customerPhone,
                onPhoneChange = { customerPhone = it },
                customerPickupAddress = customerPickupAddress,
                customerDropAddress = customerDropAddress,
                customerAddress = customerAddress,
                onPickupAddressChange = { customerPickupAddress = it },
                onDropAddressChange = { customerDropAddress = it },
                onAddressChange = { customerAddress = it }
            )

            Spacer(modifier = Modifier.height(120.dp))

        }
    }

}

@Preview(showBackground = true)
@Composable
fun CheckoutScreenPreview() {
    CheckoutScreen(
        navController = rememberNavController()
    )
}