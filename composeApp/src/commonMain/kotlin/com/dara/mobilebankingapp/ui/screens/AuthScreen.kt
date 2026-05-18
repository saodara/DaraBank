package com.dara.mobilebankingapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dara.mobilebankingapp.domain.AuthMode
import com.dara.mobilebankingapp.domain.AuthResult
import com.dara.mobilebankingapp.domain.AuthSession
import com.dara.mobilebankingapp.domain.FirebaseAuthStore
import kotlinx.coroutines.launch

private val BrandBlue = Color(0xFF003B71)
private val BrandRed = Color(0xFFE2232A)
private val BrandInk = Color(0xFF102A43)
private val BrandMuted = Color(0xFF62748A)
private val BrandBackground = Color(0xFFF5F7FB)
private val BrandLine = Color(0xFFD7DFEA)
private val BrandSoftBlue = Color(0xFFEAF2FA)

@Composable
fun AuthScreen(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onSignedIn: (AuthSession) -> Unit,
) {
    val authStore = remember { FirebaseAuthStore() }
    val scope = rememberCoroutineScope()
    var mode by remember { mutableStateOf(AuthMode.Login) }
    var usePhone by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var smsCode by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Use email or phone to sign in.") }
    var loading by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }

    fun handleAuthResult(result: AuthResult) {
        loading = false
        when (result) {
            is AuthResult.Success -> {
                if (rememberMe) {
                    message = "Account secured."
                }
                onSignedIn(result.session)
            }
            is AuthResult.Error -> {
                message = result.message
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandBackground)
            .verticalScroll(rememberScrollState())
            .safeContentPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically),
    ) {
        AuthBrandHeader(darkMode = darkMode, onDarkModeChange = onDarkModeChange)

        Card(
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, BrandLine), RoundedCornerShape(8.dp)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .background(BrandRed),
            )
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                AuthModeSelector(mode = mode, onModeSelected = { mode = it })
                AuthChannelSelector(usePhone = usePhone, onUsePhoneChange = { usePhone = it })
                if (mode == AuthMode.Register) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full name") },
                        colors = authTextFieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
                if (mode == AuthMode.Login && usePhone) {
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone number (+855)") },
                        colors = authTextFieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = smsCode,
                            onValueChange = { smsCode = it },
                            label = { Text("OTP code") },
                            colors = authTextFieldColors(),
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                        )
                        OutlinedButton(
                            onClick = {
                                message = "OTP request will be sent to this phone number."
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandBlue),
                            border = BorderStroke(1.dp, BrandLine),
                            modifier = Modifier.height(56.dp),
                        ) {
                            Text("Send")
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        colors = authTextFieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
                if (mode == AuthMode.Register) {
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone number (+855)") },
                        colors = authTextFieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    colors = authTextFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                if (mode == AuthMode.Register) {
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("Confirm password") },
                        visualTransformation = PasswordVisualTransformation(),
                        colors = authTextFieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Remember me", color = BrandMuted)
                    Switch(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = BrandBlue,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = BrandLine,
                        ),
                    )
                }
                Button(
                    onClick = {
                        loading = true
                        scope.launch {
                            val result = when (mode) {
                                AuthMode.Login -> {
                                    if (usePhone) {
                                        AuthResult.Error("Phone OTP needs the release verification flow.")
                                    } else {
                                        authStore.signInWithEmail(email, password)
                                    }
                                }
                                AuthMode.Register -> authStore.registerWithEmail(name, email, phone, password, confirmPassword)
                            }
                            handleAuthResult(result)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !loading,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandRed,
                        contentColor = Color.White,
                    ),
                ) {
                    Text(if (loading) "Working..." else if (mode == AuthMode.Login) "Sign in" else "Create account")
                }
                OutlinedButton(
                    onClick = {
                        loading = true
                        scope.launch {
                            handleAuthResult(AuthResult.Error("Biometric unlock must be connected after sign-in is saved on device."))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !loading,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandBlue),
                    border = BorderStroke(1.dp, BrandLine),
                ) {
                    Text("Use Fingerprint / Face ID")
                }
                OutlinedButton(
                    onClick = {
                        loading = true
                        scope.launch {
                            handleAuthResult(AuthResult.Error("Google sign-in needs the native Google account picker before release."))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !loading,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandBlue),
                    border = BorderStroke(1.dp, BrandBlue),
                ) {
                    Text("Continue with Google")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            loading = true
                            scope.launch {
                                handleAuthResult(AuthResult.Error("Facebook sign-in needs the native Facebook login flow before release."))
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = !loading,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandBlue),
                        border = BorderStroke(1.dp, BrandLine),
                    ) {
                        Text("Facebook")
                    }
                    OutlinedButton(
                        onClick = {
                            loading = true
                            scope.launch {
                                handleAuthResult(AuthResult.Error("Other providers need backend verification before release."))
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = !loading,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandBlue),
                        border = BorderStroke(1.dp, BrandLine),
                    ) {
                        Text("Other")
                    }
                }
                Text(message, color = BrandMuted, fontSize = 13.sp)
                TextButton(
                    onClick = {
                        loading = true
                        scope.launch {
                            handleAuthResult(authStore.sendPasswordReset(email))
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = BrandRed),
                ) {
                    Text("Forgot password?")
                }
            }
        }
    }
}

@Composable
private fun AuthBrandHeader(darkMode: Boolean, onDarkModeChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(BrandRed, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(27.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("D", color = BrandRed, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
            Column {
                Text("Dara Bank", color = BrandBlue, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                Text("Mobile Banking", color = BrandMuted, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
        }
        Switch(
            checked = darkMode,
            onCheckedChange = onDarkModeChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = BrandBlue,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = BrandLine,
            ),
        )
    }
}

@Composable
private fun AuthModeSelector(mode: AuthMode, onModeSelected: (AuthMode) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = mode == AuthMode.Login,
            onClick = { onModeSelected(AuthMode.Login) },
            label = { Text("Login") },
            colors = authChipColors(),
            border = FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = mode == AuthMode.Login,
                borderColor = BrandLine,
                selectedBorderColor = BrandBlue,
            ),
        )
        FilterChip(
            selected = mode == AuthMode.Register,
            onClick = { onModeSelected(AuthMode.Register) },
            label = { Text("Register") },
            colors = authChipColors(),
            border = FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = mode == AuthMode.Register,
                borderColor = BrandLine,
                selectedBorderColor = BrandBlue,
            ),
        )
    }
}

@Composable
private fun AuthChannelSelector(usePhone: Boolean, onUsePhoneChange: (Boolean) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = !usePhone,
            onClick = { onUsePhoneChange(false) },
            label = { Text("Email") },
            colors = authChipColors(),
            border = FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = !usePhone,
                borderColor = BrandLine,
                selectedBorderColor = BrandBlue,
            ),
        )
        FilterChip(
            selected = usePhone,
            onClick = { onUsePhoneChange(true) },
            label = { Text("Phone") },
            colors = authChipColors(),
            border = FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = usePhone,
                borderColor = BrandLine,
                selectedBorderColor = BrandBlue,
            ),
        )
    }
}

@Composable
private fun authTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = BrandBlue,
    unfocusedBorderColor = BrandLine,
    focusedLabelColor = BrandBlue,
    cursorColor = BrandBlue,
    focusedTextColor = BrandInk,
    unfocusedTextColor = BrandInk,
)

@Composable
private fun authChipColors() = FilterChipDefaults.filterChipColors(
    selectedContainerColor = BrandSoftBlue,
    selectedLabelColor = BrandBlue,
    containerColor = Color.White,
    labelColor = BrandMuted,
)
