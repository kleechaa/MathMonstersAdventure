package com.mathmonsters.adventure.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.mathmonsters.adventure.data.models.Player
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
    @Query("SELECT * FROM players ORDER BY lastPlayedAt DESC")
    fun getAllPlayers(): Flow<List<Player>>

    @Query("SELECT * FROM players WHERE id = :playerId")
    fun getPlayer(playerId: Int): Flow<Player?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlayer(player: Player): Long

    @Update
    suspend fun updatePlayer(player: Player)

    @Delete
    suspend fun deletePlayer(player: Player)

    @Query("UPDATE players SET totalStars = totalStars + :stars, lastPlayedAt = :timestamp WHERE id = :playerId")
    suspend fun addStars(playerId: Int, stars: Int, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE players SET totalCoins = totalCoins + :coins, lastPlayedAt = :timestamp WHERE id = :playerId")
    suspend fun addCoins(playerId: Int, coins: Int, timestamp: Long = System.currentTimeMillis())
}
