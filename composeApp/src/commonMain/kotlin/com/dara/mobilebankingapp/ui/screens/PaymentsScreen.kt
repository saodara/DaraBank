package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.BillPayee
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.domain.validatePaymentTarget
import com.dara.mobilebankingapp.ui.components.ErrorText
import com.dara.mobilebankingapp.ui.components.MoneyField
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun TransferScreen(balance: Double, onTransfer: (String, Double) -> Unit) {
    var recipient by remember { mutableStateOf("Alex Morgan") }
    var amount by remember { mutableStateOf("125.00") }
    var note by remember { mutableStateOf("Rent share") }
    var error by remember { mutableStateOf("") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Transfer money") }
        item {
            Card(shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(recipient, { recipient = it }, label = { Text("Recipient") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    MoneyField(amount = amount, onAmountChange = { amount = it })
                    OutlinedTextField(note, { note = it }, label = { Text("Note") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    ErrorText(error)
                    Button(
                        onClick = {
                            val parsedAmount = amount.toDoubleOrNull()
                            error = validatePaymentTarget(recipient, parsedAmount, balance)
                            if (error.isBlank() && parsedAmount != null) onTransfer(recipient, parsedAmount)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Send transfer")
                    }
                }
            }
        }
    }
}

@Composable
fun QrPaymentScreen(
    balance: Double,
    onScan: (String, Double) -> Unit,
    onPay: (String, Double) -> Unit,
) {
    var merchant by remember { mutableStateOf("City Market") }
    var amount by remember { mutableStateOf("42.50") }
    var error by remember { mutableStateOf("") }
    var scanResult by remember { mutableStateOf("") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("QR payment") }
        item {
            Card(shape = RoundedCornerShape(8.dp)) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    QrPreview()
                    Button(
                        onClick = {
                            merchant = "City Market"
                            amount = "42.50"
                            scanResult = "QR code scanned"
                            onScan(merchant, amount.toDouble())
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Scan QR code")
                    }
                    if (scanResult.isNotBlank()) {
                        Text(scanResult, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    }
                    OutlinedTextField(merchant, { merchant = it }, label = { Text("Merchant") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    MoneyField(amount = amount, onAmountChange = { amount = it })
                    ErrorText(error)
                    Button(
                        onClick = {
                            val parsedAmount = amount.toDoubleOrNull()
                            error = validatePaymentTarget(merchant, parsedAmount, balance)
                            if (error.isBlank() && parsedAmount != null) onPay(merchant, parsedAmount)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Approve QR payment")
                    }
                }
            }
        }
    }
}

@Composable
fun BillPaymentScreen(
    balance: Double,
    payees: List<BillPayee>,
    onPayBill: (BillPayee) -> Unit,
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { PageTitle("Bill payments") }
        items(payees) { payee ->
            Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(payee.name, fontWeight = FontWeight.SemiBold)
                        Text("${payee.category} - Due now", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
                        Text(formatCurrency(payee.amountDue), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(enabled = payee.amountDue <= balance, onClick = { onPayBill(payee) }) {
                        Text("Pay")
                    }
                }
            }
        }
    }
}

@Composable
private fun QrPreview() {
    val pattern = listOf(
        "111010111",
        "101000101",
        "111011111",
        "000110010",
        "101101101",
        "010011000",
        "111010111",
        "101110101",
        "111001111",
    )

    Column(
        modifier = Modifier
            .size(190.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White)
            .border(BorderStroke(1.dp, Color(0xFFCCD5D9)), RoundedCornerShape(8.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        pattern.forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { bit ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .background(if (bit == '1') Color.Black else Color.White),
                    )
                }
            }
        }
    }
}
