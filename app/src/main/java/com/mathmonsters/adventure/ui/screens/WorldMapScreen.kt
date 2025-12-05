package com.mathmonsters.adventure.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.ui.components.MathCard
import com.mathmonsters.adventure.ui.components.ProgressBar
import com.mathmonsters.adventure.ui.components.StarRating
import com.mathmonsters.adventure.ui.theme.BackgroundLight
import com.mathmonsters.adventure.ui.viewmodels.WorldMapViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorldMapScreen(
    viewModel: WorldMapViewModel,
    onRegionClick: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val regions by viewModel.regions.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("World Map") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Choose Your Adventure!",
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            items(regions) { region ->
                MathCard(
                    title = region.name,
                    subtitle = region.description,
                    color = Color(android.graphics.Color.parseColor(region.colorTheme)),
                    isLocked = !region.isUnlocked,
                    onClick = { if (region.isUnlocked) onRegionClick(region.id) }
                ) {
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    ProgressBar(
                        current = region.completedLevels,
                        total = region.totalLevels,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        StarRating(
                            stars = minOf(region.stars / 10, 3),
                            maxStars = 3
                        )
                        
                        Text(
                            text = "${region.stars} ⭐",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
