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
import com.dara.mobilebankingapp.domain.Beneficiary
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun BeneficiariesScreen(
    beneficiaries: List<Beneficiary>,
    onAddBeneficiary: (Beneficiary) -> Unit,
) {
    var name by remember { mutableStateOf("Maya Chen") }
    var bankName by remember { mutableStateOf("Dara Bank") }
    var accountMask by remember { mutableStateOf("**** 5581") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { PageTitle("Beneficiaries") }
        items(beneficiaries) { beneficiary -> BeneficiaryCard(beneficiary) }
        item {
            Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Add payee", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    OutlinedTextField(name, { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(bankName, { bankName = it }, label = { Text("Bank") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(accountMask, { accountMask = it }, label = { Text("Masked account") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Button(
                        onClick = {
                            if (name.isNotBlank() && bankName.isNotBlank()) {
                                onAddBeneficiary(Beneficiary(name, bankName, accountMask.ifBlank { "**** 0000" }, false))
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Add beneficiary")
                    }
                }
            }
        }
    }
}

@Composable
private fun BeneficiaryCard(beneficiary: Beneficiary) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(beneficiary.name, fontWeight = FontWeight.SemiBold)
                Text("${beneficiary.bankName} - ${beneficiary.accountMask}", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
            }
            Text(
                if (beneficiary.verified) "Verified" else "Pending",
                color = if (beneficiary.verified) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}
