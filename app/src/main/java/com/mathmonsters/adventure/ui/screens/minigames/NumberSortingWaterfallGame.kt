package com.mathmonsters.adventure.ui.screens.minigames

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.domain.models.NumberSortingQuestion
import com.mathmonsters.adventure.domain.models.SortType
import com.mathmonsters.adventure.ui.components.MathButton
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.CountForestGreen
import com.mathmonsters.adventure.ui.theme.ErrorRed

/**
 * Number Sorting Waterfall - Number recognition and comparison
 */
@Composable
fun NumberSortingWaterfallGame(
    question: NumberSortingQuestion,
    onAnswer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var sortedNumbers by remember(question) { mutableStateOf(question.numbers.toMutableList()) }
    var hasSubmitted by remember { mutableStateOf(false) }
    var draggedIndex by remember { mutableStateOf<Int?>(null) }
    
    val correctlySorted = when (question.sortType) {
        SortType.ASCENDING -> question.numbers.sorted()
        SortType.DESCENDING -> question.numbers.sortedDescending()
        SortType.ODD_EVEN -> {
            val odds = question.numbers.filter { it % 2 != 0 }.sorted()
            val evens = question.numbers.filter { it % 2 == 0 }.sorted()
            odds + evens
        }
        SortType.GREATER_THAN -> question.numbers.filter { it > 10 }.sorted()
        SortType.LESS_THAN -> question.numbers.filter { it < 10 }.sorted()
    }
    
    val isCorrect = sortedNumbers == correctlySorted
    
    val instructions = when (question.sortType) {
        SortType.ASCENDING -> "Sort numbers from smallest to largest!"
        SortType.DESCENDING -> "Sort numbers from largest to smallest!"
        SortType.ODD_EVEN -> "Put odd numbers first, then even numbers!"
        SortType.GREATER_THAN -> "Select numbers greater than 10!"
        SortType.LESS_THAN -> "Select numbers less than 10!"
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
                text = "💧 Number Waterfall 💧",
                style = MaterialTheme.typography.displaySmall,
                color = CountForestGreen,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = instructions,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Number buckets
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(sortedNumbers) { index, number ->
                NumberBucket(
                    number = number,
                    index = index,
                    isHighlighted = draggedIndex == index,
                    isRevealed = hasSubmitted,
                    isCorrect = if (hasSubmitted) {
                        index < correctlySorted.size && number == correctlySorted[index]
                    } else null,
                    onMoveUp = {
                        if (index > 0 && !hasSubmitted) {
                            val temp = sortedNumbers[index]
                            sortedNumbers[index] = sortedNumbers[index - 1]
                            sortedNumbers[index - 1] = temp
                            sortedNumbers = sortedNumbers.toMutableList()
                        }
                    },
                    onMoveDown = {
                        if (index < sortedNumbers.size - 1 && !hasSubmitted) {
                            val temp = sortedNumbers[index]
                            sortedNumbers[index] = sortedNumbers[index + 1]
                            sortedNumbers[index + 1] = temp
                            sortedNumbers = sortedNumbers.toMutableList()
                        }
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Submit button
        AnimatedVisibility(visible = !hasSubmitted) {
            MathButton(
                text = "CHECK ORDER",
                onClick = {
                    hasSubmitted = true
                    
                    kotlinx.coroutines.GlobalScope.launch {
                        kotlinx.coroutines.delay(2000)
                        onAnswer(isCorrect)
                    }
                },
                backgroundColor = CountForestGreen,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
        
        // Feedback
        AnimatedVisibility(visible = hasSubmitted) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isCorrect) "🎉 Perfect sorting!" else "Good try! Keep practicing!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (isCorrect) CorrectGreen else ErrorRed,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun NumberBucket(
    number: Int,
    index: Int,
    isHighlighted: Boolean,
    isRevealed: Boolean,
    isCorrect: Boolean?,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit
) {
    val backgroundColor = when {
        isCorrect == true -> CorrectGreen.copy(alpha = 0.3f)
        isCorrect == false -> ErrorRed.copy(alpha = 0.3f)
        isHighlighted -> CountForestGreen.copy(alpha = 0.2f)
        else -> Color.White
    }
    
    val borderColor = when {
        isCorrect == true -> CorrectGreen
        isCorrect == false -> ErrorRed
        else -> CountForestGreen
    }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(2.dp, borderColor, RoundedCornerShape(12.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Move up button
            TextButton(
                onClick = onMoveUp,
                enabled = !isRevealed
            ) {
                Text("⬆️", style = MaterialTheme.typography.headlineMedium)
            }
            
            // Number display
            Text(
                text = number.toString(),
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )
            
            // Move down button
            TextButton(
                onClick = onMoveDown,
                enabled = !isRevealed
            ) {
                Text("⬇️", style = MaterialTheme.typography.headlineMedium)
            }
        }
    }
}
