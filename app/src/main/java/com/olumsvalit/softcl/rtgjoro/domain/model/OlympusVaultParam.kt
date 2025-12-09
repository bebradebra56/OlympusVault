package com.olumsvalit.softcl.rtgjoro.domain.model

import com.google.gson.annotations.SerializedName


private const val OLYMPUS_VAULT_A = "com.olumsvalit.softcl"
private const val OLYMPUS_VAULT_B = "olympusvault-56d6e"
data class OlympusVaultParam (
    @SerializedName("af_id")
    val olympusVaultAfId: String,
    @SerializedName("bundle_id")
    val olympusVaultBundleId: String = OLYMPUS_VAULT_A,
    @SerializedName("os")
    val olympusVaultOs: String = "Android",
    @SerializedName("store_id")
    val olympusVaultStoreId: String = OLYMPUS_VAULT_A,
    @SerializedName("locale")
    val olympusVaultLocale: String,
    @SerializedName("push_token")
    val olympusVaultPushToken: String,
    @SerializedName("firebase_project_id")
    val olympusVaultFirebaseProjectId: String = OLYMPUS_VAULT_B,

    )