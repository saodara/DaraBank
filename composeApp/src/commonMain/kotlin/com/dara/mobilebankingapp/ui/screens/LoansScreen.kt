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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.LoanAccount
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.domain.loanPaidProgress
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun LoansScreen(
    loans: List<LoanAccount>,
    onPayLoan: (LoanAccount) -> Unit,
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { PageTitle("Loans") }
        items(loans) { loan -> LoanCard(loan = loan, onPayLoan = { onPayLoan(loan) }) }
    }
}

@Composable
private fun LoanCard(loan: LoanAccount, onPayLoan: () -> Unit) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(loan.name, fontWeight = FontWeight.SemiBold)
                Text("Due ${loan.dueDate}", color = MaterialTheme.colorScheme.secondary)
            }
            LinearProgressIndicator(progress = { loanPaidProgress(loan) }, modifier = Modifier.fillMaxWidth())
            Text(
                "${formatCurrency(loan.outstanding)} remaining of ${formatCurrency(loan.principal)}",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 13.sp,
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Next payment", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
                    Text(formatCurrency(loan.nextPayment), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
                Button(onClick = onPayLoan) {
                    Text("Pay")
                }
            }
        }
    }
}
