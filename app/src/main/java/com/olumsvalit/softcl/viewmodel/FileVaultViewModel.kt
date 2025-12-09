package com.olumsvalit.softcl.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.database.VaultDatabase
import com.olumsvalit.softcl.data.model.VaultFile
import com.olumsvalit.softcl.data.repository.VaultRepository
import com.olumsvalit.softcl.util.FileManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FileVaultViewModel(application: Application) : AndroidViewModel(application) {
    
    private val database = VaultDatabase.getDatabase(application)
    private val repository = VaultRepository(
        database.vaultPhotoDao(),
        database.vaultFileDao(),
        database.secretNoteDao(),
        database.passwordEntryDao(),
        database.categoryDao()
    )
    
    val files = repository.getAllFiles().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    
    fun addFile(uri: Uri, mimeType: String) {
        viewModelScope.launch {
            val file = FileManager.copyFileToInternalStorage(
                getApplication(),
                uri,
                "files"
            )
            
            file?.let {
                val fileName = FileManager.getFileName(getApplication(), uri) 
                    ?: "file_${System.currentTimeMillis()}"
                val size = FileManager.getFileSize(getApplication(), uri)
                
                val vaultFile = VaultFile(
                    fileName = fileName,
                    filePath = it.absolutePath,
                    mimeType = mimeType,
                    size = size
                )
                
                repository.insertFile(vaultFile)
            }
        }
    }
    
    fun deleteFile(file: VaultFile) {
        viewModelScope.launch {
            FileManager.deleteFile(file.filePath)
            repository.deleteFile(file)
        }
    }
}

