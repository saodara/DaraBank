package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.BankingTab
import com.dara.mobilebankingapp.ui.components.AnimatedClickableCard
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun MoreScreen(onOpenPage: (BankingTab) -> Unit) {
    val services = listOf(
        MoreService("QR payment", "Pay with QR", BankingTab.QrPay, Icons.Filled.QrCodeScanner),
        MoreService("Payees", "Saved recipients", BankingTab.Beneficiaries, Icons.Filled.PersonAdd),
        MoreService("Bills", "Pay utilities", BankingTab.Bills, Icons.AutoMirrored.Filled.ReceiptLong),
        MoreService("Loans", "Loan payments", BankingTab.Loans, Icons.Filled.AccountBalance),
        MoreService("Goals", "Savings progress", BankingTab.Goals, Icons.Filled.Savings),
        MoreService("History", "Transactions", BankingTab.History, Icons.Filled.History),
        MoreService("Alerts", "Notifications", BankingTab.Alerts, Icons.Filled.Notifications),
        MoreService("Locations", "Branches and ATMs", BankingTab.Locations, Icons.Filled.LocationOn),
        MoreService("Database", "Firebase sync", BankingTab.Database, Icons.Filled.Storage),
        MoreService("Support", "Help center", BankingTab.Support, Icons.Filled.SupportAgent),
        MoreService("Settings", "Profile and security", BankingTab.Settings, Icons.Filled.Settings),
    )

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { PageTitle("More banking services") }
        items(services) { service ->
            AnimatedClickableCard(
                onClick = { onOpenPage(service.destination) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = service.title,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(service.title, fontWeight = FontWeight.SemiBold)
                        Text(service.subtitle, color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open ${service.title}",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}

private data class MoreService(
    val title: String,
    val subtitle: String,
    val destination: BankingTab,
    val icon: ImageVector,
)
