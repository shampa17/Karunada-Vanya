package com.karunada.vanya.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.karunada.vanya.data.local.entity.CachedAlertEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CachedAlertDao {

    @Query("SELECT * FROM cached_alerts ORDER BY timestampMillis DESC LIMIT 200")
    fun observeRecent(): Flow<List<CachedAlertEntity>>

    @Query("SELECT * FROM cached_alerts ORDER BY timestampMillis DESC LIMIT 200")
    suspend fun getAll(): List<CachedAlertEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<CachedAlertEntity>)

    @Query("DELETE FROM cached_alerts WHERE timestampMillis < :cutoffMillis")
    suspend fun deleteOlderThan(cutoffMillis: Long)

    @Query("DELETE FROM cached_alerts")
    suspend fun clear()
}
