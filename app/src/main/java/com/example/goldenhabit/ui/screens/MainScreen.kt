package com.example.goldenhabit.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.goldenhabit.MainActivity
import com.example.goldenhabit.db.viewmodels.HabitViewmodel
import com.example.goldenhabit.ui.screens.addHabitScreen.AddHabitScreen
import com.example.goldenhabit.ui.screens.changeHabitScreen.ChangeOrDoHabit
import com.example.goldenhabit.ui.components.AddFab
import com.example.goldenhabit.ui.components.InfoTopAppBar
import com.example.goldenhabit.ui.screens.about.AboutScreen
import com.example.goldenhabit.ui.screens.homeScreen.HomeScreen
import com.example.goldenhabit.ui.theme.AppDark

@Composable
fun MainScreen(mainActivity: MainActivity) {

    val navController = rememberNavController()
    val habitViewmodel = ViewModelProvider(mainActivity)[HabitViewmodel::class.java]
    habitViewmodel.getLastHabit().observe(mainActivity) {
        habitViewmodel.allLastHabits.value = it
    }

    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(AppDark),
        floatingActionButton = {
            if (currentRoute == "home") {
                AddFab(navController)
            }
        },
        topBar = {
            if (currentRoute == "home") {
                InfoTopAppBar(navController)
            }
        }) { innerPadding ->
        NavHost(
            navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(navController, habitViewmodel)
            }
            composable("addHabit") {
                AddHabitScreen(navController, habitViewmodel, mainActivity)
            }
            composable("about") {
                AboutScreen(navController)
            }
            composable(
                "changeHabit/{habitId}",
                arguments = listOf(navArgument("habitId") { type = NavType.LongType })
            ) { backStack ->
                backStack.arguments?.getLong("habitId").let {
                    ChangeOrDoHabit(it, navController, habitViewmodel, mainActivity)
                }
            }
        }
    }
}