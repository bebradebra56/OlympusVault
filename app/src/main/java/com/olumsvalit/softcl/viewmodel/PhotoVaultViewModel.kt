package com.olumsvalit.softcl.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.data.database.VaultDatabase
import com.olumsvalit.softcl.data.model.VaultPhoto
import com.olumsvalit.softcl.data.repository.VaultRepository
import com.olumsvalit.softcl.util.FileManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PhotoVaultViewModel(application: Application) : AndroidViewModel(application) {
    
    private val database = VaultDatabase.getDatabase(application)
    private val repository = VaultRepository(
        database.vaultPhotoDao(),
        database.vaultFileDao(),
        database.secretNoteDao(),
        database.passwordEntryDao(),
        database.categoryDao()
    )
    
    val photos = repository.getAllPhotos().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    
    fun addPhoto(uri: Uri, mimeType: String) {
        viewModelScope.launch {
            val file = FileManager.copyFileToInternalStorage(
                getApplication(),
                uri,
                "photos"
            )
            
            file?.let {
                val fileName = FileManager.getFileName(getApplication(), uri) 
                    ?: "photo_${System.currentTimeMillis()}"
                val size = FileManager.getFileSize(getApplication(), uri)
                
                val photo = VaultPhoto(
                    fileName = fileName,
                    filePath = it.absolutePath,
                    mimeType = mimeType,
                    isVideo = mimeType.startsWith("video/"),
                    size = size
                )
                
                repository.insertPhoto(photo)
            }
        }
    }
    
    fun deletePhoto(photo: VaultPhoto) {
        viewModelScope.launch {
            FileManager.deleteFile(photo.filePath)
            repository.deletePhoto(photo)
        }
    }
}

