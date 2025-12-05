package com.mathmonsters.adventure.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.mathmonsters.adventure.data.models.PlayerProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerProgressDao {
    @Query("SELECT * FROM player_progress WHERE playerId = :playerId ORDER BY lastPlayedAt DESC")
    fun getPlayerProgress(playerId: Int): Flow<List<PlayerProgress>>

    @Query("SELECT * FROM player_progress WHERE playerId = :playerId AND regionId = :regionId")
    fun getRegionProgress(playerId: Int, regionId: String): Flow<List<PlayerProgress>>

    @Query("SELECT * FROM player_progress WHERE playerId = :playerId AND regionId = :regionId AND levelId = :levelId")
    fun getLevelProgress(playerId: Int, regionId: String, levelId: String): Flow<PlayerProgress?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: PlayerProgress)

    @Update
    suspend fun updateProgress(progress: PlayerProgress)

    @Query("SELECT SUM(stars) FROM player_progress WHERE playerId = :playerId")
    fun getTotalStars(playerId: Int): Flow<Int?>

    @Query("SELECT COUNT(*) FROM player_progress WHERE playerId = :playerId AND completed = 1")
    fun getCompletedLevelsCount(playerId: Int): Flow<Int>
}
