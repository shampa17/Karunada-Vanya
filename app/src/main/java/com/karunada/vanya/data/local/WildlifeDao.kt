package com.karunada.vanya.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.karunada.vanya.data.local.entity.WildlifeEntity
import com.karunada.vanya.domain.model.WildlifeCategory
import kotlinx.coroutines.flow.Flow

@Dao
interface WildlifeDao {

    @Query("SELECT * FROM wildlife_species ORDER BY englishName ASC")
    fun observeAll(): Flow<List<WildlifeEntity>>

    @Query(
        """
        SELECT * FROM wildlife_species 
        WHERE englishName LIKE '%' || :query || '%' 
           OR kannadaName LIKE '%' || :query || '%'
           OR scientificName LIKE '%' || :query || '%'
        ORDER BY englishName ASC
        """
    )
    fun search(query: String): Flow<List<WildlifeEntity>>

    @Query("SELECT * FROM wildlife_species WHERE category = :category ORDER BY englishName ASC")
    fun filterByCategory(category: WildlifeCategory): Flow<List<WildlifeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<WildlifeEntity>)

    @Query("SELECT COUNT(*) FROM wildlife_species")
    suspend fun count(): Int
}
