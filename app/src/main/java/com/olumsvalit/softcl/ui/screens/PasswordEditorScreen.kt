package com.olumsvalit.softcl.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.olumsvalit.softcl.data.model.PasswordEntry
import com.olumsvalit.softcl.ui.components.GoldenButton
import com.olumsvalit.softcl.ui.components.OlympusTextField
import com.olumsvalit.softcl.ui.theme.*
import com.olumsvalit.softcl.viewmodel.PasswordViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordEditorScreen(
    passwordId: Long,
    onBack: () -> Unit,
    viewModel: PasswordViewModel = viewModel()
) {
    val passwords by viewModel.passwords.collectAsState()
    val existingPassword = remember(passwords, passwordId) {
        passwords.find { it.id == passwordId }
    }
    
    var title by remember { mutableStateOf(existingPassword?.title ?: "") }
    var username by remember { mutableStateOf(existingPassword?.username ?: "") }
    var password by remember { mutableStateOf(existingPassword?.password ?: "") }
    var website by remember { mutableStateOf(existingPassword?.website ?: "") }
    var notes by remember { mutableStateOf(existingPassword?.notes ?: "") }
    
    var showGeneratorDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (passwordId == 0L) "Add Password" else "Edit Password",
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
                actions = {
                    IconButton(onClick = { showGeneratorDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Generate",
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
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OlympusTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = "Title"
                )
                
                OlympusTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = "Username"
                )
                
                OlympusTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Password"
                )
                
                OlympusTextField(
                    value = website,
                    onValueChange = { website = it },
                    label = "Website (optional)"
                )
                
                OlympusTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = "Notes (optional)",
                    singleLine = false,
                    maxLines = 4
                )
                
                GoldenButton(
                    text = if (passwordId == 0L) "SAVE PASSWORD" else "UPDATE PASSWORD",
                    onClick = {
                        scope.launch {
                            if (passwordId == 0L) {
                                viewModel.addPassword(title, username, password, website, notes)
                            } else {
                                existingPassword?.let {
                                    viewModel.updatePassword(
                                        it.copy(
                                            title = title,
                                            username = username,
                                            password = password,
                                            website = website,
                                            notes = notes
                                        )
                                    )
                                }
                            }
                            onBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = title.isNotBlank() && username.isNotBlank() && password.isNotBlank()
                )
            }
        }
    }
    
    // Password Generator Dialog
    if (showGeneratorDialog) {
        PasswordGeneratorDialog(
            onDismiss = { showGeneratorDialog = false },
            onGenerate = { generatedPassword ->
                password = generatedPassword
                showGeneratorDialog = false
            },
            viewModel = viewModel
        )
    }
}

@Composable
fun PasswordGeneratorDialog(
    onDismiss: () -> Unit,
    onGenerate: (String) -> Unit,
    viewModel: PasswordViewModel
) {
    var length by remember { mutableStateOf(16) }
    var includeUppercase by remember { mutableStateOf(true) }
    var includeLowercase by remember { mutableStateOf(true) }
    var includeDigits by remember { mutableStateOf(true) }
    var includeSpecial by remember { mutableStateOf(true) }
    var generatedPassword by remember { mutableStateOf("") }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Password Generator",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Length: $length",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Slider(
                    value = length.toFloat(),
                    onValueChange = { length = it.toInt() },
                    valueRange = 8f..32f,
                    steps = 24,
                    colors = SliderDefaults.colors(
                        thumbColor = OlympusGold,
                        activeTrackColor = OlympusGold,
                        inactiveTrackColor = MarbleGray
                    )
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Uppercase (A-Z)", color = MaterialTheme.colorScheme.onSurface)
                    Switch(
                        checked = includeUppercase,
                        onCheckedChange = { includeUppercase = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = OlympusGold,
                            checkedTrackColor = OlympusGold.copy(alpha = 0.5f)
                        )
                    )
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Lowercase (a-z)", color = MaterialTheme.colorScheme.onSurface)
                    Switch(
                        checked = includeLowercase,
                        onCheckedChange = { includeLowercase = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = OlympusGold,
                            checkedTrackColor = OlympusGold.copy(alpha = 0.5f)
                        )
                    )
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Digits (0-9)", color = MaterialTheme.colorScheme.onSurface)
                    Switch(
                        checked = includeDigits,
                        onCheckedChange = { includeDigits = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = OlympusGold,
                            checkedTrackColor = OlympusGold.copy(alpha = 0.5f)
                        )
                    )
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Special (!@#...)", color = MaterialTheme.colorScheme.onSurface)
                    Switch(
                        checked = includeSpecial,
                        onCheckedChange = { includeSpecial = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = OlympusGold,
                            checkedTrackColor = OlympusGold.copy(alpha = 0.5f)
                        )
                    )
                }
                
                if (generatedPassword.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(OlympusBlueDark, RoundedCornerShape(8.dp))
                            .border(1.dp, OlympusGold, RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = generatedPassword,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                
                Button(
                    onClick = {
                        generatedPassword = viewModel.generatePassword(
                            length, includeUppercase, includeLowercase, includeDigits, includeSpecial
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EtherealBlue,
                        contentColor = OlympusBlue
                    )
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("GENERATE")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { if (generatedPassword.isNotEmpty()) onGenerate(generatedPassword) },
                enabled = generatedPassword.isNotEmpty()
            ) {
                Text("USE PASSWORD", color = MaterialTheme.colorScheme.primary)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("CANCEL", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        },
        containerColor = MaterialTheme.colorScheme.surfaceVariant
    )
}

