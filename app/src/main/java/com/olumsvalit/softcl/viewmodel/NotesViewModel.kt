package com.olumsvalit.softcl.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.database.VaultDatabase
import com.olumsvalit.softcl.data.model.SecretNote
import com.olumsvalit.softcl.data.repository.VaultRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(application: Application) : AndroidViewModel(application) {
    
    private val database = VaultDatabase.getDatabase(application)
    private val repository = VaultRepository(
        database.vaultPhotoDao(),
        database.vaultFileDao(),
        database.secretNoteDao(),
        database.passwordEntryDao(),
        database.categoryDao()
    )
    
    val notes = repository.getAllNotes().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    
    fun addNote(title: String, content: String) {
        viewModelScope.launch {
            val note = SecretNote(
                title = title,
                content = content
            )
            repository.insertNote(note)
        }
    }
    
    fun updateNote(note: SecretNote) {
        viewModelScope.launch {
            repository.updateNote(note.copy(dateModified = System.currentTimeMillis()))
        }
    }
    
    fun deleteNote(note: SecretNote) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}

