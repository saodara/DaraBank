package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.FirebaseBankingStore
import com.dara.mobilebankingapp.domain.FirebaseSyncPayload
import com.dara.mobilebankingapp.domain.NotificationItem
import com.dara.mobilebankingapp.domain.Transaction
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun DatabaseScreen(
    userId: String,
    payload: FirebaseSyncPayload,
    onStatusChange: (String) -> Unit,
    onRestore: (FirebaseSyncPayload) -> Unit,
) {
    val store = remember(userId) { FirebaseBankingStore(userId) }
    var status by remember { mutableStateOf("Ready to sync") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Database") }
        item {
            Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Column(
                    Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(Icons.Filled.CloudSync, contentDescription = "Database sync", tint = MaterialTheme.colorScheme.primary)
                    Text("Firebase Firestore", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(
                        "Sync balance, transactions, and notifications to your Firebase database.",
                        color = MaterialTheme.colorScheme.secondary,
                        fontSize = 13.sp,
                    )
                    Button(
                        onClick = {
                            status = "Syncing..."
                            onStatusChange(status)
                            store.saveSnapshot(payload) { result ->
                                status = result
                                onStatusChange(result)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Sync to Firebase")
                    }

                    Button(
                        onClick = {
                            status = "Loading..."
                            onStatusChange(status)
                            store.loadSnapshot { result ->
                                if (result != null) {
                                    onRestore(result)
                                    status = "Data restored"
                                    onStatusChange(status)
                                } else {
                                    status = "Restore failed (no data)"
                                    onStatusChange(status)
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Restore from Firebase")
                    }
                    Text(status, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item {
            DatabasePreview(
                transactions = payload.transactions,
                notifications = payload.notifications,
            )
        }
    }
}

@Composable
private fun DatabasePreview(
    transactions: List<Transaction>,
    notifications: List<NotificationItem>,
) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Data included", fontWeight = FontWeight.SemiBold)
            Text("${transactions.size} transactions", color = MaterialTheme.colorScheme.secondary)
            Text("${notifications.size} notifications", color = MaterialTheme.colorScheme.secondary)
        }
    }
}
