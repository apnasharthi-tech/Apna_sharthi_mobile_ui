package com.example.apnasarthi.presentation.components

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCartCheckout
import androidx.compose.material.icons.outlined.CarRental
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apnasarthi.domain.model.EssentialItem
import com.example.apnasarthi.ui.theme.thirdGreen
import com.example.apnasarthi.utils.CommonUtils.riderDetailsMessage
import com.example.apnasarthi.R
import com.example.apnasarthi.utils.isHindiHelper

@Composable
fun CartBottomBar(
    title: String,
    total: Double,
    selectedList: List<EssentialItem>,
    isOpen: Boolean,
    onOpen: () -> Unit,
    onClose: () -> Unit,
    customerName: String,
    onNameChange: (String) -> Unit,
    customerPhone: String,
    onPhoneChange: (String) -> Unit,
    customerPickupAddress: String,
    customerDropAddress: String,
    customerAddress: String,
    onPickupAddressChange: (String) -> Unit,
    onDropAddressChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onPlaceOrder: (String) -> Unit
) {

    val isFormValid = if (title == stringResource(R.string.transport_services)) {
        customerName.isNotBlank() &&
                customerPhone.length == 10 &&
                customerPickupAddress.isNotBlank() &&
                customerDropAddress.isNotBlank() &&
                selectedList.isNotEmpty()
    } else {
        customerName.isNotBlank() &&
                customerPhone.length == 10 &&
                customerAddress.isNotBlank() &&
                selectedList.isNotEmpty()
    }

    val orderEss = stringResource(R.string.order_essentials)
    val onlineSer = stringResource(R.string.online_services)
    val transSer = stringResource(R.string.transport_services)

    Surface(
        tonalElevation = 10.dp,
        shadowElevation = 16.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = MaterialTheme.colorScheme.surface
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .heightIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // ================= COLLAPSED VIEW =================
            if (!isOpen) {
                if (title == transSer || title == onlineSer) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onOpen,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = thirdGreen
                            ),
                            enabled = selectedList.isNotEmpty(),
                        ) {
                            if (title == onlineSer) {
                                Icon(Icons.Outlined.TaskAlt, null)
                                Spacer(Modifier.width(6.dp))
                                Text(stringResource(R.string.ask_us))
                            } else {
                                Icon(Icons.Outlined.CarRental, null)
                                Spacer(Modifier.width(6.dp))
                                Text(stringResource(R.string.schedule_ride))
                            }
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column {
                            if (title == orderEss) {
                                Text(
                                    text = "₹$total ${stringResource(R.string.total)}",
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = "${selectedList.size} ${stringResource(R.string.items)}",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }

                        Button(
                            onClick = onOpen,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = thirdGreen
                            ),
                            enabled = selectedList.isNotEmpty(),
                        ) {
                            Icon(Icons.Outlined.ShoppingCart, null)
                            Spacer(Modifier.width(6.dp))
                            Text(stringResource(R.string.checkout))
                        }
                    }
                }
            }

            // ================= EXPANDED VIEW =================
            if (isOpen) {

                Spacer(Modifier.height(16.dp))

                CustomerDetailsCard(
                    title = title,
                    customerName = customerName,
                    onNameChange = onNameChange,
                    customerPhone = customerPhone,
                    onPhoneChange = onPhoneChange,
                    customerPickupAddress = customerPickupAddress,
                    customerDropAddress = customerDropAddress,
                    customerAddress = customerAddress,
                    onPickupAddressChange = onPickupAddressChange,
                    onDropAddressChange = onDropAddressChange,
                    onAddressChange = onAddressChange
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (title == transSer) {
                            onPlaceOrder(
                                riderDetailsMessage(
                                    customerName,
                                    customerPhone,
                                    if (isHindiHelper()) "सवारी" else "Ride",
                                    customerPickupAddress,
                                    customerDropAddress,
                                    orderId = "ORD-${(1000..9999).random()}",
                                    isHindiHelper()
                                )
                            )
                        } else {
                            val message = buildString {
                                if (isHindiHelper()) {

                                    append("🛒 *ऑर्डर कन्फर्मेशन रिक्वेस्ट FOR ( $title )*\n")
                                    append("══════════════════════\n\n")

                                    append("👤 *ग्राहक विवरण*\n")
                                    append("• नाम    : $customerName\n")
                                    append("• फोन   : $customerPhone\n")
                                    append("• पता : $customerAddress\n\n")

                                    append("*ApnaSarthi* चुनने के लिए धन्यवाद ️\n")
                                    append("कृपया नीचे आपके ऑर्डर का विवरण देखें।\n\n")

                                    append("📦 *ऑर्डर जानकारी*\n")
                                    append("• स्थिति   : पुष्टि की प्रतीक्षा में\n\n")

                                    append("🧾 *ऑर्डर रसीद*\n")
                                    append("──────────────────────\n")

                                    selectedList.forEach { item ->
                                        if (title == orderEss) {
                                            append("• ${item.name} ×1 ₹${item.price}\n")
                                        } else {
                                            append("• ${item.name}\n")
                                        }
                                    }

                                    append("──────────────────────\n")

                                    if (title == orderEss) {
                                        append("💰 *कुल राशि: ₹$total*\n")
                                        append("══════════════════════\n\n")
                                    }

                                    append("कृपया ऑर्डर कन्फर्म करें और डिलीवरी विवरण साझा करें।\n\n")

                                    append("धन्यवाद,\n")
                                    append("*ApnaSarthi टीम*")

                                } else {

                                    append("🛒 *ORDER CONFIRMATION REQUEST FOR ( $title )*\n")
                                    append("══════════════════════\n\n")

                                    append("👤 *Customer Details*\n")
                                    append("• Name    : $customerName\n")
                                    append("• Phone   : $customerPhone\n")
                                    append("• Address : $customerAddress\n\n")

                                    append("Thank you for choosing *ApnaSarthi* ️\n")
                                    append("Please find your order details below.\n\n")

                                    append("📦 *Order Information*\n")
                                    append("• Status   : Awaiting Confirmation\n\n")

                                    append("🧾 *ORDER RECEIPT*\n")
                                    append("──────────────────────\n")

                                    selectedList.forEach { item ->
                                        if (title == orderEss) {
                                            append("• ${item.name} ×1 ₹${item.price}\n")
                                        } else {
                                            append("• ${item.name}\n")
                                        }
                                    }

                                    append("──────────────────────\n")

                                    if (title == orderEss) {
                                        append("💰 *Grand Total: ₹$total*\n")
                                        append("══════════════════════\n\n")
                                    }

                                    append("Kindly confirm the order and share delivery details.\n\n")

                                    append("Thank you,\n")
                                    append("*ApnaSarthi Team*")
                                }
                            }
                            onPlaceOrder(message)
                        }
                    },
                    enabled = isFormValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF25D366)
                    )
                ) {
                    Icon(Icons.Default.ShoppingCartCheckout, null)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.place_order_on_whatsApp))
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.confirmation_on_whatsApp),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartBottomBarPreview() {

    val dummyItems = listOf(
        EssentialItem("Tomato", 20.0, "2"),
        EssentialItem("Potato", 15.0, "3")
    )

    var open by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var pickUpAddress by remember { mutableStateOf("") }
    var dropAddress by remember { mutableStateOf("") }

    CartBottomBar(
        "",
        total = 100.0,
        selectedList = dummyItems,
        isOpen = open,
        onOpen = { open = true },
        onClose = { open = false },
        customerName = name,
        onNameChange = { name = it },
        customerPhone = phone,
        onPhoneChange = { phone = it },
        customerPickupAddress = pickUpAddress,
        customerDropAddress = dropAddress,
        customerAddress = address,
        onAddressChange = { address = it },
        onPickupAddressChange = { pickUpAddress = it },
        onDropAddressChange = { dropAddress = it },
        onPlaceOrder = {}
    )
}