package com.example.goldenhabit.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.goldenhabit.db.dao.HabitDao
import com.example.goldenhabit.db.models.Habit
import com.example.goldenhabit.db.utils.Converters

@Database(entities = [Habit::class], version = 5)
@TypeConverters(Converters::class)
abstract class GoldenHabitDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao

    companion object {
        private var instance: GoldenHabitDatabase? = null
        fun getInstance(context: Context): GoldenHabitDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    context,
                    GoldenHabitDatabase::class.java, "habits.db"
                ).fallbackToDestructiveMigration().build()
            }
            return instance as GoldenHabitDatabase
        }
    }
}