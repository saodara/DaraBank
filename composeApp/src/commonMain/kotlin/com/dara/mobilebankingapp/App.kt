package com.dara.mobilebankingapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dara.mobilebankingapp.domain.AuthSession
import com.dara.mobilebankingapp.domain.BankingTab
import com.dara.mobilebankingapp.domain.NotificationItem
import com.dara.mobilebankingapp.domain.rememberBankingAppState
import com.dara.mobilebankingapp.ui.screens.AuthScreen
import com.dara.mobilebankingapp.ui.screens.BeneficiariesScreen
import com.dara.mobilebankingapp.ui.screens.BillPaymentScreen
import com.dara.mobilebankingapp.ui.screens.CardManagementScreen
import com.dara.mobilebankingapp.ui.screens.DatabaseScreen
import com.dara.mobilebankingapp.ui.screens.HistoryScreen
import com.dara.mobilebankingapp.ui.screens.HomeScreen
import com.dara.mobilebankingapp.ui.screens.InsightsScreen
import com.dara.mobilebankingapp.ui.screens.LoansScreen
import com.dara.mobilebankingapp.ui.screens.LocationsScreen
import com.dara.mobilebankingapp.ui.screens.MoreScreen
import com.dara.mobilebankingapp.ui.screens.NotificationsScreen
import com.dara.mobilebankingapp.ui.screens.QrPaymentScreen
import com.dara.mobilebankingapp.ui.screens.SavingsGoalsScreen
import com.dara.mobilebankingapp.ui.screens.SettingsScreen
import com.dara.mobilebankingapp.ui.screens.SupportScreen
import com.dara.mobilebankingapp.ui.screens.TransferScreen
import com.dara.mobilebankingapp.ui.shell.BankingScaffold
import com.dara.mobilebankingapp.ui.theme.DarkBankColors
import com.dara.mobilebankingapp.ui.theme.LightBankColors

@Composable
@Preview
fun App() {
    var session by remember { mutableStateOf<AuthSession?>(null) }
    var darkMode by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = if (darkMode) DarkBankColors else LightBankColors) {
        Surface(modifier = Modifier.fillMaxSize()) {
            val activeSession = session
            if (activeSession != null) {
                BankingShell(
                    session = activeSession,
                    darkMode = darkMode,
                    onDarkModeChange = { darkMode = it },
                    onLogout = { session = null },
                )
            } else {
                AuthScreen(
                    darkMode = darkMode,
                    onDarkModeChange = { darkMode = it },
                    onSignedIn = { session = it },
                )
            }
        }
    }
}

@Composable
private fun BankingShell(
    session: AuthSession,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onLogout: () -> Unit,
) {
    val state = rememberBankingAppState(session)

    BankingScaffold(
        session = session,
        darkMode = darkMode,
        selectedTab = state.selectedTab,
        eventMessage = state.eventMessage,
        onDarkModeChange = onDarkModeChange,
        onLogout = onLogout,
        onTabSelected = state::openTab,
    ) {
        when (state.selectedTab) {
            BankingTab.Home -> HomeScreen(state.balance, state.transactions, state.notifications)
            BankingTab.Insights -> InsightsScreen(state.balance, state.transactions, state.savingsGoals)
            BankingTab.Transfer -> TransferScreen(
                balance = state.balance,
                onTransfer = state::transferMoney,
            )
            BankingTab.QrPay -> QrPaymentScreen(
                balance = state.balance,
                onScan = state::onQrScan,
                onPay = state::payQr,
            )
            BankingTab.Beneficiaries -> BeneficiariesScreen(
                beneficiaries = state.beneficiaries,
                onAddBeneficiary = state::addBeneficiary,
            )
            BankingTab.Cards -> CardManagementScreen(
                card = state.bankCard,
                onFrozenChange = state::updateCardFrozen,
                onLimitChange = state::updateCardLimit,
            )
            BankingTab.Bills -> BillPaymentScreen(
                balance = state.balance,
                payees = state.billPayees,
                onPayBill = state::payBill,
            )
            BankingTab.Loans -> LoansScreen(
                loans = state.loans,
                onPayLoan = state::payLoan,
            )
            BankingTab.Goals -> SavingsGoalsScreen(
                goals = state.savingsGoals,
                onAddFunds = state::addSavingsContribution,
            )
            BankingTab.History -> HistoryScreen(state.transactions)
            BankingTab.Alerts -> NotificationsScreen(state.notifications)
            BankingTab.Locations -> LocationsScreen(state.locations)
            BankingTab.Database -> DatabaseScreen(
                userId = session.userId,
                payload = state.syncPayload(),
                onStatusChange = { state.eventMessage = it },
                onRestore = state::restoreFromPayload,
            )
            BankingTab.Support -> SupportScreen(
                topics = state.supportTopics,
                onCreateTicket = state::createSupportTicket,
            )
            BankingTab.Settings -> SettingsScreen(
                userName = session.userName,
                email = session.email.ifBlank { session.phoneNumber },
                darkMode = darkMode,
                onDarkModeChange = onDarkModeChange,
                onSecurityEvent = { state.notifications.add(0, NotificationItem("Security settings updated", it)) },
            )
            BankingTab.More -> MoreScreen(onOpenPage = state::openTab)
        }
    }
}
