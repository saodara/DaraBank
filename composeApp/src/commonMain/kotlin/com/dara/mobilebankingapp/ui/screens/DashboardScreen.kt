package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.NotificationItem
import com.dara.mobilebankingapp.domain.Transaction
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.ui.components.MetricCard
import com.dara.mobilebankingapp.ui.components.PageTitle
import com.dara.mobilebankingapp.ui.components.TransactionRow

@Composable
fun HomeScreen(
    balance: Double,
    transactions: List<Transaction>,
    notifications: List<NotificationItem>,
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item { AccountCard(balance) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                MetricCard("Available", formatCurrency(balance), Modifier.weight(1f))
                MetricCard("Unread alerts", notifications.count { it.unread }.toString(), Modifier.weight(1f))
            }
        }
        item { PageTitle("Recent activity") }
        items(transactions.take(3)) { transaction -> TransactionRow(transaction) }
    }
}

@Composable
private fun AccountCard(balance: Double) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Main Checking", color = MaterialTheme.colorScheme.onPrimaryContainer)
            Text(
                formatCurrency(balance),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Account **** 4829", color = MaterialTheme.colorScheme.onPrimaryContainer)
                Text("Active", color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
