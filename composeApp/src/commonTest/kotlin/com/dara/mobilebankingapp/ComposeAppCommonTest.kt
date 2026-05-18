package com.dara.mobilebankingapp

import com.dara.mobilebankingapp.domain.SavingsGoal
import com.dara.mobilebankingapp.domain.Transaction
import com.dara.mobilebankingapp.domain.buildSpendingInsights
import com.dara.mobilebankingapp.domain.createLocalAuthSession
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.domain.goalProgress
import com.dara.mobilebankingapp.domain.LoanAccount
import com.dara.mobilebankingapp.domain.loanPaidProgress
import com.dara.mobilebankingapp.domain.maskedToken
import com.dara.mobilebankingapp.domain.normalizePhoneNumber
import com.dara.mobilebankingapp.domain.totalOutflow
import com.dara.mobilebankingapp.domain.toStableUserId
import com.dara.mobilebankingapp.domain.validatePaymentTarget
import kotlin.test.Test
import kotlin.test.assertEquals

class ComposeAppCommonTest {

    @Test
    fun formatsCurrencyWithCentsAndNegativeSign() {
        assertEquals("${'$'}1.20", formatCurrency(1.2))
        assertEquals("-${'$'}42.05", formatCurrency(-42.05))
    }

    @Test
    fun validatesPaymentAgainstAvailableBalance() {
        assertEquals("", validatePaymentTarget("Alex Morgan", 50.0, 100.0))
        assertEquals("Amount exceeds available balance.", validatePaymentTarget("Alex Morgan", 150.0, 100.0))
        assertEquals("Recipient or merchant is required.", validatePaymentTarget("", 50.0, 100.0))
    }

    @Test
    fun calculatesSavingsGoalProgress() {
        assertEquals(0.5f, goalProgress(SavingsGoal("Laptop", 1000.0, 500.0)))
        assertEquals(1.0f, goalProgress(SavingsGoal("Emergency fund", 1000.0, 1200.0)))
        assertEquals(0.0f, goalProgress(SavingsGoal("Invalid", 0.0, 500.0)))
    }

    @Test
    fun buildsFinancialInsightsFromAccountActivity() {
        val insights = buildSpendingInsights(
            balance = 1200.0,
            transactions = listOf(
                Transaction("Deposit", "Payroll", 2000.0, "Settled"),
                Transaction("Bill", "Utility", -150.0, "Settled"),
            ),
            goals = listOf(SavingsGoal("Emergency fund", 1000.0, 600.0)),
        )

        assertEquals(3, insights.size)
        assertEquals("${'$'}150.00", formatCurrency(totalOutflow(listOf(Transaction("Bill", "Utility", -150.0, "Settled")))))
    }

    @Test
    fun createsDisplayableJwtSession() {
        val session = createLocalAuthSession("Dara", "account", "password")

        assertEquals("Dara", session.userName)
        assertEquals("account", session.userId)
        assertEquals("account", session.email)
        assertEquals("", session.phoneNumber)
        assertEquals("password", session.provider)
        assertEquals(3, session.token.split(".").size)
        assertEquals("eyJhbGciOi...nature", maskedToken(session.token))
    }

    @Test
    fun createsStableFirestoreSafeUserId() {
        assertEquals("account_id", "Account ID".toStableUserId())
        assertEquals("local_user", "   ".toStableUserId())
    }

    @Test
    fun normalizesPhoneNumbers() {
        assertEquals("+85511111111", normalizePhoneNumber("011 111 111"))
        assertEquals("+85511111111", normalizePhoneNumber("+855 11 111 111"))
        assertEquals(null, normalizePhoneNumber("+1 555 123 4567"))
    }

    @Test
    fun calculatesLoanPaidProgress() {
        assertEquals(0.25f, loanPaidProgress(LoanAccount("Auto", 10000.0, 7500.0, 300.0, "Jun 03")))
        assertEquals(1.0f, loanPaidProgress(LoanAccount("Auto", 10000.0, 0.0, 300.0, "Jun 03")))
        assertEquals(0.0f, loanPaidProgress(LoanAccount("Invalid", 0.0, 0.0, 0.0, "Jun 03")))
    }
}
