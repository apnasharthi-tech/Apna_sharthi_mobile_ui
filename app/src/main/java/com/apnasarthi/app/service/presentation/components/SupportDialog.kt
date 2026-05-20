package com.apnasarthi.app.service.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.apnasarthi.app.service.domain.model.SupportAgent
import com.apnasarthi.app.service.utils.isHindiHelper
import com.apnasarthi.app.service.R

@Composable
fun SupportDialog(
    show: Boolean,
    agent: SupportAgent,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    var showCallConfirm by remember { mutableStateOf(false) }

    if (show) {

        Dialog(onDismissRequest = onDismiss) {

            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(10.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    // Header
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "S",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = stringResource(R.string.support),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = stringResource(R.string.support_text),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Divider(color = MaterialTheme.colorScheme.outlineVariant)

                    Spacer(modifier = Modifier.height(16.dp))

                    if (isHindiHelper()) {
                        // Info Section
                        SupportInfoRow("नाम", agent.name)
                        SupportInfoRow("ईमेल आईडी", agent.email)
                        SupportInfoRow("मोबाइल नंबर", agent.phone)
                        SupportInfoRow("पता", agent.address)
                    } else {
                        // Info Section
                        SupportInfoRow("Name", agent.name)
                        SupportInfoRow("Email", agent.email)
                        SupportInfoRow("Phone", agent.phone)
                        SupportInfoRow("Address", agent.address)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(stringResource(R.string.close))
                        }

                        Button(
                            onClick = {
                                showCallConfirm = true
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(stringResource(R.string.call_now))
                        }
                    }

                    if (showCallConfirm) {

                        AlertDialog(
                            onDismissRequest = { showCallConfirm = false },

                            title = {
                                Text(stringResource(R.string.confirm_call))
                            },

                            text = {
                                if (isHindiHelper()) {
                                    Text("क्या आप ${agent.name} को इस नंबर ${agent.phone} पर कॉल करना चाहते हैं?")
                                } else {
                                    Text("Do you want to call ${agent.name} at ${agent.phone}?")
                                }
                            },

                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        showCallConfirm = false

                                        val intent = Intent(Intent.ACTION_DIAL).apply {
                                            data = Uri.parse("tel:${agent.phone}")
                                        }
                                        context.startActivity(intent)
                                    }
                                ) {
                                    Text(
                                        stringResource(R.string.call),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            },

                            dismissButton = {
                                TextButton(
                                    onClick = { showCallConfirm = false }
                                ) {
                                    Text(stringResource(R.string.cancel))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}