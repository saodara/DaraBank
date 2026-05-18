package com.dara.mobilebankingapp.ui.shell

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.AuthSession
import com.dara.mobilebankingapp.domain.BankingTab

@Composable
fun BankingScaffold(
    session: AuthSession,
    darkMode: Boolean,
    selectedTab: BankingTab,
    eventMessage: String,
    onDarkModeChange: (Boolean) -> Unit,
    onLogout: () -> Unit,
    onTabSelected: (BankingTab) -> Unit,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding(),
    ) {
        TopBar(session, darkMode, onDarkModeChange, onLogout)
        EventBanner(eventMessage)
        Column(modifier = Modifier.weight(1f)) {
            Crossfade(
                targetState = selectedTab,
                animationSpec = tween(durationMillis = 180),
            ) {
                content()
            }
        }
        BankingBottomBar(selectedTab = selectedTab, onSelect = onTabSelected)
    }
}

@Composable
private fun EventBanner(message: String) {
    if (message.isBlank()) return

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        )
    }
}

@Composable
private fun TopBar(
    session: AuthSession,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onLogout: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text("Welcome, ${session.userName}", fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(
                "Secure session active",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 13.sp,
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Switch(checked = darkMode, onCheckedChange = onDarkModeChange)
            TextButton(onClick = onLogout) { Text("Logout") }
        }
    }
}

@Composable
private fun BankingBottomBar(selectedTab: BankingTab, onSelect: (BankingTab) -> Unit) {
    val primaryTabs = listOf(
        BankingTab.Home,
        BankingTab.Transfer,
        BankingTab.Cards,
        BankingTab.Insights,
        BankingTab.More,
    )

    NavigationBar {
        primaryTabs.forEach { tab ->
            NavigationBarItem(
                selected = if (selectedTab.isSecondaryPage) tab == BankingTab.More else selectedTab == tab,
                onClick = { onSelect(tab) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
            )
        }
    }
}

private val BankingTab.label: String
    get() = when (this) {
        BankingTab.Home -> "Home"
        BankingTab.Insights -> "Insights"
        BankingTab.Transfer -> "Transfer"
        BankingTab.QrPay -> "QR Pay"
        BankingTab.Beneficiaries -> "Payees"
        BankingTab.Cards -> "Cards"
        BankingTab.Bills -> "Bills"
        BankingTab.Loans -> "Loans"
        BankingTab.Goals -> "Goals"
        BankingTab.History -> "History"
        BankingTab.Alerts -> "Alerts"
        BankingTab.Locations -> "Locations"
        BankingTab.Database -> "Database"
        BankingTab.Support -> "Support"
        BankingTab.Settings -> "Settings"
        BankingTab.More -> "More"
    }

private val BankingTab.icon
    get() = when (this) {
        BankingTab.Home -> Icons.Filled.Home
        BankingTab.Transfer -> Icons.AutoMirrored.Filled.Send
        BankingTab.Cards -> Icons.Filled.CreditCard
        BankingTab.Insights -> Icons.Filled.Insights
        BankingTab.More -> Icons.Filled.MoreHoriz
        else -> Icons.Filled.MoreHoriz
    }

private val BankingTab.isSecondaryPage: Boolean
    get() = this !in setOf(BankingTab.Home, BankingTab.Transfer, BankingTab.Cards, BankingTab.Insights, BankingTab.More)
