package com.mathmonsters.adventure.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mathmonsters.adventure.data.models.Cosmetic
import kotlinx.coroutines.flow.Flow

@Dao
interface CosmeticDao {
    @Query("SELECT * FROM cosmetics WHERE playerId = :playerId")
    fun getPlayerCosmetics(playerId: Int): Flow<List<Cosmetic>>

    @Query("SELECT * FROM cosmetics WHERE playerId = :playerId AND itemType = :type")
    fun getCosmeticsByType(playerId: Int, type: String): Flow<List<Cosmetic>>

    @Query("SELECT * FROM cosmetics WHERE playerId = :playerId AND isEquipped = 1")
    fun getEquippedCosmetics(playerId: Int): Flow<List<Cosmetic>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCosmetic(cosmetic: Cosmetic)

    @Query("UPDATE cosmetics SET isEquipped = 0 WHERE playerId = :playerId AND itemType = :type")
    suspend fun unequipType(playerId: Int, type: String)

    @Query("UPDATE cosmetics SET isEquipped = 1 WHERE id = :cosmeticId")
    suspend fun equipCosmetic(cosmeticId: Int)
}
