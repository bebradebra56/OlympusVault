package com.olumsvalit.softcl.data.dao

import androidx.room.*
import com.olumsvalit.softcl.data.model.PasswordEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface PasswordEntryDao {
    @Query("SELECT * FROM password_entries ORDER BY dateModified DESC")
    fun getAllPasswords(): Flow<List<PasswordEntry>>
    
    @Query("SELECT * FROM password_entries WHERE categoryId = :categoryId ORDER BY dateModified DESC")
    fun getPasswordsByCategory(categoryId: Long): Flow<List<PasswordEntry>>
    
    @Query("SELECT * FROM password_entries WHERE id = :id")
    suspend fun getPasswordById(id: Long): PasswordEntry?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPassword(password: PasswordEntry): Long
    
    @Update
    suspend fun updatePassword(password: PasswordEntry)
    
    @Delete
    suspend fun deletePassword(password: PasswordEntry)
    
    @Query("DELETE FROM password_entries WHERE id = :id")
    suspend fun deletePasswordById(id: Long)
}

