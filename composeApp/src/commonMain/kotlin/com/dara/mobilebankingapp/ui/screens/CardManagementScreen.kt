package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.BankCard
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun CardManagementScreen(
    card: BankCard,
    onFrozenChange: (Boolean) -> Unit,
    onLimitChange: (Double) -> Unit,
) {
    var draftLimit by remember(card.monthlyLimit) { mutableStateOf(card.monthlyLimit.toString()) }
    val remainingLimit = (card.monthlyLimit - card.spentThisMonth).coerceAtLeast(0.0)

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Card management") }
        item { DebitCardPreview(card) }
        item {
            Card(shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text("Freeze card", fontWeight = FontWeight.SemiBold)
                            Text("Block new card purchases instantly.", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
                        }
                        Switch(checked = card.isFrozen, onCheckedChange = onFrozenChange)
                    }
                    Text("Monthly limit", fontWeight = FontWeight.SemiBold)
                    Text(
                        "${formatCurrency(card.spentThisMonth)} spent - ${formatCurrency(remainingLimit)} remaining",
                        color = MaterialTheme.colorScheme.secondary,
                        fontSize = 13.sp,
                    )
                    OutlinedTextField(
                        value = draftLimit,
                        onValueChange = { draftLimit = it },
                        label = { Text("Limit amount") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                    Button(
                        onClick = { draftLimit.toDoubleOrNull()?.takeIf { it > 0.0 }?.let(onLimitChange) },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Update limit")
                    }
                }
            }
        }
    }
}

@Composable
private fun DebitCardPreview(card: BankCard) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(card.holderName.uppercase(), color = MaterialTheme.colorScheme.onPrimaryContainer, fontSize = 13.sp)
            Text("Debit Mastercard", color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.SemiBold)
            Text("**** **** **** ${card.maskedNumber}", color = MaterialTheme.colorScheme.onPrimaryContainer, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(if (card.isFrozen) "Frozen" else "Active", color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}
