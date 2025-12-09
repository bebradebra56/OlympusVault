package com.olumsvalit.softcl.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olumsvalit.softcl.R
import com.olumsvalit.softcl.ui.components.VaultCard
import com.olumsvalit.softcl.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainHallScreen(
    onNavigateToPhotoVault: () -> Unit,
    onNavigateToFileVault: () -> Unit,
    onNavigateToSecretNotes: () -> Unit,
    onNavigateToPasswordManager: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "divine_light")
    val divineLight by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "light"
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "OLYMPUS VAULT",
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Temple of Divine Storage",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            letterSpacing = 1.sp
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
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
            // Divine light from above
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                LightningYellow.copy(alpha = 0.1f * divineLight),
                                Color.Transparent
                            )
                        )
                    )
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "⚡",
                    style = MaterialTheme.typography.displayLarge,
                    textAlign = TextAlign.Center
                )
                
                Text(
                    text = "Enter the Sacred Halls",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
                
                Text(
                    text = "Protected by the Gods",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        VaultCard(
                            title = "Vault Photos",
                            icon = {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.photo_svgrepo_com) ,
                                    contentDescription = "Photos",
                                    modifier = Modifier.size(48.dp),
                                    tint = OlympusGold
                                )
                            },
                            onClick = onNavigateToPhotoVault
                        )
                    }
                    
                    item {
                        VaultCard(
                            title = "Vault Files",
                            icon = {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.attach_file),
                                    contentDescription = "Files",
                                    modifier = Modifier.size(48.dp),
                                    tint = OlympusGold
                                )
                            },
                            onClick = onNavigateToFileVault
                        )
                    }
                    
                    item {
                        VaultCard(
                            title = "Secret Notes",
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Notes",
                                    modifier = Modifier.size(48.dp),
                                    tint = OlympusGold
                                )
                            },
                            onClick = onNavigateToSecretNotes
                        )
                    }
                    
                    item {
                        VaultCard(
                            title = "Password Keep",
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Passwords",
                                    modifier = Modifier.size(48.dp),
                                    tint = OlympusGold
                                )
                            },
                            onClick = onNavigateToPasswordManager
                        )
                    }
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                Text(
                    text = "🏛️ Protected by Olympus 🏛️",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

