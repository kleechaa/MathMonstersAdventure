package com.mathmonsters.adventure.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.components.MonsterAvatar
import com.mathmonsters.adventure.ui.components.RewardDisplay
import com.mathmonsters.adventure.ui.theme.BackgroundLight
import com.mathmonsters.adventure.ui.theme.PrimaryPink
import com.mathmonsters.adventure.ui.theme.PrimaryPurple
import com.mathmonsters.adventure.ui.viewmodels.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onPlayClick: () -> Unit,
    onParentsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentPlayer by viewModel.currentPlayer.collectAsState()
    val allPlayers by viewModel.allPlayers.collectAsState()
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Title and player info
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "MATH MONSTERS",
                    style = MaterialTheme.typography.displayLarge,
                    color = PrimaryPurple,
                    textAlign = TextAlign.Center
                )
                
                Text(
                    text = "ADVENTURE",
                    style = MaterialTheme.typography.displayMedium,
                    color = PrimaryPink,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Player avatar and info
                currentPlayer?.let { player ->
                    MonsterAvatar(
                        monsterId = player.avatarMonster,
                        color = Color(android.graphics.Color.parseColor(player.avatarColor)),
                        size = 120
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Welcome, ${player.name}!",
                        style = MaterialTheme.typography.headlineLarge
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    RewardDisplay(
                        coins = player.totalCoins,
                        stars = player.totalStars
                    )
                }
            }
            
            // Action buttons
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (currentPlayer != null) {
                    MathButton(
                        text = "PLAY",
                        onClick = onPlayClick,
                        backgroundColor = PrimaryPurple,
                        modifier = Modifier.fillMaxWidth(0.8f)
                    )
                    
                    MathButton(
                        text = "SWITCH PLAYER",
                        onClick = { /* Show player selector dialog */ },
                        backgroundColor = PrimaryPink,
                        modifier = Modifier.fillMaxWidth(0.6f)
                    )
                } else {
                    MathButton(
                        text = "CREATE PLAYER",
                        onClick = { /* Show create player dialog */ },
                        backgroundColor = PrimaryPurple,
                        modifier = Modifier.fillMaxWidth(0.8f)
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                TextButton(onClick = onParentsClick) {
                    Text(
                        text = "👨‍👩‍👧 Parents",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
