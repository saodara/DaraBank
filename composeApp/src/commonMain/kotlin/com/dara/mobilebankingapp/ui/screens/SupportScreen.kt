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
import com.dara.mobilebankingapp.domain.SupportTopic
import com.dara.mobilebankingapp.ui.components.PageTitle

@Composable
fun SupportScreen(
    topics: List<SupportTopic>,
    onCreateTicket: (String) -> Unit,
) {
    var subject by remember { mutableStateOf("Question about recent transfer") }
    var message by remember { mutableStateOf("I need help reviewing a pending transfer.") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Support") }
        items(topics) { topic -> SupportTopicCard(topic) }
        item {
            SupportTicketForm(
                subject = subject,
                message = message,
                onSubjectChange = { subject = it },
                onMessageChange = { message = it },
                onCreateTicket = { onCreateTicket(subject.ifBlank { "Support request" }) },
            )
        }
    }
}

@Composable
private fun SupportTopicCard(topic: SupportTopic) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(topic.title, fontWeight = FontWeight.SemiBold)
                Text(topic.description, color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
            }
            Text(topic.priority, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun SupportTicketForm(
    subject: String,
    message: String,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onCreateTicket: () -> Unit,
) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Create support ticket", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            OutlinedTextField(
                value = subject,
                onValueChange = onSubjectChange,
                label = { Text("Subject") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            OutlinedTextField(
                value = message,
                onValueChange = onMessageChange,
                label = { Text("Message") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
            )
            Button(onClick = onCreateTicket, modifier = Modifier.fillMaxWidth()) {
                Text("Submit ticket")
            }
        }
    }
}
