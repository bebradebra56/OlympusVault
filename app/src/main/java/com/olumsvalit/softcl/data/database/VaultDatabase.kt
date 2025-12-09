package com.olumsvalit.softcl.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.olumsvalit.softcl.data.dao.*
import com.olumsvalit.softcl.data.model.*

@Database(
    entities = [
        VaultPhoto::class,
        VaultFile::class,
        SecretNote::class,
        PasswordEntry::class,
        Category::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class VaultDatabase : RoomDatabase() {
    
    abstract fun vaultPhotoDao(): VaultPhotoDao
    abstract fun vaultFileDao(): VaultFileDao
    abstract fun secretNoteDao(): SecretNoteDao
    abstract fun passwordEntryDao(): PasswordEntryDao
    abstract fun categoryDao(): CategoryDao
    
    companion object {
        @Volatile
        private var INSTANCE: VaultDatabase? = null
        
        fun getDatabase(context: Context): VaultDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VaultDatabase::class.java,
                    "olympus_vault_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

