package com.olumsvalit.softcl.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "secret_notes")
data class SecretNote(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val content: String,
    val dateCreated: Long = System.currentTimeMillis(),
    val dateModified: Long = System.currentTimeMillis()
)

