package com.olumsvalit.softcl.navigation

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object MainHall : Screen("main_hall")
    object PhotoVault : Screen("photo_vault")
    object FileVault : Screen("file_vault")
    object SecretNotes : Screen("secret_notes")
    object NoteEditor : Screen("note_editor/{noteId}") {
        fun createRoute(noteId: Long = 0) = "note_editor/$noteId"
    }
    object PasswordManager : Screen("password_manager")
    object PasswordEditor : Screen("password_editor/{passwordId}") {
        fun createRoute(passwordId: Long = 0) = "password_editor/$passwordId"
    }
    object Settings : Screen("settings")
}

