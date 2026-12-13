package com.example.smartcloset

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(
    tableName = "clothing_items",
    foreignKeys = [ForeignKey(
        entity = UserEntity::class,
        parentColumns = ["email"],
        childColumns = ["ownerEmail"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("ownerEmail"), Index("category"), Index("isFavorite")]
)
data class ClothingItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ownerEmail: String,
    val name: String,
    val category: String,
    val color: String,
    val season: String,
    val style: String,
    val imageUri: String? = null,
    val isInLaundry: Boolean = false,
    val isFavorite: Boolean = false,
    @androidx.room.ColumnInfo(defaultValue = "0") val laundryStage: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
) : Serializable
