package com.example.goldenhabit.db.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val motivationQuote: String,
    val purpose: String,
    var currentCount: Int,
    val targetCount: Int,
    val maxGapDay: Int,
    val creatHabit: Long,
    var lastCompletedTime: List<Long> = emptyList()
)
