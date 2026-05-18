package com.dara.mobilebankingapp.domain

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

actual class FirebaseBankingStore actual constructor(
    private val userId: String,
) {
    private val db = Firebase.firestore
    private val scope = CoroutineScope(Dispatchers.Default)

    actual fun saveSnapshot(payload: FirebaseSyncPayload, onResult: (String) -> Unit) {
        scope.launch {
            try {
                db.collection(FirebaseUsersCollection)
                    .document(userId)
                    .collection(FirebaseBankingCollection)
                    .document(FirebaseBankingDocument)
                    .set(payload)
                withContext(Dispatchers.Main) {
                    onResult("Database synced to Firestore")
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onResult("Sync failed: ${e.message}")
                }
            }
        }
    }

    actual fun loadSnapshot(onResult: (FirebaseSyncPayload?) -> Unit) {
        scope.launch {
            try {
                val snapshot = db.collection(FirebaseUsersCollection)
                    .document(userId)
                    .collection(FirebaseBankingCollection)
                    .document(FirebaseBankingDocument)
                    .get()
                if (snapshot.exists) {
                    val data = snapshot.data<FirebaseSyncPayload>()
                    withContext(Dispatchers.Main) {
                        onResult(data)
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        onResult(null)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onResult(null)
                }
            }
        }
    }
}
