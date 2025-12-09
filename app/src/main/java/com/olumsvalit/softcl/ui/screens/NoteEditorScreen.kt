package com.olumsvalit.softcl.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.olumsvalit.softcl.data.model.SecretNote
import com.olumsvalit.softcl.ui.components.GoldenButton
import com.olumsvalit.softcl.ui.components.OlympusTextField
import com.olumsvalit.softcl.ui.theme.*
import com.olumsvalit.softcl.viewmodel.NotesViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditorScreen(
    noteId: Long,
    onBack: () -> Unit,
    viewModel: NotesViewModel = viewModel()
) {
    val notes by viewModel.notes.collectAsState()
    val existingNote = remember(notes, noteId) {
        notes.find { it.id == noteId }
    }
    
    var title by remember { mutableStateOf(existingNote?.title ?: "") }
    var content by remember { mutableStateOf(existingNote?.content ?: "") }
    val scope = rememberCoroutineScope()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (noteId == 0L) "Create Note" else "Edit Note",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OlympusTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = "Title"
                )
                
                OlympusTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = "Note Content",
                    singleLine = false,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
                
                GoldenButton(
                    text = if (noteId == 0L) "CREATE NOTE" else "UPDATE NOTE",
                    onClick = {
                        scope.launch {
                            if (noteId == 0L) {
                                viewModel.addNote(title, content)
                            } else {
                                existingNote?.let {
                                    viewModel.updateNote(
                                        it.copy(
                                            title = title,
                                            content = content
                                        )
                                    )
                                }
                            }
                            onBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = title.isNotBlank() && content.isNotBlank()
                )
            }
        }
    }
}

