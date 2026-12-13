package com.example.smartcloset

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SmartClosetDao {
    @Query("UPDATE clothing_items SET laundryStage = :stage, isInLaundry = (:stage != 0) WHERE id = :id AND ownerEmail = :email")
    suspend fun setLaundryStage(id: Int, email: String, stage: Int)
    @Query("SELECT COUNT(*) FROM wear_history w JOIN outfit_clothing oc ON w.outfitId = oc.outfitId WHERE w.ownerEmail = :email AND oc.clothingId = :id")
    suspend fun wearFrequency(id: Int, email: String): Int
    @Query("SELECT COUNT(*) FROM outfit_calendar WHERE ownerEmail = :email AND plannedDate = :date")
    suspend fun dateConflict(email: String, date: String): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUser(email: String): UserEntity?

    @Query("UPDATE users SET passwordHash = :passwordHash WHERE email = :email")
    suspend fun updatePassword(email: String, passwordHash: String): Int

    @Query("SELECT * FROM clothing_items WHERE ownerEmail = :email ORDER BY createdAt DESC, id DESC")
    fun observeClothes(email: String): Flow<List<ClothingItem>>

    @Query("SELECT * FROM clothing_items WHERE ownerEmail = :email ORDER BY id DESC")
    suspend fun getAllClothes(email: String): List<ClothingItem>

    @Query("SELECT * FROM clothing_items WHERE id = :id AND ownerEmail = :email LIMIT 1")
    suspend fun getClothingById(id: Int, email: String): ClothingItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClothing(item: ClothingItem): Long

    @Update
    suspend fun updateClothing(item: ClothingItem)

    @Query("UPDATE clothing_items SET isInLaundry = :state, laundryStage = CASE WHEN :state THEN 1 ELSE 0 END WHERE id = :id AND ownerEmail = :email")
    suspend fun updateLaundry(id: Int, email: String, state: Boolean)

    @Delete
    suspend fun deleteClothing(item: ClothingItem)

    @Query("SELECT COUNT(*) FROM clothing_items WHERE ownerEmail = :email")
    suspend fun clothingCount(email: String): Int

    @Query("SELECT * FROM outfits WHERE ownerEmail = :email ORDER BY createdAt DESC")
    fun observeOutfits(email: String): Flow<List<OutfitEntity>>

    @Query("SELECT * FROM outfits WHERE id = :id AND ownerEmail = :email LIMIT 1")
    suspend fun getOutfitById(id: Int, email: String): OutfitEntity?

    @Insert
    suspend fun insertOutfit(outfit: OutfitEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertOutfitClothing(items: List<OutfitClothingEntity>)

    @Query("SELECT c.* FROM clothing_items c INNER JOIN outfit_clothing oc ON c.id = oc.clothingId WHERE oc.outfitId = :outfitId AND c.ownerEmail = :email ORDER BY c.category")
    suspend fun getClothesForOutfit(outfitId: Int, email: String): List<ClothingItem>

    @Update
    suspend fun updateOutfit(outfit: OutfitEntity)

    @Query("DELETE FROM outfits WHERE id = :id AND ownerEmail = :email")
    suspend fun deleteOutfit(id: Int, email: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalendarEntry(entry: OutfitCalendarEntity): Long

    @Query("SELECT * FROM outfit_calendar WHERE ownerEmail = :email ORDER BY plannedDate ASC, id ASC")
    fun observeCalendar(email: String): Flow<List<OutfitCalendarEntity>>

    @Query("DELETE FROM outfit_calendar WHERE id = :id AND ownerEmail = :email")
    suspend fun deleteCalendarEntry(id: Int, email: String)

    @Insert
    suspend fun insertWearHistory(entry: WearHistoryEntity): Long

    @Query("SELECT * FROM wear_history WHERE ownerEmail = :email ORDER BY wornAt DESC LIMIT 50")
    fun observeWearHistory(email: String): Flow<List<WearHistoryEntity>>

    @Query("SELECT COUNT(*) FROM outfits WHERE ownerEmail = :email")
    suspend fun outfitCount(email: String): Int

    @Transaction
    suspend fun createOutfit(outfit: OutfitEntity, clothingIds: List<Int>): Long {
        val outfitId = insertOutfit(outfit)
        insertOutfitClothing(clothingIds.distinct().map { OutfitClothingEntity(outfitId.toInt(), it) })
        return outfitId
    }

    @Transaction
    suspend fun markOutfitAsWorn(outfit: OutfitEntity, email: String) {
        updateOutfit(outfit.copy(wearCount = outfit.wearCount + 1, lastWornAt = System.currentTimeMillis()))
        insertWearHistory(WearHistoryEntity(ownerEmail = email, outfitId = outfit.id))
    }
}
