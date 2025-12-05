package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.domain.models.ArithmeticQuestion
import com.mathmonsters.adventure.domain.models.Operation
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.ErrorRed
import com.mathmonsters.adventure.ui.theme.PrimaryBlue

/**
 * Monster Snack Factory - Addition & Subtraction mini-game
 */
@Composable
fun MonsterSnackFactoryGame(
    question: ArithmeticQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    
    val correctAnswer = when (question.operation) {
        Operation.ADD -> question.operand1 + question.operand2
        Operation.SUBTRACT -> question.operand1 - question.operand2
        Operation.MULTIPLY -> question.operand1 * question.operand2
    }
    
    val operationSymbol = when (question.operation) {
        Operation.ADD -> "+"
        Operation.SUBTRACT -> "-"
        Operation.MULTIPLY -> "×"
    }
    
    // Generate answer options
    val options = remember(question) {
        val wrong1 = correctAnswer + (1..3).random()
        val wrong2 = maxOf(0, correctAnswer - (1..3).random())
        val wrong3 = correctAnswer + (4..6).random()
        listOf(correctAnswer, wrong1, wrong2, wrong3).shuffled()
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Instructions
        Text(
            text = "🍎 Monster Snack Factory 🍪",
            style = MaterialTheme.typography.displaySmall,
            color = PrimaryBlue,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Help prepare the right amount of snacks!",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Question display
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (question.useVisuals) {
                    // Visual representation for younger kids
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(question.operand1) {
                            Text("🍎", style = MaterialTheme.typography.headlineLarge)
                        }
                    }
                    
                    Text(
                        text = operationSymbol,
                        style = MaterialTheme.typography.displayLarge,
                        color = PrimaryBlue
                    )
                    
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(question.operand2) {
                            Text("🍎", style = MaterialTheme.typography.headlineLarge)
                        }
                    }
                } else {
                    // Numeric representation
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = question.operand1.toString(),
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        Text(
                            text = operationSymbol,
                            style = MaterialTheme.typography.displayLarge,
                            color = PrimaryBlue
                        )
                        
                        Text(
                            text = question.operand2.toString(),
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        Text(
                            text = "=",
                            style = MaterialTheme.typography.displayLarge,
                            color = PrimaryBlue
                        )
                        
                        Text(
                            text = "?",
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Answer options
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(options) { option ->
                AnswerOption(
                    value = option,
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
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Submit button
        AnimatedVisibility(visible = selectedAnswer != null && !showFeedback) {
            MathButton(
                text = "CHECK ANSWER",
                onClick = {
                    showFeedback = true
                    val isCorrect = selectedAnswer == correctAnswer
                    
                    // Show feedback for 1.5 seconds then move to next question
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
            Text(
                text = if (selectedAnswer == correctAnswer) "🎉 Correct!" else "Oops! Try again next time!",
                style = MaterialTheme.typography.headlineMedium,
                color = if (selectedAnswer == correctAnswer) CorrectGreen else ErrorRed
            )
        }
    }
}

@Composable
private fun AnswerOption(
    value: Int,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false && isSelected -> ErrorRed
        isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        else -> Color.White
    }
    
    val borderColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        else -> Color.Gray
    }
    
    Box(
        modifier = Modifier
            .size(100.dp)
            .background(backgroundColor, RoundedCornerShape(16.dp))
            .border(4.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.displayMedium,
            color = if (isCorrect != null) Color.White else MaterialTheme.colorScheme.primary
        )
    }
}
