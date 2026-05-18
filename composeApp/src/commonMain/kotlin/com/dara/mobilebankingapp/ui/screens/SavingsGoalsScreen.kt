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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.dara.mobilebankingapp.domain.SavingsGoal
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.domain.goalProgress
import com.dara.mobilebankingapp.ui.components.MoneyField
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun SavingsGoalsScreen(
    goals: List<SavingsGoal>,
    onAddFunds: (Int, Double) -> Unit,
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { PageTitle("Savings goals") }
        items(goals.size) { index ->
            SavingsGoalCard(goal = goals[index], onAddFunds = { amount -> onAddFunds(index, amount) })
        }
    }
}

@Composable
private fun SavingsGoalCard(goal: SavingsGoal, onAddFunds: (Double) -> Unit) {
    var contribution by remember(goal.name) { mutableStateOf("50.00") }

    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(goal.name, fontWeight = FontWeight.SemiBold)
                Text("${(goalProgress(goal) * 100).toInt()}%", color = MaterialTheme.colorScheme.secondary)
            }
            LinearProgressIndicator(progress = { goalProgress(goal) }, modifier = Modifier.fillMaxWidth())
            Text(
                "${formatCurrency(goal.savedAmount)} saved of ${formatCurrency(goal.targetAmount)}",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 13.sp,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                MoneyField(amount = contribution, onAmountChange = { contribution = it }, modifier = Modifier.weight(1f))
                Button(onClick = { contribution.toDoubleOrNull()?.takeIf { it > 0.0 }?.let(onAddFunds) }) {
                    Text("Save")
                }
            }
        }
    }
}
