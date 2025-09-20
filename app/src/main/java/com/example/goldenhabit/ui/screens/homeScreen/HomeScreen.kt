package com.example.goldenhabit.ui.screens.homeScreen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.goldenhabit.R
import com.example.goldenhabit.db.viewmodels.HabitViewmodel
import com.example.goldenhabit.ui.theme.AppDark
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.fontFamily


@SuppressLint("UnrememberedMutableState")
@Composable
fun HomeScreen(navController: NavHostController, habitViewmodel: HabitViewmodel) {
    val habits by remember { mutableStateOf(habitViewmodel.allLastHabits) }
    Column(
        Modifier
            .fillMaxSize()
            .background(AppDark)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp, 5.dp)
        ) {
            Text(
                text = stringResource(R.string.title),
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 35.sp, color = LightGray
            )
        }
        if (habits.value.isEmpty()) {
            NoHabitBackground()
        } else {
            LazyColumn(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 10.dp)
            ) {
                items(habits.value.size) {
                    HabitShowCard(habits.value[it], navController)
                }
            }
        }
    }
}

