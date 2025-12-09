package com.olumsvalit.softcl.rtgjoro.data.utils

import android.util.Log
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.delay
import kotlinx.coroutines.tasks.await
import java.lang.Exception

class OlympusVaultPushToken {

    suspend fun olympusVaultGetToken(
        olympusVaultMaxAttempts: Int = 7,
        olympusVaultDelayMs: Long = 1500
    ): String {

        repeat(olympusVaultMaxAttempts - 1) {
            try {
                val olympusVaultToken = FirebaseMessaging.getInstance().token.await()
                return olympusVaultToken
            } catch (e: Exception) {
                Log.e(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Token error (attempt ${it + 1}): ${e.message}")
                delay(olympusVaultDelayMs)
            }
        }

        return try {
            FirebaseMessaging.getInstance().token.await()
        } catch (e: Exception) {
            Log.e(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Token error final: ${e.message}")
            "null"
        }
    }


}