package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.domain.models.MultiplicationQuestion
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.ErrorRed
import com.mathmonsters.adventure.ui.theme.TimesTowerRed

/**
 * Times Tower Run - Multiplication mini-game
 */
@Composable
fun TimesTowerRunGame(
    question: MultiplicationQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    var currentFloor by remember { mutableStateOf(0) }
    
    val correctAnswer = question.multiplicand * question.multiplier
    val isCorrect = selectedAnswer == correctAnswer
    
    LaunchedEffect(Unit) {
        // Animate climbing tower
        for (i in 0..3) {
            kotlinx.coroutines.delay(200)
            currentFloor = i
        }
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🏰 Times Tower 🏰",
                style = MaterialTheme.typography.displaySmall,
                color = TimesTowerRed,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = "Climb the tower by solving multiplication!",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Tower visualization
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            // Monster at top
            AnimatedVisibility(
                visible = currentFloor >= 3,
                enter = scaleIn() + fadeIn()
            ) {
                Text("👾", style = MaterialTheme.typography.displayLarge)
            }
            
            // Question display
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = TimesTowerRed.copy(alpha = 0.2f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(32.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = question.multiplicand.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Text(
                        text = "×",
                        style = MaterialTheme.typography.displayLarge,
                        color = TimesTowerRed
                    )
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Text(
                        text = question.multiplier.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Text(
                        text = "=",
                        style = MaterialTheme.typography.displayLarge,
                        color = TimesTowerRed
                    )
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Text(
                        text = "?",
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            
            // Tower floors
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                for (floor in 3 downTo 0) {
                    TowerFloor(
                        isActive = currentFloor >= floor,
                        width = 0.9f - (floor * 0.1f)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Answer options
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            question.options.chunked(2).forEach { rowOptions ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowOptions.forEach { option ->
                        AnswerFloor(
                            value = option,
                            isSelected = selectedAnswer == option,
                            isCorrect = if (showFeedback) option == correctAnswer else null,
                            onClick = {
                                if (!showFeedback) {
                                    selectedAnswer = option
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    
                    // Add spacer if odd number of options in row
                    if (rowOptions.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Submit button
        AnimatedVisibility(visible = selectedAnswer != null && !showFeedback) {
            MathButton(
                text = "CLIMB!",
                onClick = {
                    showFeedback = true
                    
                    kotlinx.coroutines.GlobalScope.launch {
                        kotlinx.coroutines.delay(1500)
                        onAnswer(isCorrect)
                    }
                },
                backgroundColor = TimesTowerRed,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
        
        // Feedback
        AnimatedVisibility(visible = showFeedback) {
            Text(
                text = if (isCorrect) "🎉 You made it!" else "Try climbing again!",
                style = MaterialTheme.typography.headlineMedium,
                color = if (isCorrect) CorrectGreen else ErrorRed
            )
        }
    }
}

@Composable
private fun TowerFloor(
    isActive: Boolean,
    width: Float
) {
    Box(
        modifier = Modifier
            .fillMaxWidth(width)
            .height(40.dp)
            .background(
                if (isActive) TimesTowerRed else Color.Gray,
                RoundedCornerShape(8.dp)
            )
            .border(2.dp, Color.Black, RoundedCornerShape(8.dp))
    )
}

@Composable
private fun AnswerFloor(
    value: Int,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false && isSelected -> ErrorRed
        isSelected -> TimesTowerRed.copy(alpha = 0.5f)
        else -> Color.White
    }
    
    val borderColor = when {
        isSelected -> TimesTowerRed
        else -> Color.Gray
    }
    
    Box(
        modifier = modifier
            .height(80.dp)
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .border(3.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.displaySmall,
            color = if (isCorrect != null) Color.White else MaterialTheme.colorScheme.primary
        )
    }
}
