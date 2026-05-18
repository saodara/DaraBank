package com.dara.mobilebankingapp.domain

const val FirebaseUsersCollection = "users"
const val FirebaseBankingCollection = "banking"
const val FirebaseBankingDocument = "snapshot"

expect class FirebaseBankingStore(userId: String) {
    fun saveSnapshot(payload: FirebaseSyncPayload, onResult: (String) -> Unit)
    fun loadSnapshot(onResult: (FirebaseSyncPayload?) -> Unit)
}
