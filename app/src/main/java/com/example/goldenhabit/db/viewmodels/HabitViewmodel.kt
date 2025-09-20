package com.example.goldenhabit.db.viewmodels

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.goldenhabit.db.models.Habit
import com.example.goldenhabit.db.repository.HabitRepository
import kotlinx.coroutines.launch


class HabitViewmodel(application: Application) : AndroidViewModel(application) {

    private val repository = HabitRepository(application)
    var allLastHabits = (mutableStateOf<List<Habit>>(listOf()))
    var habit = mutableStateOf<Habit?>(null)


    fun insert(habit: Habit, onResponse: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            try {
                repository.insert(habit)
                onResponse(Result.success(Unit))
            } catch (e: Exception) {
                onResponse(Result.failure(e))
            }
        }
    }

    fun update(habit: Habit, onResponse: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            try {
                repository.update(habit)
                onResponse(Result.success(Unit))
            } catch (e: Exception) {
                onResponse(Result.failure(e))
            }
        }
    }

    fun delete(habit: Habit, onResponse: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            try {
                repository.delete(habit)
                onResponse(Result.success(Unit))
            } catch (e: Exception) {
                onResponse(Result.failure(e))
            }
        }
    }

    fun getAllHabit(): LiveData<List<Habit>> {
        return repository.getAllHabits()
    }

    fun getHabitById(id: Long, onResponse: (Result<Habit>) -> Unit) {
        viewModelScope.launch {
            try {
                onResponse(Result.success(repository.getHabitById(id)))
            } catch (e: Exception) {
                onResponse(Result.failure(e))
            }
        }
    }

    fun getLastHabit(): LiveData<List<Habit>> {
        return repository.getLastHabit()
    }
}