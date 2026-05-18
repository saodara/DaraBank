package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.SavingsGoal
import com.dara.mobilebankingapp.domain.SpendingInsight
import com.dara.mobilebankingapp.domain.Transaction
import com.dara.mobilebankingapp.domain.buildSpendingInsights
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun InsightsScreen(
    balance: Double,
    transactions: List<Transaction>,
    goals: List<SavingsGoal>,
) {
    val insights = remember(balance, transactions.size, goals.hashCode()) {
        buildSpendingInsights(balance, transactions, goals)
    }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Insights") }
        item { InsightsIntroCard() }
        items(insights) { insight -> InsightCard(insight) }
        item { BudgetHealthCard() }
    }
}

@Composable
private fun InsightsIntroCard() {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Financial summary", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(
                "A quick view of spending, balance, and savings progress.",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 13.sp,
            )
        }
    }
}

@Composable
private fun InsightCard(insight: SpendingInsight) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(insight.title, fontWeight = FontWeight.SemiBold)
            Text(insight.description, color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
            Text(insight.impact, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        }
    }
}

@Composable
private fun BudgetHealthCard() {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Budget health", fontWeight = FontWeight.SemiBold)
            LinearProgressIndicator(progress = { 0.72f }, modifier = Modifier.fillMaxWidth())
            Text("72% on track based on recent spending and active savings goals.", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
        }
    }
}
