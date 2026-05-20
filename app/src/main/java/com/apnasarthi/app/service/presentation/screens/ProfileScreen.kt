package com.apnasarthi.app.service.presentation.screens

import android.app.Activity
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.apnasarthi.app.service.presentation.components.BrandFooter
import com.apnasarthi.app.service.presentation.components.NetworkDialog
import com.apnasarthi.app.service.presentation.navigation.Screen
import com.apnasarthi.app.service.utils.NetworkMonitor
import com.apnasarthi.app.service.R
import com.apnasarthi.app.service.utils.LanguageHelper
import com.apnasarthi.app.service.utils.isHindiHelper

@Composable
fun ProfileScreen(
    navController: NavController
) {

    val context = LocalContext.current
    val activity = context as? Activity
    var showLogoutDialog by remember { mutableStateOf(false) }

    val networkMonitor = remember { NetworkMonitor(context) }
    val isConnected by networkMonitor.isConnected.collectAsState()

    //NETWORK DIALOG
    if (!isConnected) {
        NetworkDialog(
            onRetry = {
                // manual refresh
                networkMonitor.checkNow()
            })
    }

    var showLanguageDialog by remember { mutableStateOf(false) }

    val menuItems = listOf(
        stringResource(R.string.account_settings) to Icons.Outlined.Person,
        stringResource(R.string.my_orders) to Icons.Outlined.ShoppingCart,
        stringResource(R.string.payment_methods) to Icons.Outlined.Wallet,
        stringResource(R.string.privacy_policy) to Icons.Outlined.Lock,
        stringResource(R.string.language) to Icons.Outlined.Language,
        stringResource(R.string.logout) to Icons.Outlined.ExitToApp
    )

    val toastMessages = listOf(
        stringResource(R.string.account_settings_clicked),
        stringResource(R.string.my_orders_clicked),
        stringResource(R.string.payment_methods_clicked),
        stringResource(R.string.privacy_policy_clicked),
        stringResource(R.string.language_clicked),
        stringResource(R.string.logout_clicked)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .background(Color(0xFFF6F7F9))
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        // TOP BAR
        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(
                imageVector = Icons.Outlined.ArrowBack,
                contentDescription = stringResource(R.string.back),
                tint = Color(0xFF111827),
                modifier = Modifier
                    .size(26.dp)
                    .clickable { navController.popBackStack() })

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = stringResource(R.string.profile),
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
                modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically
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
                        text = stringResource(R.string.user),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF111827)
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = "user@email.com", fontSize = 13.sp, color = Color(0xFF6B7280)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = stringResource(R.string.my_setting),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6B7280)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // MENU
        val logout = stringResource(R.string.logout)
        val language = stringResource(R.string.language)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            menuItems.forEachIndexed { index, item ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (item.first == logout) {
                                showLogoutDialog = true
                            } else if (item.first == language) {
                                showLanguageDialog = true
                            } else {
                                Toast.makeText(
                                    context, toastMessages[index], Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    shadowElevation = 1.dp
                ) {

                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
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
                        text = stringResource(R.string.confirm_logout),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF111827)
                    )
                },

                text = {
                    Text(
                        text = stringResource(R.string.logout_msg),
                        fontSize = 14.sp,
                        color = Color(0xFF6B7280)
                    )
                },

                confirmButton = {
                    TextButton(
                        onClick = {

                            showLogoutDialog = false

                            // OPTIONAL (IMPORTANT in real apps)
                            // userPreferences.clearSession()

                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                                launchSingleTop = true
                            }
                        }) {
                        Text(
                            text = stringResource(R.string.logout),
                            color = Color(0xFFDC2626),
                            fontWeight = FontWeight.Bold
                        )
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = { showLogoutDialog = false }) {
                        Text(
                            text = stringResource(R.string.cancel),
                            color = Color(0xFF0F5A3D),
                            fontWeight = FontWeight.Medium
                        )
                    }
                })
        }

        if (showLanguageDialog) {

            AlertDialog(onDismissRequest = { showLanguageDialog = false }, title = {
                Text(text = stringResource(R.string.language))
            }, text = {
                Column {

                    Text(
                        text = stringResource(R.string.select_language), color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // English
                    Text(
                        text = stringResource(R.string.english),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (isHindiHelper()) {
                                    showLanguageDialog = false

                                    activity?.let {
                                        LanguageHelper.changeLanguage(it, "en")
                                    }
                                } else {
                                    Toast.makeText(
                                        activity,
                                        "English is already selected",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                            .padding(12.dp))

                    // Hindi
                    Text(
                        text = stringResource(R.string.hindi),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (!isHindiHelper()) {
                                    showLanguageDialog = false

                                    activity?.let {
                                        LanguageHelper.changeLanguage(it, "hi")
                                    }
                                } else {
                                    Toast.makeText(
                                        activity,
                                        "हिंदी पहले से ही चयनित है",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                            .padding(12.dp))
                }
            }, confirmButton = {}, dismissButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text("Cancel")
                }
            })
        }

        BrandFooter()
    }
}
//
//@Preview(showBackground = true)
//@Composable
//fun ProfileScreenPreview() {
//    ProfileScreen(navController = rememberNavController())
//}