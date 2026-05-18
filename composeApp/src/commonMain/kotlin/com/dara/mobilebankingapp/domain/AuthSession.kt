package com.dara.mobilebankingapp.domain

data class AuthSession(
    val userId: String,
    val userName: String,
    val email: String,
    val phoneNumber: String,
    val provider: String,
    val token: String,
    val expiresAt: String,
)

fun createLocalAuthSession(
    userName: String,
    email: String,
    authMethod: String,
    phoneNumber: String = "",
    provider: String = "password",
): AuthSession {
    val safeName = userName.ifBlank { "Dara" }
    val normalizedEmail = email.trim().lowercase()
    val normalizedPhone = phoneNumber.trim()
    val identity = normalizedEmail.ifBlank { normalizedPhone.ifBlank { "local_user" } }
    val header = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"
    val payload = "local-${safeName.lowercase().replace(" ", "-")}-$authMethod"
    val signature = "local-signature"

    return AuthSession(
        userId = identity.toStableUserId(),
        userName = safeName,
        email = normalizedEmail,
        phoneNumber = normalizedPhone,
        provider = provider,
        token = "$header.$payload.$signature",
        expiresAt = "30 min",
    )
}

fun String.toStableUserId(): String {
    return trim()
        .lowercase()
        .map { character ->
            when {
                character in 'a'..'z' || character in '0'..'9' -> character
                else -> '_'
            }
        }
        .joinToString("")
        .trim('_')
        .ifBlank { "local_user" }
}

fun maskedToken(token: String): String {
    val parts = token.split(".")
    if (parts.size != 3) return "Invalid token"
    return "${parts.first().take(10)}...${parts.last().takeLast(6)}"
}
