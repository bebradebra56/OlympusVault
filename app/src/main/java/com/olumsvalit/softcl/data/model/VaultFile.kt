package com.olumsvalit.softcl.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vault_files")
data class VaultFile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fileName: String,
    val filePath: String,
    val mimeType: String,
    val categoryId: Long? = null,
    val dateAdded: Long = System.currentTimeMillis(),
    val size: Long = 0
)

