package com.example.goldenhabit.utils

import android.graphics.Color
import java.util.Random

class ColorRandom {
    companion object {
        fun getRandomColor(): Int {
            val random = Random()
            val low = 80
            val high = 200
            return Color.argb(
                255,
                random.nextInt(high - low) + low,
                random.nextInt(high - low) + low,
                random.nextInt(high - low) + low
            )
        }
    }
}