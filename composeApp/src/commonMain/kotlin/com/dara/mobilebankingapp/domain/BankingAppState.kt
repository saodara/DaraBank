package com.dara.mobilebankingapp.domain

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class BankingAppState(
    val session: AuthSession,
) {
    var selectedTab by mutableStateOf(BankingTab.Home)
    var eventMessage by mutableStateOf("Account ready")
    var balance by mutableDoubleStateOf(12784.62)
    var bankCard by mutableStateOf(
        BankCard(
            holderName = session.userName,
            maskedNumber = "4829",
            monthlyLimit = 2500.00,
            spentThisMonth = 842.65,
            isFrozen = false,
        ),
    )

    val transactions = mutableStateListOf<Transaction>().apply { addAll(seedTransactions) }
    val notifications = mutableStateListOf<NotificationItem>().apply { addAll(seedNotifications) }
    val billPayees = mutableStateListOf<BillPayee>().apply { addAll(seedBillPayees) }
    val savingsGoals = mutableStateListOf<SavingsGoal>().apply { addAll(seedSavingsGoals) }
    val supportTopics = mutableStateListOf<SupportTopic>().apply { addAll(seedSupportTopics) }
    val beneficiaries = mutableStateListOf<Beneficiary>().apply { addAll(seedBeneficiaries) }
    val loans = mutableStateListOf<LoanAccount>().apply { addAll(seedLoans) }
    val locations = mutableStateListOf<ServiceLocation>().apply { addAll(seedLocations) }

    fun openTab(tab: BankingTab) {
        selectedTab = tab
        eventMessage = "Opened ${tab.screenTitle()}"
    }

    fun onQrScan(merchant: String, amount: Double) {
        eventMessage = "QR scanned: $merchant - ${formatCurrency(amount)}"
    }

    fun transferMoney(recipient: String, amount: Double) {
        balance -= amount
        transactions.add(0, Transaction(recipient, "Secure transfer", -amount, "Pending"))
        notifications.add(0, NotificationItem("Transfer submitted", "${formatCurrency(amount)} sent to $recipient."))
        selectedTab = BankingTab.History
    }

    fun payQr(merchant: String, amount: Double) {
        balance -= amount
        transactions.add(0, Transaction(merchant, "QR payment", -amount, "Settled"))
        notifications.add(0, NotificationItem("QR payment approved", "${formatCurrency(amount)} paid to $merchant."))
        selectedTab = BankingTab.History
    }

    fun addBeneficiary(beneficiary: Beneficiary) {
        beneficiaries.add(0, beneficiary)
        notifications.add(0, NotificationItem("Beneficiary added", "${beneficiary.name} is pending verification."))
    }

    fun updateCardFrozen(frozen: Boolean) {
        bankCard = bankCard.copy(isFrozen = frozen)
        notifications.add(
            0,
            NotificationItem(
                title = if (frozen) "Card frozen" else "Card active",
                body = "Debit card ending ${bankCard.maskedNumber} was updated.",
            ),
        )
    }

    fun updateCardLimit(limit: Double) {
        bankCard = bankCard.copy(monthlyLimit = limit)
        notifications.add(0, NotificationItem("Card limit updated", "Monthly card limit changed to ${formatCurrency(limit)}."))
    }

    fun payBill(payee: BillPayee) {
        balance -= payee.amountDue
        transactions.add(0, Transaction(payee.name, "${payee.category} bill payment", -payee.amountDue, "Settled"))
        notifications.add(0, NotificationItem("Bill paid", "${payee.name} received ${formatCurrency(payee.amountDue)}."))
        selectedTab = BankingTab.History
    }

    fun payLoan(loan: LoanAccount) {
        balance -= loan.nextPayment
        val index = loans.indexOf(loan)
        if (index >= 0) {
            loans[index] = loan.copy(outstanding = (loan.outstanding - loan.nextPayment).coerceAtLeast(0.0))
        }
        transactions.add(0, Transaction(loan.name, "Loan payment", -loan.nextPayment, "Settled"))
        notifications.add(0, NotificationItem("Loan payment posted", "${formatCurrency(loan.nextPayment)} paid to ${loan.name}."))
        selectedTab = BankingTab.History
    }

    fun addSavingsContribution(index: Int, amount: Double) {
        val goal = savingsGoals[index]
        balance -= amount
        savingsGoals[index] = goal.copy(savedAmount = goal.savedAmount + amount)
        transactions.add(0, Transaction(goal.name, "Savings goal contribution", -amount, "Settled"))
        notifications.add(0, NotificationItem("Savings updated", "${formatCurrency(amount)} added to ${goal.name}."))
    }

    fun createSupportTicket(subject: String) {
        notifications.add(0, NotificationItem("Support ticket created", "$subject was sent to the support team."))
        selectedTab = BankingTab.Alerts
    }

    fun syncPayload(): FirebaseSyncPayload {
        return FirebaseSyncPayload(
            userName = session.userName,
            balance = balance,
            transactions = transactions,
            notifications = notifications,
        )
    }

    fun restoreFromPayload(payload: FirebaseSyncPayload) {
        balance = payload.balance
        transactions.clear()
        transactions.addAll(payload.transactions)
        notifications.clear()
        notifications.addAll(payload.notifications)
        eventMessage = "Data restored from Firestore"
    }
}

@Composable
fun rememberBankingAppState(session: AuthSession): BankingAppState {
    return remember(session.userName) { BankingAppState(session) }
}

private fun BankingTab.screenTitle(): String {
    return when (this) {
        BankingTab.Home -> "Home"
        BankingTab.Insights -> "Insights"
        BankingTab.Transfer -> "Transfer"
        BankingTab.QrPay -> "QR Payment"
        BankingTab.Beneficiaries -> "Payees"
        BankingTab.Cards -> "Cards"
        BankingTab.Bills -> "Bills"
        BankingTab.Loans -> "Loans"
        BankingTab.Goals -> "Savings Goals"
        BankingTab.History -> "Transactions"
        BankingTab.Alerts -> "Alerts"
        BankingTab.Locations -> "Locations"
        BankingTab.Database -> "Database"
        BankingTab.Support -> "Support"
        BankingTab.Settings -> "Settings"
        BankingTab.More -> "More"
    }
}
