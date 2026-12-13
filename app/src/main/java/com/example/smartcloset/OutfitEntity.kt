package com.example.smartcloset

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "outfits",
    foreignKeys = [ForeignKey(entity = UserEntity::class, parentColumns = ["email"], childColumns = ["ownerEmail"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("ownerEmail")]
)
data class OutfitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ownerEmail: String,
    val name: String,
    val createdAt: Long = System.currentTimeMillis(),
    val wearCount: Int = 0,
    val lastWornAt: Long? = null
)

@Entity(
    tableName = "outfit_clothing",
    primaryKeys = ["outfitId", "clothingId"],
    foreignKeys = [
        ForeignKey(entity = OutfitEntity::class, parentColumns = ["id"], childColumns = ["outfitId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ClothingItem::class, parentColumns = ["id"], childColumns = ["clothingId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("clothingId")]
)
data class OutfitClothingEntity(val outfitId: Int, val clothingId: Int)

@Entity(
    tableName = "outfit_calendar",
    foreignKeys = [
        ForeignKey(entity = UserEntity::class, parentColumns = ["email"], childColumns = ["ownerEmail"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = OutfitEntity::class, parentColumns = ["id"], childColumns = ["outfitId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("ownerEmail"), Index("outfitId"), Index("plannedDate")]
)
data class OutfitCalendarEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ownerEmail: String,
    val outfitId: Int,
    /** ISO local date: yyyy-MM-dd */
    val plannedDate: String,
    val note: String = ""
)

@Entity(
    tableName = "wear_history",
    foreignKeys = [
        ForeignKey(entity = UserEntity::class, parentColumns = ["email"], childColumns = ["ownerEmail"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = OutfitEntity::class, parentColumns = ["id"], childColumns = ["outfitId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("ownerEmail"), Index("outfitId"), Index("wornAt")]
)
data class WearHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ownerEmail: String,
    val outfitId: Int,
    val wornAt: Long = System.currentTimeMillis(),
    val note: String = ""
)
