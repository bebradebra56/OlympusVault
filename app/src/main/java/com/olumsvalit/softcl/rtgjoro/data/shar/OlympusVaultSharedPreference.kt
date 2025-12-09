package com.olumsvalit.softcl.rtgjoro.data.shar

import android.content.Context
import androidx.core.content.edit

class OlympusVaultSharedPreference(context: Context) {
    private val olympusVaultPrefs = context.getSharedPreferences("olympusVaultSharedPrefsAb", Context.MODE_PRIVATE)

    var olympusVaultSavedUrl: String
        get() = olympusVaultPrefs.getString(OLYMPUS_VAULT_SAVED_URL, "") ?: ""
        set(value) = olympusVaultPrefs.edit { putString(OLYMPUS_VAULT_SAVED_URL, value) }

    var olympusVaultExpired : Long
        get() = olympusVaultPrefs.getLong(OLYMPUS_VAULT_EXPIRED, 0L)
        set(value) = olympusVaultPrefs.edit { putLong(OLYMPUS_VAULT_EXPIRED, value) }

    var olympusVaultAppState: Int
        get() = olympusVaultPrefs.getInt(OLYMPUS_VAULT_APPLICATION_STATE, 0)
        set(value) = olympusVaultPrefs.edit { putInt(OLYMPUS_VAULT_APPLICATION_STATE, value) }

    var olympusVaultNotificationRequest: Long
        get() = olympusVaultPrefs.getLong(OLYMPUS_VAULT_NOTIFICAITON_REQUEST, 0L)
        set(value) = olympusVaultPrefs.edit { putLong(OLYMPUS_VAULT_NOTIFICAITON_REQUEST, value) }

    var olympusVaultNotificationRequestedBefore: Boolean
        get() = olympusVaultPrefs.getBoolean(OLYMPUS_VAULT_NOTIFICATION_REQUEST_BEFORE, false)
        set(value) = olympusVaultPrefs.edit { putBoolean(
            OLYMPUS_VAULT_NOTIFICATION_REQUEST_BEFORE, value) }

    companion object {
        private const val OLYMPUS_VAULT_SAVED_URL = "olympusVaultSavedUrl"
        private const val OLYMPUS_VAULT_EXPIRED = "olympusVaultExpired"
        private const val OLYMPUS_VAULT_APPLICATION_STATE = "olympusVaultApplicationState"
        private const val OLYMPUS_VAULT_NOTIFICAITON_REQUEST = "olympusVaultNotificationRequest"
        private const val OLYMPUS_VAULT_NOTIFICATION_REQUEST_BEFORE = "olympusVaultNotificationRequestedBefore"
    }
}