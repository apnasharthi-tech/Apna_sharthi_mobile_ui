package com.example.apnasarthi.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.presentation.components.BrandFooter
import com.example.apnasarthi.presentation.components.NetworkDialog
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.utils.NetworkMonitor

@Composable
fun ProfileScreen(
    navController: NavController
) {

    val context = LocalContext.current
    var showLogoutDialog by remember { mutableStateOf(false) }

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

    val menuItems = listOf(
        "Account Settings" to Icons.Outlined.Person,
        "My Orders" to Icons.Outlined.ShoppingCart,
        "Payment Methods" to Icons.Outlined.Wallet,
        "Support" to Icons.Outlined.SupportAgent,
        "Privacy Policy" to Icons.Outlined.Lock,
        "Logout" to Icons.Outlined.ExitToApp
    )

    val toastMessages = listOf(
        "Account Settings Clicked",
        "My Orders Clicked",
        "Payment Methods Clicked",
        "Support Clicked",
        "Privacy Policy Clicked",
        "Logout Clicked"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(Color(0xFFF6F7F9))
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        // TOP BAR
        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(
                imageVector = Icons.Outlined.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFF111827),
                modifier = Modifier
                    .size(26.dp)
                    .clickable { navController.popBackStack() }
            )

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = "Profile",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF111827)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // USER CARD
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = Color.White,
            shadowElevation = 2.dp
        ) {

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0F5A3D)),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "U",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {

                    Text(
                        text = "User",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF111827)
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = "user@email.com",
                        fontSize = 13.sp,
                        color = Color(0xFF6B7280)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Settings",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6B7280)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // MENU
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            menuItems.forEachIndexed { index, item ->

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (item.first == "Logout") {
                                showLogoutDialog = true
                            } else {
                                Toast.makeText(
                                    context,
                                    toastMessages[index],
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    shadowElevation = 1.dp
                ) {

                    Row(
                        modifier = Modifier
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = item.second,
                            contentDescription = null,
                            tint = Color(0xFF0F5A3D),
                            modifier = Modifier.size(22.dp)
                        )

                        Spacer(modifier = Modifier.width(14.dp))

                        Text(
                            text = item.first,
                            fontSize = 14.sp,
                            color = Color(0xFF111827),
                            modifier = Modifier.weight(1f)
                        )

                        Icon(
                            imageVector = Icons.Outlined.ChevronRight,
                            contentDescription = null,
                            tint = Color(0xFF9CA3AF),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        if (showLogoutDialog) {

            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.White,

                title = {
                    Text(
                        text = "Confirm Logout",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF111827)
                    )
                },

                text = {
                    Text(
                        text = "You will be signed out of your account. Do you want to continue?",
                        fontSize = 14.sp,
                        color = Color(0xFF6B7280)
                    )
                },

                confirmButton = {
                    TextButton(
                        onClick = {

                            showLogoutDialog = false

                            // 🔥 OPTIONAL (IMPORTANT in real apps)
                            // userPreferences.clearSession()

                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    ) {
                        Text(
                            text = "Logout",
                            color = Color(0xFFDC2626),
                            fontWeight = FontWeight.Bold
                        )
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = { showLogoutDialog = false }
                    ) {
                        Text(
                            text = "Cancel",
                            color = Color(0xFF0F5A3D),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            )
        }

        BrandFooter()
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(navController = rememberNavController())
}