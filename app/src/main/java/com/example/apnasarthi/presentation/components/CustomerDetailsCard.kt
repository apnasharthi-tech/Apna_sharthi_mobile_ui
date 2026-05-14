package com.example.apnasarthi.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomerDetailsCard(
    title: String,
    customerName: String,
    onNameChange: (String) -> Unit,
    customerPhone: String,
    onPhoneChange: (String) -> Unit,
    customerPickupAddress: String,
    customerDropAddress: String,
    customerAddress: String,
    onPickupAddressChange: (String) -> Unit,
    onDropAddressChange: (String) -> Unit,
    onAddressChange: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        // TITLE
        Text(
            text = "Customer Details",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "We will use this information for delivery",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(18.dp))

        // NAME
        AppTextField(
            value = customerName,
            onValueChange = onNameChange,
            label = "Full Name",
            placeholder = "Enter your name"
        )

        Spacer(modifier = Modifier.height(14.dp))

        // PHONE
        AppTextField(
            value = customerPhone,
            onValueChange = onPhoneChange,
            label = "Phone Number",
            placeholder = "Enter mobile number",
            isNumberOnly = true
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (title == "Transport Services") {
            // Pickup ADDRESS
            AppTextField(
                value = customerPickupAddress ?: "",
                onValueChange = onPickupAddressChange,
                label = "Pickup Address",
                placeholder = "House no, street, city, pincode",
                singleLine = false,
                minLines = 3
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Drop ADDRESS
            AppTextField(
                value = customerDropAddress ?: "",
                onValueChange = onDropAddressChange,
                label = "Drop Address",
                placeholder = "House no, street, city, pincode",
                singleLine = false,
                minLines = 3
            )

            Spacer(modifier = Modifier.height(14.dp))

        } else {
            // ADDRESS
            AppTextField(
                value = customerAddress ?: "",
                onValueChange = onAddressChange,
                label = "Delivery Address",
                placeholder = "House no, street, city, pincode",
                singleLine = false,
                minLines = 3
            )

            Spacer(modifier = Modifier.height(14.dp))

        }

        // SMALL INFO TEXT (NO CARD)
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color(0xFF25D366),
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "Your data is safe and used only for order confirmation",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomerDetailsCardPreview() {

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var pickupAddress by remember { mutableStateOf("") }
    var dropAddress by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    MaterialTheme {

        CustomerDetailsCard(
            title = "",
            customerName = name,
            onNameChange = { name = it },
            customerPhone = phone,
            onPhoneChange = { phone = it },
            customerPickupAddress = pickupAddress,
            customerDropAddress = dropAddress,
            customerAddress = address,
            onPickupAddressChange = { pickupAddress = it },
            onDropAddressChange = { dropAddress = it },
            onAddressChange = { address = it }
        )
    }
}