package com.mathmonsters.adventure.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mathmonsters.adventure.ui.theme.CorrectGreen
import com.mathmonsters.adventure.ui.theme.PrimaryYellow

/**
 * Large, colorful button for primary actions
 */
@Composable
fun MathButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp)
            .widthIn(min = 200.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            disabledContainerColor = backgroundColor.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(36.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 8.dp,
            pressedElevation = 4.dp
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Star rating display (0-3 stars)
 */
@Composable
fun StarRating(
    stars: Int,
    maxStars: Int = 3,
    modifier: Modifier = Modifier,
    animated: Boolean = false
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        repeat(maxStars) { index ->
            val isActive = index < stars
            
            if (animated && isActive) {
                AnimatedStar()
            } else {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star ${index + 1}",
                    tint = if (isActive) PrimaryYellow else Color.Gray,
                    modifier = Modifier.size(48.dp)
                )
            }
        }
    }
}

@Composable
private fun AnimatedStar() {
    var scale by remember { mutableStateOf(0f) }
    
    LaunchedEffect(Unit) {
        animate(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        ) { value, _ ->
            scale = value
        }
    }
    
    Icon(
        imageVector = Icons.Default.Star,
        contentDescription = "Star",
        tint = PrimaryYellow,
        modifier = Modifier
            .size(48.dp)
            .scale(scale)
    )
}

/**
 * Monster avatar display
 */
@Composable
fun MonsterAvatar(
    monsterId: String,
    color: Color,
    size: Int = 100,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val clickModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }
    
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(color)
            .border(4.dp, Color.White, CircleShape)
            .then(clickModifier),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = getMonsterEmoji(monsterId),
            style = MaterialTheme.typography.displayLarge,
            fontSize = (size / 2).sp
        )
    }
}

private fun getMonsterEmoji(monsterId: String): String {
    return when (monsterId.lowercase()) {
        "digit" -> "🐉"
        "shapelette" -> "🧚"
        "minus_moose" -> "🦌"
        "captain_multiply" -> "🏴‍☠️"
        "brainy_blob" -> "👾"
        else -> "👾"
    }
}

/**
 * Progress bar for regions/levels
 */
@Composable
fun ProgressBar(
    current: Int,
    total: Int,
    modifier: Modifier = Modifier,
    color: Color = CorrectGreen
) {
    Column(modifier = modifier) {
        Text(
            text = "$current / $total",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = if (total > 0) current.toFloat() / total else 0f,
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = color,
            trackColor = Color.LightGray
        )
    }
}

/**
 * Reward display (coins/stars)
 */
@Composable
fun RewardDisplay(
    coins: Int,
    stars: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Coins
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🪙", style = MaterialTheme.typography.headlineMedium)
            Text(
                text = coins.toString(),
                style = MaterialTheme.typography.headlineMedium
            )
        }
        
        // Stars
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Stars",
                tint = PrimaryYellow,
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = stars.toString(),
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

/**
 * Card component for regions/levels
 */
@Composable
fun MathCard(
    title: String,
    subtitle: String? = null,
    color: Color,
    isLocked: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = !isLocked, onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isLocked) Color.Gray.copy(alpha = 0.3f) else color.copy(alpha = 0.9f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
            
            if (isLocked) {
                Text(
                    text = "🔒 Locked",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White
                )
            }
            
            content()
        }
    }
}
