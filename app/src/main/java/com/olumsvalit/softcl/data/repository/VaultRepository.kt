package com.olumsvalit.softcl.data.repository

import com.olumsvalit.softcl.data.dao.*
import com.olumsvalit.softcl.data.model.*
import kotlinx.coroutines.flow.Flow

class VaultRepository(
    private val photoDao: VaultPhotoDao,
    private val fileDao: VaultFileDao,
    private val noteDao: SecretNoteDao,
    private val passwordDao: PasswordEntryDao,
    private val categoryDao: CategoryDao
) {
    
    // Photos
    fun getAllPhotos(): Flow<List<VaultPhoto>> = photoDao.getAllPhotos()
    fun getPhotosByCategory(categoryId: Long): Flow<List<VaultPhoto>> = 
        photoDao.getPhotosByCategory(categoryId)
    suspend fun insertPhoto(photo: VaultPhoto) = photoDao.insertPhoto(photo)
    suspend fun deletePhoto(photo: VaultPhoto) = photoDao.deletePhoto(photo)
    
    // Files
    fun getAllFiles(): Flow<List<VaultFile>> = fileDao.getAllFiles()
    fun getFilesByCategory(categoryId: Long): Flow<List<VaultFile>> = 
        fileDao.getFilesByCategory(categoryId)
    suspend fun insertFile(file: VaultFile) = fileDao.insertFile(file)
    suspend fun deleteFile(file: VaultFile) = fileDao.deleteFile(file)
    
    // Notes
    fun getAllNotes(): Flow<List<SecretNote>> = noteDao.getAllNotes()
    suspend fun getNoteById(id: Long) = noteDao.getNoteById(id)
    suspend fun insertNote(note: SecretNote) = noteDao.insertNote(note)
    suspend fun updateNote(note: SecretNote) = noteDao.updateNote(note)
    suspend fun deleteNote(note: SecretNote) = noteDao.deleteNote(note)
    
    // Passwords
    fun getAllPasswords(): Flow<List<PasswordEntry>> = passwordDao.getAllPasswords()
    fun getPasswordsByCategory(categoryId: Long): Flow<List<PasswordEntry>> = 
        passwordDao.getPasswordsByCategory(categoryId)
    suspend fun getPasswordById(id: Long) = passwordDao.getPasswordById(id)
    suspend fun insertPassword(password: PasswordEntry) = passwordDao.insertPassword(password)
    suspend fun updatePassword(password: PasswordEntry) = passwordDao.updatePassword(password)
    suspend fun deletePassword(password: PasswordEntry) = passwordDao.deletePassword(password)
    
    // Categories
    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()
    fun getCategoriesByType(type: CategoryType): Flow<List<Category>> = 
        categoryDao.getCategoriesByType(type)
    suspend fun insertCategory(category: Category) = categoryDao.insertCategory(category)
    suspend fun deleteCategory(category: Category) = categoryDao.deleteCategory(category)
}

