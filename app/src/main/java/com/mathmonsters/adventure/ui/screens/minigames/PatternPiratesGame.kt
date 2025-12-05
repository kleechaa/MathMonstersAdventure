package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.mathmonsters.adventure.domain.models.PatternQuestion
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.ErrorRed
import com.mathmonsters.adventure.ui.theme.LogicLagoonCyan

/**
 * Pattern Pirates - Logic and sequence mini-game
 */
@Composable
fun PatternPiratesGame(
    question: PatternQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    
    val correctAnswer = question.pattern[question.missingIndex].replace("?", question.options[0])
    val isCorrect = selectedAnswer == correctAnswer
    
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
                text = "🏴‍☠️ Pattern Pirates 🏴‍☠️",
                style = MaterialTheme.typography.displaySmall,
                color = LogicLagoonCyan,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = "Complete the pattern to repair the ship!",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Pirate ship decoration
        Text(
            text = "⛵",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 80.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Pattern display
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = LogicLagoonCyan.copy(alpha = 0.1f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Pattern:",
                    style = MaterialTheme.typography.titleLarge,
                    color = LogicLagoonCyan
                )
                
                // Pattern sequence
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    itemsIndexed(question.pattern) { index, element ->
                        PatternElement(
                            element = element,
                            isMissing = element == "?",
                            selectedAnswer = if (element == "?") selectedAnswer else null,
                            isRevealed = showFeedback && element == "?",
                            isCorrect = if (showFeedback && element == "?") isCorrect else null
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Instructions
        Text(
            text = "What comes next?",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Answer options
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            question.options.forEach { option ->
                PatternOption(
                    element = option,
                    isSelected = selectedAnswer == option,
                    isCorrect = if (showFeedback) option == correctAnswer else null,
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
                text = "REPAIR SHIP",
                onClick = {
                    showFeedback = true
                    
                    kotlinx.coroutines.GlobalScope.launch {
                        kotlinx.coroutines.delay(1500)
                        onAnswer(isCorrect)
                    }
                },
                backgroundColor = LogicLagoonCyan,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
        
        // Feedback
        AnimatedVisibility(visible = showFeedback) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isCorrect) "🎉 Ship repaired!" else "Try again, matey!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (isCorrect) CorrectGreen else ErrorRed
                )
                
                if (isCorrect) {
                    Text(
                        text = "⚓ Ready to sail! ⚓",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun PatternElement(
    element: String,
    isMissing: Boolean,
    selectedAnswer: String?,
    isRevealed: Boolean,
    isCorrect: Boolean?
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen.copy(alpha = 0.3f)
        isCorrect == false -> ErrorRed.copy(alpha = 0.3f)
        isMissing -> LogicLagoonCyan.copy(alpha = 0.2f)
        else -> Color.White
    }
    
    val borderColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false -> ErrorRed
        isMissing -> LogicLagoonCyan
        else -> Color.Gray
    }
    
    Box(
        modifier = Modifier
            .size(70.dp)
            .background(backgroundColor, CircleShape)
            .border(3.dp, borderColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isMissing) selectedAnswer ?: "?" else element,
            style = MaterialTheme.typography.displaySmall,
            fontSize = 36.sp
        )
    }
}

@Composable
private fun PatternOption(
    element: String,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false && isSelected -> ErrorRed
        isSelected -> LogicLagoonCyan.copy(alpha = 0.5f)
        else -> Color.White
    }
    
    val borderColor = when {
        isSelected -> LogicLagoonCyan
        else -> Color.Gray
    }
    
    Box(
        modifier = Modifier
            .size(90.dp)
            .background(backgroundColor, RoundedCornerShape(16.dp))
            .border(3.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = element,
            style = MaterialTheme.typography.displayMedium,
            fontSize = 48.sp,
            color = if (isCorrect != null) Color.White else MaterialTheme.colorScheme.onSurface
        )
    }
}
