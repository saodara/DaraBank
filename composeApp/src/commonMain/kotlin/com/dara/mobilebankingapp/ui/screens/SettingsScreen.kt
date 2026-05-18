package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.formatCurrency
import com.dara.mobilebankingapp.ui.components.PageTitle
import com.dara.mobilebankingapp.ui.components.SettingSwitch

@Composable
fun SettingsScreen(
    userName: String,
    email: String,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onSecurityEvent: (String) -> Unit,
) {
    var biometricEnabled by remember { mutableStateOf(true) }
    var pushEnabled by remember { mutableStateOf(true) }
    var dailyLimit by remember { mutableStateOf(750f) }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Settings") }
        item { ProfileCard(userName = userName, email = email) }
        item {
            Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    SettingSwitch("Dark mode", "Use a low-light banking interface.", darkMode, onDarkModeChange)
                    SettingSwitch("Biometric login", "Allow Fingerprint / Face ID sign-in.", biometricEnabled) {
                        biometricEnabled = it
                        onSecurityEvent(if (it) "Biometric login enabled." else "Biometric login disabled.")
                    }
                    SettingSwitch("Push notifications", "Receive account and payment alerts.", pushEnabled) {
                        pushEnabled = it
                        onSecurityEvent(if (it) "Push notifications enabled." else "Push notifications disabled.")
                    }
                    Text("Daily transfer limit: ${formatCurrency(dailyLimit.toDouble())}", fontWeight = FontWeight.SemiBold)
                    Slider(value = dailyLimit, onValueChange = { dailyLimit = it }, valueRange = 100f..5000f)
                    TextButton(onClick = { onSecurityEvent("Password reset link sent to registered email.") }) {
                        Text("Send password reset link")
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileCard(userName: String, email: String) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(userName, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(email, color = MaterialTheme.colorScheme.secondary)
            Text("Premium Checking - Member since 2026", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp)
        }
    }
}
