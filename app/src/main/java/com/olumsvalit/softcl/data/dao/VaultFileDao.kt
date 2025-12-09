package com.olumsvalit.softcl.data.dao

import androidx.room.*
import com.olumsvalit.softcl.data.model.VaultFile
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultFileDao {
    @Query("SELECT * FROM vault_files ORDER BY dateAdded DESC")
    fun getAllFiles(): Flow<List<VaultFile>>
    
    @Query("SELECT * FROM vault_files WHERE categoryId = :categoryId ORDER BY dateAdded DESC")
    fun getFilesByCategory(categoryId: Long): Flow<List<VaultFile>>
    
    @Query("SELECT * FROM vault_files WHERE id = :id")
    suspend fun getFileById(id: Long): VaultFile?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFile(file: VaultFile): Long
    
    @Delete
    suspend fun deleteFile(file: VaultFile)
    
    @Query("DELETE FROM vault_files WHERE id = :id")
    suspend fun deleteFileById(id: Long)
}

