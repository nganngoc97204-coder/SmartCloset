package com.example.smartcloset

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        ClothingItem::class,
        OutfitEntity::class,
        OutfitClothingEntity::class,
        OutfitCalendarEntity::class,
        WearHistoryEntity::class
    ],
    version = 3,
    exportSchema = true
)
abstract class SmartClosetDatabase : RoomDatabase() {
    abstract fun smartClosetDao(): SmartClosetDao

    companion object {
        @Volatile private var INSTANCE: SmartClosetDatabase? = null

        fun getDatabase(context: Context): SmartClosetDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SmartClosetDatabase::class.java,
                    "smart_closet_database"
                ).addMigrations(object : androidx.room.migration.Migration(2, 3) {
                    override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                        db.execSQL("ALTER TABLE clothing_items ADD COLUMN laundryStage INTEGER NOT NULL DEFAULT 0")
                        db.execSQL("UPDATE clothing_items SET laundryStage = 1 WHERE isInLaundry = 1")
                    }
                }).build().also { INSTANCE = it }
            }
    }
}
