package com.karunada.vanya.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.karunada.vanya.data.local.entity.CachedAlertEntity
import com.karunada.vanya.data.local.entity.WildlifeEntity

@Database(
    entities = [
        WildlifeEntity::class,
        CachedAlertEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
@TypeConverters(AppConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wildlifeDao(): WildlifeDao
    abstract fun cachedAlertDao(): CachedAlertDao
}
