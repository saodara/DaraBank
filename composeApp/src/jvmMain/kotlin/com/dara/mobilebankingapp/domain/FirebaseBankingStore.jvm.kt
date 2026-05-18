package com.dara.mobilebankingapp.domain

actual class FirebaseBankingStore actual constructor(
    private val userId: String,
) {
    actual fun saveSnapshot(payload: FirebaseSyncPayload, onResult: (String) -> Unit) {
        onResult("Firestore not supported on Desktop/JVM")
    }

    actual fun loadSnapshot(onResult: (FirebaseSyncPayload?) -> Unit) {
        onResult(null)
    }
}
