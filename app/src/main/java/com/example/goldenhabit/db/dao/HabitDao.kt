package com.example.goldenhabit.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.goldenhabit.db.models.Habit

@Dao
interface HabitDao {

    @Insert
    suspend fun addHabit(habit: Habit)

    @Update
    suspend fun updateHabit(habit: Habit)

    @Delete
    suspend fun deleteHabit(habit: Habit)

    @Query("Select * From habits ")
    fun getAllHabits(): LiveData<List<Habit>>

    @Query("Select * From habits Where id = :id")
    suspend fun getHabitById(id: Long): Habit

    @Query("Select * From habits ORDER By lastCompletedTime DESC")
    fun getLastHabit(): LiveData<List<Habit>>
}