package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.mathmonsters.adventure.domain.models.Shape
import com.mathmonsters.adventure.domain.models.ShapeQuestion
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.PrimaryBlue
import com.mathmonsters.adventure.ui.theme.ShapeCanyonOrange

/**
 * Shape Detective - Geometry mini-game
 */
@Composable
fun ShapeDetectiveGame(
    question: ShapeQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedShapes by remember { mutableStateOf(setOf<Shape>()) }
    var hasSubmitted by remember { mutableStateOf(false) }
    
    // Generate scene with shapes
    val allShapes = remember(question) {
        (listOf(question.targetShape, question.targetShape, question.targetShape) + 
         question.distractorShapes).shuffled()
    }
    
    val targetCount = allShapes.count { it == question.targetShape }
    val isCorrect = selectedShapes.count { it == question.targetShape } == targetCount &&
                    selectedShapes.none { it != question.targetShape }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Instructions
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🔍 Shape Detective 🔎",
                style = MaterialTheme.typography.displaySmall,
                color = ShapeCanyonOrange,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = question.sceneDescription,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = ShapeCanyonOrange.copy(alpha = 0.2f)
                ),
                modifier = Modifier.padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Find:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = getShapeEmoji(question.targetShape),
                        style = MaterialTheme.typography.displaySmall
                    )
                    Text(
                        text = question.targetShape.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = ShapeCanyonOrange
                    )
                }
            }
        }
        
        // Shape grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(allShapes) { shape ->
                ShapeItem(
                    shape = shape,
                    isSelected = selectedShapes.contains(shape),
                    isRevealed = hasSubmitted,
                    isTarget = shape == question.targetShape,
                    onClick = {
                        if (!hasSubmitted) {
                            selectedShapes = if (selectedShapes.contains(shape)) {
                                selectedShapes - shape
                            } else {
                                selectedShapes + shape
                            }
                        }
                    }
                )
            }
        }
        
        // Status
        Text(
            text = "Selected: ${selectedShapes.size} / $targetCount",
            style = MaterialTheme.typography.titleMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Submit button
        AnimatedVisibility(visible = selectedShapes.isNotEmpty() && !hasSubmitted) {
            MathButton(
                text = "CHECK ANSWER",
                onClick = {
                    hasSubmitted = true
                    
                    // Show feedback then move to next question
                    kotlinx.coroutines.GlobalScope.launch {
                        kotlinx.coroutines.delay(2000)
                        onAnswer(isCorrect)
                    }
                },
                backgroundColor = ShapeCanyonOrange,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
        
        // Feedback
        AnimatedVisibility(visible = hasSubmitted) {
            Text(
                text = if (isCorrect) "🎉 Perfect! You found them all!" else "Good try! Keep looking!",
                style = MaterialTheme.typography.headlineMedium,
                color = CorrectGreen,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun ShapeItem(
    shape: Shape,
    isSelected: Boolean,
    isRevealed: Boolean,
    isTarget: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isRevealed && isTarget -> CorrectGreen.copy(alpha = 0.3f)
        isSelected -> PrimaryBlue.copy(alpha = 0.3f)
        else -> Color.White
    }
    
    val borderColor = when {
        isRevealed && isTarget -> CorrectGreen
        isSelected -> PrimaryBlue
        else -> Color.Gray.copy(alpha = 0.5f)
    }
    
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .background(backgroundColor, RoundedCornerShape(16.dp))
            .border(3.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = getShapeEmoji(shape),
            style = MaterialTheme.typography.displayMedium
        )
    }
}

private fun getShapeEmoji(shape: Shape): String {
    return when (shape) {
        Shape.CIRCLE -> "⭕"
        Shape.SQUARE -> "🟦"
        Shape.TRIANGLE -> "🔺"
        Shape.RECTANGLE -> "▭"
        Shape.PENTAGON -> "⬟"
        Shape.HEXAGON -> "⬡"
        Shape.STAR -> "⭐"
        Shape.HEART -> "❤️"
    }
}
