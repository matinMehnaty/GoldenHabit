package com.example.goldenhabit.db.utils

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromTimestampList(value: List<Long>): String {
        return value.joinToString(separator = ",")
    }

    @TypeConverter
    fun toTimestampList(value: String): List<Long> {
        return if (value.isBlank()) emptyList()
        else value.split(",").map { it.toLong() }
    }
}
