package com.olumsvalit.softcl.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.database.VaultDatabase
import com.olumsvalit.softcl.data.model.PasswordEntry
import com.olumsvalit.softcl.data.repository.VaultRepository
import com.olumsvalit.softcl.util.CryptoManager
import com.olumsvalit.softcl.util.PasswordGenerator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PasswordViewModel(application: Application) : AndroidViewModel(application) {
    
    private val database = VaultDatabase.getDatabase(application)
    private val repository = VaultRepository(
        database.vaultPhotoDao(),
        database.vaultFileDao(),
        database.secretNoteDao(),
        database.passwordEntryDao(),
        database.categoryDao()
    )
    
    val passwords = repository.getAllPasswords().map { list ->
        list.map { entry ->
            entry.copy(password = CryptoManager.decrypt(entry.password))
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    
    fun addPassword(title: String, username: String, password: String, website: String, notes: String) {
        viewModelScope.launch {
            val encryptedPassword = CryptoManager.encrypt(password)
            val entry = PasswordEntry(
                title = title,
                username = username,
                password = encryptedPassword,
                website = website,
                notes = notes
            )
            repository.insertPassword(entry)
        }
    }
    
    fun updatePassword(entry: PasswordEntry) {
        viewModelScope.launch {
            val encryptedPassword = CryptoManager.encrypt(entry.password)
            repository.updatePassword(
                entry.copy(
                    password = encryptedPassword,
                    dateModified = System.currentTimeMillis()
                )
            )
        }
    }
    
    fun deletePassword(entry: PasswordEntry) {
        viewModelScope.launch {
            repository.deletePassword(entry)
        }
    }
    
    fun generatePassword(
        length: Int = 16,
        includeUppercase: Boolean = true,
        includeLowercase: Boolean = true,
        includeDigits: Boolean = true,
        includeSpecial: Boolean = true
    ): String {
        return PasswordGenerator.generate(
            length, includeUppercase, includeLowercase, includeDigits, includeSpecial
        )
    }
}

