package com.dara.mobilebankingapp.domain

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FacebookAuthProvider
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.GoogleAuthProvider
import dev.gitlive.firebase.auth.PhoneAuthProvider
import dev.gitlive.firebase.auth.auth

private val emailPattern = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")
private val phoneCharacters = Regex("[\\s\\-()]")

data class RegisteredUser(
    val fullName: String,
    val email: String,
    val phoneNumber: String,
    val password: String,
    val provider: String = "password",
)

sealed class AuthResult {
    data class Success(val session: AuthSession) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

class FirebaseAuthStore {
    private val auth = Firebase.auth

    suspend fun registerWithEmail(
        fullName: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
    ): AuthResult {
        val normalizedName = fullName.trim()
        val normalizedEmail = email.trim().lowercase()
        val normalizedPhone = normalizePhoneNumber(phoneNumber).orEmpty()

        if (normalizedName.length < 2) return AuthResult.Error("Enter your full name.")
        if (!emailPattern.matches(normalizedEmail)) return AuthResult.Error("Enter a valid email address.")
        if (phoneNumber.isNotBlank() && normalizedPhone.isBlank()) return AuthResult.Error("Enter a valid phone number.")
        if (password.length < 8) return AuthResult.Error("Password must be at least 8 characters.")
        if (password != confirmPassword) return AuthResult.Error("Passwords do not match.")

        return runCatching {
            auth.createUserWithEmailAndPassword(normalizedEmail, password)
        }.fold(
            onSuccess = { result ->
                result.user?.toAuthSession(
                    fallbackName = normalizedName,
                    fallbackEmail = normalizedEmail,
                    fallbackPhone = normalizedPhone,
                    provider = "password",
                )?.let(AuthResult::Success)
                    ?: AuthResult.Error("Firebase did not return a user account.")
            },
            onFailure = { AuthResult.Error(it.toAuthMessage("Create account failed")) },
        )
    }

    suspend fun signInWithEmail(identifier: String, password: String): AuthResult {
        val normalizedEmail = identifier.trim().lowercase()
        if (!emailPattern.matches(normalizedEmail)) return AuthResult.Error("Enter a valid email address.")
        if (password.isBlank()) return AuthResult.Error("Enter your password.")

        return runCatching {
            auth.signInWithEmailAndPassword(normalizedEmail, password)
        }.fold(
            onSuccess = { result ->
                result.user?.toAuthSession(
                    fallbackName = normalizedEmail.substringBefore("@"),
                    fallbackEmail = normalizedEmail,
                    provider = "password",
                )?.let(AuthResult::Success)
                    ?: AuthResult.Error("Firebase did not return a user account.")
            },
            onFailure = { AuthResult.Error(it.toAuthMessage("Sign in failed")) },
        )
    }

    suspend fun signInWithGoogleToken(idToken: String, accessToken: String = ""): AuthResult {
        if (idToken.isBlank() && accessToken.isBlank()) {
            return AuthResult.Error("Google sign-in needs a Google ID token or access token.")
        }
        val credential = GoogleAuthProvider.credential(
            idToken = idToken.ifBlank { null },
            accessToken = accessToken.ifBlank { null },
        )
        return signInWithCredential("google", credential)
    }

    suspend fun signInWithFacebookToken(accessToken: String): AuthResult {
        if (accessToken.isBlank()) return AuthResult.Error("Facebook sign-in needs an access token.")
        return signInWithCredential("facebook", FacebookAuthProvider.credential(accessToken))
    }

    suspend fun signInWithPhoneCode(phoneNumber: String, verificationId: String, smsCode: String): AuthResult {
        val normalizedPhone = normalizePhoneNumber(phoneNumber)
            ?: return AuthResult.Error("Enter a valid phone number.")
        if (verificationId.isBlank()) return AuthResult.Error("Enter the Firebase verification ID.")
        if (smsCode.isBlank()) return AuthResult.Error("Enter the SMS code.")

        val credential = PhoneAuthProvider(auth).credential(verificationId, smsCode)
        return signInWithCredential("phone", credential, fallbackPhone = normalizedPhone)
    }

    suspend fun signInWithCustomToken(customToken: String): AuthResult {
        if (customToken.isBlank()) {
            return AuthResult.Error("Other provider sign-in needs a Firebase custom token.")
        }

        return runCatching {
            auth.signInWithCustomToken(customToken)
        }.fold(
            onSuccess = { result ->
                result.user?.toAuthSession(
                    fallbackName = "Mobile Customer",
                    provider = "custom",
                )?.let(AuthResult::Success)
                    ?: AuthResult.Error("Firebase did not return a user account.")
            },
            onFailure = { AuthResult.Error(it.toAuthMessage("Custom provider sign-in failed")) },
        )
    }

    suspend fun sendPasswordReset(email: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        if (!emailPattern.matches(normalizedEmail)) return AuthResult.Error("Enter a valid email address.")

        return runCatching {
            auth.sendPasswordResetEmail(normalizedEmail)
        }.fold(
            onSuccess = {
                AuthResult.Error("Password reset email sent.")
            },
            onFailure = { AuthResult.Error(it.toAuthMessage("Reset failed")) },
        )
    }

    private suspend fun signInWithCredential(
        provider: String,
        credential: dev.gitlive.firebase.auth.AuthCredential,
        fallbackPhone: String = "",
    ): AuthResult {
        return runCatching {
            auth.signInWithCredential(credential)
        }.fold(
            onSuccess = { result ->
                result.user?.toAuthSession(
                    fallbackName = provider.replaceFirstChar { it.uppercase() },
                    fallbackPhone = fallbackPhone,
                    provider = provider,
                )?.let(AuthResult::Success)
                    ?: AuthResult.Error("Firebase did not return a user account.")
            },
            onFailure = { AuthResult.Error(it.toAuthMessage("${provider.replaceFirstChar { char -> char.uppercase() }} sign-in failed")) },
        )
    }
}

private suspend fun FirebaseUser.toAuthSession(
    fallbackName: String,
    fallbackEmail: String = "",
    fallbackPhone: String = "",
    provider: String,
): AuthSession {
    val resolvedEmail = email.orEmpty().ifBlank { fallbackEmail }
    val resolvedPhone = phoneNumber.orEmpty().ifBlank { fallbackPhone }
    return AuthSession(
        userId = uid,
        userName = displayName.orEmpty().ifBlank { fallbackName },
        email = resolvedEmail,
        phoneNumber = resolvedPhone,
        provider = provider,
        token = getIdToken(forceRefresh = false).orEmpty(),
        expiresAt = "Firebase session",
    )
}

private fun Throwable.toAuthMessage(prefix: String): String {
    val detail = message?.takeIf { it.isNotBlank() } ?: "Check Firebase Authentication setup."
    return "$prefix: $detail"
}

fun normalizePhoneNumber(input: String): String? {
    val compact = input.replace(phoneCharacters, "")
    val digits = when {
        compact.startsWith("+855") -> compact.drop(4)
        compact.startsWith("855") -> compact.drop(3)
        compact.startsWith("0") -> compact.drop(1)
        else -> return null
    }

    return if (digits.length in 8..9 && digits.all { it.isDigit() }) {
        "+855$digits"
    } else {
        null
    }
}
