package com.olumsvalit.softcl.data.database

import androidx.room.TypeConverter
import com.olumsvalit.softcl.data.model.CategoryType

class Converters {
    @TypeConverter
    fun fromCategoryType(value: CategoryType): String {
        return value.name
    }
    
    @TypeConverter
    fun toCategoryType(value: String): CategoryType {
        return CategoryType.valueOf(value)
    }
}

