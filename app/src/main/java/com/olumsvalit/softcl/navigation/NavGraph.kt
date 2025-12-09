package com.olumsvalit.softcl.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.olumsvalit.softcl.ui.screens.*

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Auth.route) {
            AuthScreen(
                onAuthSuccess = {
                    navController.navigate(Screen.MainHall.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.MainHall.route) {
            MainHallScreen(
                onNavigateToPhotoVault = {
                    navController.navigate(Screen.PhotoVault.route)
                },
                onNavigateToFileVault = {
                    navController.navigate(Screen.FileVault.route)
                },
                onNavigateToSecretNotes = {
                    navController.navigate(Screen.SecretNotes.route)
                },
                onNavigateToPasswordManager = {
                    navController.navigate(Screen.PasswordManager.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.PhotoVault.route) {
            PhotoVaultScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.FileVault.route) {
            FileVaultScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SecretNotes.route) {
            SecretNotesScreen(
                onBack = { navController.popBackStack() },
                onEditNote = { noteId ->
                    navController.navigate(Screen.NoteEditor.createRoute(noteId))
                }
            )
        }

        composable(
            route = Screen.NoteEditor.route,
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: 0L
            NoteEditorScreen(
                noteId = noteId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PasswordManager.route) {
            PasswordManagerScreen(
                onBack = { navController.popBackStack() },
                onEditPassword = { passwordId ->
                    navController.navigate(Screen.PasswordEditor.createRoute(passwordId))
                }
            )
        }

        composable(
            route = Screen.PasswordEditor.route,
            arguments = listOf(
                navArgument("passwordId") {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { backStackEntry ->
            val passwordId = backStackEntry.arguments?.getLong("passwordId") ?: 0L
            PasswordEditorScreen(
                passwordId = passwordId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

