package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.domain.models.WordProblemQuestion
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.ErrorRed
import com.mathmonsters.adventure.ui.theme.PrimaryBlue

/**
 * Treasure Path Word Problems - Applied math mini-game
 */
@Composable
fun TreasurePathGame(
    question: WordProblemQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    
    val isCorrect = selectedAnswer == question.correctAnswer
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "💎 Treasure Path 💎",
                style = MaterialTheme.typography.displaySmall,
                color = PrimaryBlue,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = "Solve the story to find the treasure!",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Treasure map decoration
        Text(
            text = "🗺️",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 80.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Story card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF8DC) // Cream color for parchment effect
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Story text
                Text(
                    text = question.story,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF4A3C2C), // Brown text for parchment
                    textAlign = TextAlign.Start,
                    lineHeight = 32.sp
                )
                
                Divider(
                    color = Color(0xFF8B7355),
                    thickness = 2.dp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                
                // Question
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryBlue,
                    textAlign = TextAlign.Start,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Answer options
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Choose your answer:",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            
            question.options.forEach { option ->
                TreasureOption(
                    value = option,
                    isSelected = selectedAnswer == option,
                    isCorrect = if (showFeedback) option == question.correctAnswer else null,
                    onClick = {
                        if (!showFeedback) {
                            selectedAnswer = option
                        }
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Submit button
        AnimatedVisibility(visible = selectedAnswer != null && !showFeedback) {
            MathButton(
                text = "FIND TREASURE",
                onClick = {
                    showFeedback = true
                    
                    kotlinx.coroutines.GlobalScope.launch {
                        kotlinx.coroutines.delay(1500)
                        onAnswer(isCorrect)
                    }
                },
                backgroundColor = PrimaryBlue,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
        
        // Feedback
        AnimatedVisibility(visible = showFeedback) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (isCorrect) {
                    Text(
                        text = "💰",
                        style = MaterialTheme.typography.displayLarge,
                        fontSize = 80.sp
                    )
                }
                
                Text(
                    text = if (isCorrect) "🎉 Treasure found!" else "Keep searching!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (isCorrect) CorrectGreen else ErrorRed,
                    textAlign = TextAlign.Center
                )
                
                if (isCorrect) {
                    Text(
                        text = "You solved the puzzle!",
                        style = MaterialTheme.typography.titleMedium,
                        color = CorrectGreen
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun TreasureOption(
    value: Int,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false && isSelected -> ErrorRed
        isSelected -> PrimaryBlue.copy(alpha = 0.3f)
        else -> Color.White
    }
    
    val borderColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false && isSelected -> ErrorRed
        isSelected -> PrimaryBlue
        else -> Color.Gray
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 6.dp else 2.dp
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = if (isSelected) 3.dp else 1.dp,
                    color = borderColor,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.headlineLarge,
                color = if (isCorrect != null) Color.White else MaterialTheme.colorScheme.primary
            )
            
            if (isCorrect == true) {
                Text("✓", style = MaterialTheme.typography.headlineLarge, color = Color.White)
            } else if (isCorrect == false && isSelected) {
                Text("✗", style = MaterialTheme.typography.headlineLarge, color = Color.White)
            }
        }
    }
}
