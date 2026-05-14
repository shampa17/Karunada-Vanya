package com.karunada.vanya.data.local

import androidx.room.TypeConverter
import com.karunada.vanya.domain.model.WildlifeCategory

class AppConverters {

    @TypeConverter
    fun categoryToString(v: WildlifeCategory): String = v.name

    @TypeConverter
    fun stringToCategory(v: String): WildlifeCategory = WildlifeCategory.valueOf(v)
}
