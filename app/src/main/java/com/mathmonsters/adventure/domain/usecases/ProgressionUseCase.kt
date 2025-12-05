package com.mathmonsters.adventure.domain.usecases

import com.mathmonsters.adventure.data.models.PlayerProgress
import com.mathmonsters.adventure.data.repository.GameRepository
import kotlinx.coroutines.flow.first

/**
 * Manages game progression and unlocking logic
 */
class ProgressionUseCase(private val repository: GameRepository) {

    /**
     * Complete a level and award stars
     */
    suspend fun completeLevel(
        playerId: Int,
        regionId: String,
        levelId: String,
        stars: Int,
        timeTaken: Long
    ): LevelCompletionResult {
        // Get existing progress
        val existingProgress = repository.getLevelProgress(playerId, regionId, levelId).first()
        
        val newStars = if (existingProgress == null || stars > existingProgress.stars) {
            stars
        } else {
            existingProgress.stars
        }
        
        val progress = PlayerProgress(
            id = existingProgress?.id ?: 0,
            playerId = playerId,
            regionId = regionId,
            levelId = levelId,
            stars = newStars,
            attempts = (existingProgress?.attempts ?: 0) + 1,
            completed = true,
            bestTime = if (existingProgress == null || timeTaken < existingProgress.bestTime) {
                timeTaken
            } else {
                existingProgress.bestTime
            },
            lastPlayedAt = System.currentTimeMillis()
        )
        
        repository.saveProgress(progress)
        
        // Award coins based on stars
        val coinsEarned = stars * 10
        repository.addCoins(playerId, coinsEarned)
        
        // Award stars if improved
        val starsEarned = if (existingProgress == null) {
            stars
        } else {
            maxOf(0, newStars - existingProgress.stars)
        }
        
        if (starsEarned > 0) {
            repository.addStars(playerId, starsEarned)
        }
        
        return LevelCompletionResult(
            starsEarned = starsEarned,
            coinsEarned = coinsEarned,
            isNewBestTime = existingProgress == null || timeTaken < existingProgress.bestTime,
            totalStars = newStars
        )
    }

    /**
     * Check if a region is unlocked
     */
    suspend fun isRegionUnlocked(playerId: Int, requiredStars: Int): Boolean {
        val totalStars = repository.getTotalStars(playerId).first() ?: 0
        return totalStars >= requiredStars
    }

    /**
     * Check if a level is unlocked
     */
    suspend fun isLevelUnlocked(playerId: Int, regionId: String, requiredStars: Int): Boolean {
        val regionProgress = repository.getRegionProgress(playerId, regionId).first()
        val regionStars = regionProgress.sumOf { it.stars }
        return regionStars >= requiredStars
    }

    /**
     * Get player's total progress statistics
     */
    suspend fun getPlayerStats(playerId: Int): PlayerStats {
        val totalStars = repository.getTotalStars(playerId).first() ?: 0
        val completedLevels = repository.getCompletedLevelsCount(playerId).first()
        val allProgress = repository.getPlayerProgress(playerId).first()
        
        val threeStarLevels = allProgress.count { it.stars == 3 }
        val totalAttempts = allProgress.sumOf { it.attempts }
        
        return PlayerStats(
            totalStars = totalStars,
            completedLevels = completedLevels,
            threeStarLevels = threeStarLevels,
            totalAttempts = totalAttempts
        )
    }
}

/**
 * Result of completing a level
 */
data class LevelCompletionResult(
    val starsEarned: Int,
    val coinsEarned: Int,
    val isNewBestTime: Boolean,
    val totalStars: Int
)

/**
 * Player statistics
 */
data class PlayerStats(
    val totalStars: Int,
    val completedLevels: Int,
    val threeStarLevels: Int,
    val totalAttempts: Int
)
