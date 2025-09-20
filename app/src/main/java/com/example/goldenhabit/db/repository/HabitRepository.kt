package com.example.goldenhabit.db.repository

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.goldenhabit.db.GoldenHabitDatabase
import com.example.goldenhabit.db.dao.HabitDao
import com.example.goldenhabit.db.models.Habit

class HabitRepository(application: Application) {

    private var dao: HabitDao

    init {
        dao = GoldenHabitDatabase.getInstance(application).habitDao()
    }

    suspend fun insert(habit: Habit) {
        dao.addHabit(habit)
    }

    suspend fun update(habit: Habit) {
        dao.updateHabit(habit)
    }

    suspend fun delete(habit: Habit) {
        dao.deleteHabit(habit)
    }

    fun getAllHabits(): LiveData<List<Habit>> {
        return dao.getAllHabits()
    }

    suspend fun getHabitById(id: Long): Habit {
        return dao.getHabitById(id)
    }

    fun getLastHabit(): LiveData<List<Habit>> {
        return dao.getLastHabit()
    }
}