package com.olumsvalit.softcl.rtgjoro.domain.model

import com.google.gson.annotations.SerializedName


data class OlympusVaultEntity (
    @SerializedName("ok")
    val olympusVaultOk: String,
    @SerializedName("url")
    val olympusVaultUrl: String,
    @SerializedName("expires")
    val olympusVaultExpires: Long,
)