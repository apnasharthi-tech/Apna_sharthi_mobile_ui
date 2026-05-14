package com.example.apnasarthi.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apnasarthi.domain.model.CartItem

@Composable
fun CartItemCard(
    items: List<CartItem>
) {
    val total = items.sumOf { it.price * it.quantity }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF8F9FB))
            .padding(20.dp)
    ) {

        // HEADER
        Text(
            text = "Order Summary",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF111827)
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "${items.size} items in your order",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )

        Spacer(Modifier.height(18.dp))

        Divider(color = Color(0xFFE5E7EB))
        Spacer(Modifier.height(12.dp))

        // COLUMN HEADER
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Item",
                modifier = Modifier.weight(1f),
                color = Color(0xFF6B7280),
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Qty",
                modifier = Modifier.width(50.dp),
                color = Color(0xFF6B7280),
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Price",
                modifier = Modifier.width(90.dp),
                color = Color(0xFF6B7280),
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(10.dp))
        Divider(color = Color(0xFFE5E7EB))
        Spacer(Modifier.height(10.dp))

        // ITEMS
        items.forEach { item ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = item.name,
                    modifier = Modifier.weight(1f),
                    color = Color(0xFF111827),
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "x${item.quantity}",
                    modifier = Modifier.width(50.dp),
                    color = Color(0xFF6B7280)
                )

                Text(
                    text = "₹${item.price * item.quantity}",
                    modifier = Modifier.width(90.dp),
                    color = Color(0xFF111827),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(14.dp))
        Divider(color = Color(0xFFE5E7EB))
        Spacer(Modifier.height(14.dp))

        // TOTAL SECTION (modern highlight)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Total Amount",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827)
            )

            Text(
                text = "₹$total",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF16A34A)
            )
        }

        Spacer(Modifier.height(16.dp))

        // FOOTER NOTE
        Text(
            text = "Prices include all applicable taxes",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OrderSummaryBoxPreview() {

    val sampleItems = listOf(
        CartItem("Aloo Paratha", 20.0, 1),
        CartItem("Puri Sabji", 50.0, 1),
        CartItem("Dal Fry", 40.0, 1),
        CartItem("Sabji", 40.0, 1)
    )

    CartItemCard(items = sampleItems)
}