package com.mathmonsters.adventure.data.repository

import com.mathmonsters.adventure.data.database.GameDatabase
import com.mathmonsters.adventure.data.models.Cosmetic
import com.mathmonsters.adventure.data.models.PerformanceMetrics
import com.mathmonsters.adventure.data.models.Player
import com.mathmonsters.adventure.data.models.PlayerProgress
import kotlinx.coroutines.flow.Flow

/**
 * Repository for managing game data
 */
class GameRepository(private val database: GameDatabase) {

    // Player operations
    fun getAllPlayers(): Flow<List<Player>> = database.playerDao().getAllPlayers()
    
    fun getPlayer(playerId: Int): Flow<Player?> = database.playerDao().getPlayer(playerId)
    
    suspend fun createPlayer(player: Player): Long = database.playerDao().insertPlayer(player)
    
    suspend fun updatePlayer(player: Player) = database.playerDao().updatePlayer(player)
    
    suspend fun deletePlayer(player: Player) = database.playerDao().deletePlayer(player)
    
    suspend fun addStars(playerId: Int, stars: Int) = database.playerDao().addStars(playerId, stars)
    
    suspend fun addCoins(playerId: Int, coins: Int) = database.playerDao().addCoins(playerId, coins)

    // Progress operations
    fun getPlayerProgress(playerId: Int): Flow<List<PlayerProgress>> = 
        database.playerProgressDao().getPlayerProgress(playerId)
    
    fun getRegionProgress(playerId: Int, regionId: String): Flow<List<PlayerProgress>> = 
        database.playerProgressDao().getRegionProgress(playerId, regionId)
    
    fun getLevelProgress(playerId: Int, regionId: String, levelId: String): Flow<PlayerProgress?> = 
        database.playerProgressDao().getLevelProgress(playerId, regionId, levelId)
    
    suspend fun saveProgress(progress: PlayerProgress) = 
        database.playerProgressDao().insertProgress(progress)
    
    fun getTotalStars(playerId: Int): Flow<Int?> = 
        database.playerProgressDao().getTotalStars(playerId)
    
    fun getCompletedLevelsCount(playerId: Int): Flow<Int> = 
        database.playerProgressDao().getCompletedLevelsCount(playerId)

    // Performance metrics operations
    fun getPlayerMetrics(playerId: Int): Flow<List<PerformanceMetrics>> = 
        database.performanceMetricsDao().getPlayerMetrics(playerId)
    
    fun getMetricsByCategory(playerId: Int, category: String): Flow<PerformanceMetrics?> = 
        database.performanceMetricsDao().getMetricsByCategory(playerId, category)
    
    suspend fun updateMetrics(metrics: PerformanceMetrics) = 
        database.performanceMetricsDao().updateMetrics(metrics)
    
    suspend fun insertMetrics(metrics: PerformanceMetrics) = 
        database.performanceMetricsDao().insertMetrics(metrics)

    // Cosmetic operations
    fun getPlayerCosmetics(playerId: Int): Flow<List<Cosmetic>> = 
        database.cosmeticDao().getPlayerCosmetics(playerId)
    
    fun getCosmeticsByType(playerId: Int, type: String): Flow<List<Cosmetic>> = 
        database.cosmeticDao().getCosmeticsByType(playerId, type)
    
    fun getEquippedCosmetics(playerId: Int): Flow<List<Cosmetic>> = 
        database.cosmeticDao().getEquippedCosmetics(playerId)
    
    suspend fun unlockCosmetic(cosmetic: Cosmetic) = 
        database.cosmeticDao().insertCosmetic(cosmetic)
    
    suspend fun equipCosmetic(playerId: Int, cosmeticId: Int, type: String) {
        database.cosmeticDao().unequipType(playerId, type)
        database.cosmeticDao().equipCosmetic(cosmeticId)
    }
}
