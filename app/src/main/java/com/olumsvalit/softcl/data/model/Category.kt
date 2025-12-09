package com.olumsvalit.softcl.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: CategoryType,
    val dateCreated: Long = System.currentTimeMillis()
)

enum class CategoryType {
    PHOTO, FILE, PASSWORD
}

