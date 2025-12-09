package com.olumsvalit.softcl.data.dao

import androidx.room.*
import com.olumsvalit.softcl.data.model.SecretNote
import kotlinx.coroutines.flow.Flow

@Dao
interface SecretNoteDao {
    @Query("SELECT * FROM secret_notes ORDER BY dateModified DESC")
    fun getAllNotes(): Flow<List<SecretNote>>
    
    @Query("SELECT * FROM secret_notes WHERE id = :id")
    suspend fun getNoteById(id: Long): SecretNote?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: SecretNote): Long
    
    @Update
    suspend fun updateNote(note: SecretNote)
    
    @Delete
    suspend fun deleteNote(note: SecretNote)
    
    @Query("DELETE FROM secret_notes WHERE id = :id")
    suspend fun deleteNoteById(id: Long)
}

