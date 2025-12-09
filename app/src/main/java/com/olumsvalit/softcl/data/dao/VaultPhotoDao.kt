package com.olumsvalit.softcl.data.dao

import androidx.room.*
import com.olumsvalit.softcl.data.model.VaultPhoto
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultPhotoDao {
    @Query("SELECT * FROM vault_photos ORDER BY dateAdded DESC")
    fun getAllPhotos(): Flow<List<VaultPhoto>>
    
    @Query("SELECT * FROM vault_photos WHERE categoryId = :categoryId ORDER BY dateAdded DESC")
    fun getPhotosByCategory(categoryId: Long): Flow<List<VaultPhoto>>
    
    @Query("SELECT * FROM vault_photos WHERE id = :id")
    suspend fun getPhotoById(id: Long): VaultPhoto?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: VaultPhoto): Long
    
    @Delete
    suspend fun deletePhoto(photo: VaultPhoto)
    
    @Query("DELETE FROM vault_photos WHERE id = :id")
    suspend fun deletePhotoById(id: Long)
}

