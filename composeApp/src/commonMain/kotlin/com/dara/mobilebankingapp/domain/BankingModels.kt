package com.dara.mobilebankingapp.domain

import kotlinx.serialization.Serializable
import kotlin.math.abs
import kotlin.math.roundToLong

enum class AuthMode {
    Login,
    Register,
}

enum class BankingTab {
    Home,
    Insights,
    Transfer,
    QrPay,
    Beneficiaries,
    Cards,
    Bills,
    Loans,
    Goals,
    History,
    Alerts,
    Locations,
    Database,
    Support,
    Settings,
    More,
}

@Serializable
data class Transaction(
    val merchant: String,
    val detail: String,
    val amount: Double,
    val status: String,
)

@Serializable
data class NotificationItem(
    val title: String,
    val body: String,
    val unread: Boolean = true,
)

@Serializable
data class BankCard(
    val holderName: String,
    val maskedNumber: String,
    val monthlyLimit: Double,
    val spentThisMonth: Double,
    val isFrozen: Boolean,
)

@Serializable
data class BillPayee(
    val name: String,
    val category: String,
    val amountDue: Double,
)

@Serializable
data class SavingsGoal(
    val name: String,
    val targetAmount: Double,
    val savedAmount: Double,
)

@Serializable
data class Beneficiary(
    val name: String,
    val bankName: String,
    val accountMask: String,
    val verified: Boolean,
)

@Serializable
data class LoanAccount(
    val name: String,
    val principal: Double,
    val outstanding: Double,
    val nextPayment: Double,
    val dueDate: String,
)

@Serializable
data class ServiceLocation(
    val name: String,
    val type: String,
    val distance: String,
    val status: String,
)

@Serializable
data class SpendingInsight(
    val title: String,
    val description: String,
    val impact: String,
)

@Serializable
data class SupportTopic(
    val title: String,
    val description: String,
    val priority: String,
)

@Serializable
data class FirebaseSyncPayload(
    val userName: String,
    val balance: Double,
    val transactions: List<Transaction>,
    val notifications: List<NotificationItem>,
)

val seedTransactions = listOf(
    Transaction("Payroll deposit", "Checking account", 3250.00, "Settled"),
    Transaction("Coffee House", "Debit card purchase", -8.40, "Settled"),
    Transaction("Metro Utilities", "Bill payment", -126.38, "Settled"),
    Transaction("Savings transfer", "Automatic rule", -250.00, "Scheduled"),
)

val seedNotifications = listOf(
    NotificationItem("New device sign-in", "Windows desktop session approved with biometric check."),
    NotificationItem("Card control active", "International card payments are currently locked."),
    NotificationItem("Transfer cleared", "Your scheduled savings transfer is complete.", unread = false),
)

val seedBillPayees = listOf(
    BillPayee("Metro Utilities", "Electricity", 126.38),
    BillPayee("FiberNet Home", "Internet", 74.99),
    BillPayee("City Water", "Water", 48.20),
)

val seedSavingsGoals = listOf(
    SavingsGoal("Emergency fund", 5000.00, 3400.00),
    SavingsGoal("New laptop", 1800.00, 925.00),
    SavingsGoal("Travel budget", 2500.00, 680.00),
)

val seedBeneficiaries = listOf(
    Beneficiary("Alex Morgan", "Dara Bank", "**** 2198", true),
    Beneficiary("Nina Patel", "Metro Credit Union", "**** 7742", true),
    Beneficiary("Jordan Lee", "Capital Trust", "**** 1064", false),
)

val seedLoans = listOf(
    LoanAccount("Auto loan", 18500.00, 12480.55, 412.75, "Jun 03"),
    LoanAccount("Personal loan", 6500.00, 2380.20, 185.40, "Jun 15"),
)

val seedLocations = listOf(
    ServiceLocation("Downtown Financial Center", "Branch", "0.8 mi", "Open"),
    ServiceLocation("Market Street ATM", "ATM", "1.2 mi", "Available"),
    ServiceLocation("Westside Banking Hub", "Branch", "2.4 mi", "Closes at 5 PM"),
)

val seedSupportTopics = listOf(
    SupportTopic("Report card issue", "Freeze a card, report fraud, or request replacement.", "High"),
    SupportTopic("Transfer help", "Track a pending transfer or review transfer limits.", "Medium"),
    SupportTopic("Account verification", "Update identity, address, or contact information.", "Medium"),
)

fun formatCurrency(amount: Double): String {
    val cents = (abs(amount) * 100).roundToLong()
    val dollars = cents / 100
    val remainder = cents % 100
    val sign = if (amount < 0) "-" else ""
    return "$sign${'$'}$dollars.${remainder.toString().padStart(2, '0')}"
}

fun validatePaymentTarget(name: String, amount: Double?, balance: Double): String {
    return when {
        name.isBlank() -> "Recipient or merchant is required."
        amount == null || amount <= 0.0 -> "Enter a valid amount."
        amount > balance -> "Amount exceeds available balance."
        else -> ""
    }
}

fun goalProgress(goal: SavingsGoal): Float {
    if (goal.targetAmount <= 0.0) return 0f
    return (goal.savedAmount / goal.targetAmount).coerceIn(0.0, 1.0).toFloat()
}

fun loanPaidProgress(loan: LoanAccount): Float {
    if (loan.principal <= 0.0) return 0f
    return ((loan.principal - loan.outstanding) / loan.principal).coerceIn(0.0, 1.0).toFloat()
}

fun totalOutflow(transactions: List<Transaction>): Double {
    return transactions.filter { it.amount < 0.0 }.sumOf { abs(it.amount) }
}

fun buildSpendingInsights(
    balance: Double,
    transactions: List<Transaction>,
    goals: List<SavingsGoal>,
): List<SpendingInsight> {
    val outflow = totalOutflow(transactions)
    val strongestGoal = goals.maxByOrNull { goalProgress(it) }
    return listOf(
        SpendingInsight(
            title = "Monthly spending",
            description = "Your tracked outflow is ${formatCurrency(outflow)} across recent card, bill, and transfer activity.",
            impact = "Review recurring bills before your next pay cycle.",
        ),
        SpendingInsight(
            title = "Cash position",
            description = "Available checking balance is ${formatCurrency(balance)}.",
            impact = "Healthy buffer for transfers and bill payments.",
        ),
        SpendingInsight(
            title = "Savings momentum",
            description = "${strongestGoal?.name ?: "Emergency fund"} is the strongest active goal.",
            impact = "Keep automated contributions active.",
        ),
    )
}
