@file:Suppress("DEPRECATION")

package com.example.goldenhabit.ui.screens.changeHabitScreen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.goldenhabit.MainActivity
import com.example.goldenhabit.R
import com.example.goldenhabit.db.models.Habit
import com.example.goldenhabit.db.viewmodels.HabitViewmodel
import com.example.goldenhabit.ui.theme.AppDark
import com.example.goldenhabit.ui.theme.FairlyDark
import com.example.goldenhabit.ui.theme.GreenCheck
import com.example.goldenhabit.ui.theme.LightDark
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.Purple40
import com.example.goldenhabit.ui.theme.PurpleGrey80
import com.example.goldenhabit.ui.theme.RedApp
import com.example.goldenhabit.ui.theme.RedButton
import com.example.goldenhabit.ui.theme.WarmWhite
import com.example.goldenhabit.ui.theme.fontFamily
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeOrDoHabit(
    id: Long?,
    navController: NavHostController,
    habitViewmodel: HabitViewmodel,
    mainActivity: MainActivity
) {
    /*Todo live data*/
    val habit by remember { mutableStateOf(habitViewmodel.allLastHabits.value.firstOrNull { it.id == id }) }

    val habitLength = 70
    val purposeLength = 130
    val motivationLength = 130

    //option list repetition interval
    val options = listOf(
        R.string.optionItemRepetition1,
        R.string.optionItemRepetition2,
        R.string.optionItemRepetition3
    )
    val textToastCantRise = stringResource(R.string.cantIncreaseCount)

    //states
    var inputHabit by remember { mutableStateOf(habit?.title ?: "") }
    var isErrorInputHabit by remember { mutableStateOf(false) }
    var habitPurpose by remember { mutableStateOf(habit?.purpose ?: "") }
    var isErrorHabitPurpose by remember { mutableStateOf(false) }
    var motivationQuote by remember { mutableStateOf(habit?.motivationQuote ?: "") }
    var isErrorMotivationQuote by remember { mutableStateOf(false) }
    var repetitions by remember { mutableIntStateOf(habit?.targetCount ?: 21) }
    //var indexRepetitionsInterval by remember { mutableIntStateOf(0) }
    var repetitionInterval by remember { mutableIntStateOf(habit?.maxGapDay ?: 0) }
    val isErrorRepetitionInterval by remember { mutableStateOf(false) }
    var listLastCompletedTime by remember { mutableStateOf(habit!!.lastCompletedTime) }

    var selectedText by remember { mutableIntStateOf(options[repetitionInterval]) }
    //for drop down menu
    var expanded by remember { mutableStateOf(false) }
    //for showing dialog congratulation
    var showDialogCongrats by remember { mutableStateOf(false) }
    var doCheckSuccess by remember { mutableStateOf(false) }

    //for dialog break habit
    var showDialogBreak by remember { mutableStateOf(false) }
    var missedDays by remember { mutableStateOf(0L) }
    var expectedDay by remember { mutableStateOf("") }

    //for dialog delete
    var showDialogDelete by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }

    //text
    val resetCountDoHabit = stringResource(R.string.resetHabitCount)
    val increaseCountTime = stringResource(R.string.increaseDoCountHabit)
    val editYourHabit = stringResource(R.string.editYourHabit)
    val deleteYourHabit = stringResource(R.string.editYourHabit)

    //gain current language phone
    val context = LocalContext.current
    val locale: Locale =
        context.resources.configuration.locales.get(0)

    LazyColumn(
        Modifier
            .fillMaxSize()
            .background(AppDark)
    ) {
        item {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(17.dp, 17.dp, 17.dp, 0.dp)
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "close",
                        modifier = Modifier.size(20.dp), tint = Color.White
                    )
                }
            }
            Text(
                stringResource(R.string.editHabitTitle),
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                color = Color.White, fontSize = 28.sp, modifier = Modifier.padding(20.dp)
            )
        }
        item {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
            ) {
/*-----------------------field for add habit---------------------------------------*/
                CustomTextField(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 17.dp)
                        .heightIn(min = 56.dp, max = 150.dp),
                    inputHabit,
                    {
                        inputHabit = it
                        isErrorInputHabit = false
                    },
                    habitLength,
                    isErrorInputHabit,
                    R.string.habitTextFieldHolder
                )
                CustomTextField(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 17.dp)
                        .heightIn(min = 56.dp, max = 150.dp),
                    habitPurpose,
                    {
                        habitPurpose = it
                        isErrorHabitPurpose = false
                    },
                    purposeLength,
                    isErrorHabitPurpose,
                    R.string.habitPurpose
                )
                CustomTextField(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 17.dp)
                        .heightIn(min = 56.dp, max = 150.dp),
                    motivationQuote,
                    {
                        motivationQuote = it
                        isErrorMotivationQuote = false
                    },
                    motivationLength,
                    isErrorMotivationQuote,
                    R.string.motivationQuote
                )
                Row(modifier = Modifier.fillMaxWidth()) {
/*-----------------------repetition count field------------------------------*/
                    OutlinedTextField(
                        value = " ${repetitions} ${stringResource(R.string.labelCountTimes)}",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.weight(0.40f),
                        label = { Text(stringResource(R.string.countLabel), color = LightDark) },
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(
                            fontSize = 16.sp,
                            color = Color.White,
                            fontFamily = fontFamily
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LightGray,
                            unfocusedBorderColor = LightDark,
                            errorBorderColor = RedApp,
                            focusedLabelColor = PurpleGrey80,
                            cursorColor = Purple40,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        ),
                        singleLine = true,
                        trailingIcon = {
                            Row {
                                IconButton(
                                    onClick = { if (repetitions > 21) repetitions-- },
                                    modifier = Modifier
                                        .padding(0.dp)
                                        .size(24.dp)
                                ) {
                                    Icon(
                                        Icons.Default.KeyboardArrowDown,
                                        contentDescription = "down",
                                        tint = if (repetitions <= 21) LightDark else Color.White,
                                    )
                                }
                                Spacer(Modifier.width(7.dp))
                                IconButton(
                                    onClick = { repetitions++ }, modifier = Modifier
                                        .padding(0.dp)
                                        .size(24.dp)
                                ) {
                                    Icon(
                                        Icons.Default.KeyboardArrowUp,
                                        contentDescription = "up",
                                        tint = Color.White
                                    )
                                }
                                Spacer(Modifier.width(3.dp))
                            }
                        }
                    )
                    Spacer(Modifier.width(5.dp))
                    /*---------------------drop down menu repetition days-----------------------*/
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded },
                        modifier = Modifier.weight(0.6f)
                    ) {
                        OutlinedTextField(
                            value = stringResource(selectedText),
                            onValueChange = {},
                            readOnly = true,
                            modifier = Modifier
                                .menuAnchor()
                                .weight(0.60f),
                            label = {
                                Text(
                                    stringResource(R.string.labelrepetitionInterval),
                                    color = LightDark
                                )
                            },
                            shape = RoundedCornerShape(16.dp),
                            textStyle = TextStyle(
                                fontSize = 14.sp,
                                color = Color.White,
                                fontFamily = fontFamily
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = LightGray,
                                unfocusedBorderColor = LightDark,
                                errorBorderColor = RedApp,
                                focusedLabelColor = PurpleGrey80,
                                cursorColor = Purple40,
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent
                            ),
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            }
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            options.forEachIndexed { index, option ->
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(7.dp)

                                        ) {
                                            Text(
                                                stringResource(option)
                                            )
                                        }
                                    },
                                    onClick = {
                                        selectedText = option
                                        expanded = false
                                        repetitionInterval = index
                                    }
                                )

                                if (index != options.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 8.dp),
                                        thickness = 1.dp,
                                        color = Color.LightGray
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(60.dp))
                /*-------------------------increase button and check-------------------------*/
                Row(Modifier.fillMaxWidth()) {

                    Button(
                        onClick = {
                            isErrorInputHabit = inputHabit.isBlank()
                            isErrorHabitPurpose = habitPurpose.isBlank()
                            isErrorMotivationQuote = motivationQuote.isBlank()

                            if (!isErrorInputHabit && !isErrorHabitPurpose && !isErrorMotivationQuote && !isErrorRepetitionInterval) {

                                if (habit!!.currentCount != 0) {
                                    //compare date did and do
                                    val currentTime = System.currentTimeMillis()
                                    val lastTime =
                                        habit!!.lastCompletedTime[habit!!.lastCompletedTime.lastIndex]

                                    val oneDayMillis = 24 * 60 * 60 * 1000

                                    val canIncreaseLastTime = currentTime - lastTime > oneDayMillis
/*                                    if (!canIncreaseLastTime && habit!!.currentCount != 0) {
                                        Toast.makeText(
                                            mainActivity,
                                            textToastCantRise,
                                            Toast.LENGTH_SHORT
                                        )
                                            .show()
                                        navController.popBackStack()
                                        return@Button
                                    }*/

                                    //check do it until target count
                                    if (habit!!.currentCount >= habit!!.targetCount) {
                                        showDialogCongrats = true
                                    }

                                    //check the time that is passed until new doing habit
                                    val gapIndex = habit!!.maxGapDay.coerceIn(0, 2) + 1

                                    val daysSinceLastDone = (currentTime - lastTime) / oneDayMillis

                                    val calendar = Calendar.getInstance()
                                    calendar.timeInMillis = lastTime + gapIndex * oneDayMillis
                                    expectedDay =
                                        SimpleDateFormat(
                                            "EEEE",
                                            Locale.getDefault()
                                        ).format(calendar.time)

                                    val persianDays = mapOf(
                                        "Saturday" to "شنبه",
                                        "Sunday" to "یک‌شنبه",
                                        "Monday" to "دوشنبه",
                                        "Tuesday" to "سه‌شنبه",
                                        "Wednesday" to "چهارشنبه",
                                        "Thursday" to "پنج‌شنبه",
                                        "Friday" to "جمعه"
                                    )
                                    val expectedDayPersian = persianDays[expectedDay] ?: expectedDay

                                    if (daysSinceLastDone > gapIndex) {
                                        showDialogBreak = true
                                        missedDays = daysSinceLastDone - gapIndex
                                        if (locale.language == "en") expectedDay else
                                            expectedDay = expectedDayPersian

                                        val editHabit = Habit(
                                            id = habit!!.id,
                                            title = inputHabit,
                                            purpose = habitPurpose,
                                            motivationQuote = motivationQuote,
                                            currentCount = 0,
                                            targetCount = repetitions,
                                            maxGapDay = repetitionInterval,
                                            lastCompletedTime = emptyList(),
                                            creatHabit = habit!!.creatHabit
                                        )
                                        habitViewmodel.update(editHabit) { result ->
                                            if (result.isSuccess) {
                                                Toast.makeText(
                                                    mainActivity,
                                                    resetCountDoHabit,
                                                    Toast.LENGTH_SHORT
                                                )
                                                    .show()
                                                navController.popBackStack()
                                                return@update
                                            } else {
                                                Toast.makeText(
                                                    mainActivity,
                                                    "Exception: ${result.exceptionOrNull()?.message ?: "Unknown error"}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                        return@Button
                                    }

                                    //else all conditions was false will increase current count

                                    val editHabit = Habit(
                                        id = habit!!.id,
                                        title = inputHabit,
                                        purpose = habitPurpose,
                                        motivationQuote = motivationQuote,
                                        currentCount = habit!!.currentCount + 1,
                                        targetCount = repetitions,
                                        maxGapDay = habit!!.maxGapDay,
                                        lastCompletedTime = habit!!.lastCompletedTime + System.currentTimeMillis(),
                                        creatHabit = habit!!.creatHabit
                                    )
                                    habitViewmodel.update(editHabit) { result ->
                                        if (result.isSuccess) {
                                            Toast.makeText(
                                                mainActivity,
                                                increaseCountTime,
                                                Toast.LENGTH_SHORT
                                            )
                                                .show()
                                            doCheckSuccess = true
                                            habit!!.currentCount++
                                            habit!!.lastCompletedTime += System.currentTimeMillis()
                                            listLastCompletedTime += System.currentTimeMillis()
                                        } else {
                                            Toast.makeText(
                                                mainActivity,
                                                "Exception: ${result.exceptionOrNull()?.message ?: "Unknown error"}",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                } else {
                                    val editHabit = Habit(
                                        id = habit!!.id,
                                        title = inputHabit,
                                        purpose = habitPurpose,
                                        motivationQuote = motivationQuote,
                                        currentCount = habit!!.currentCount + 1,
                                        targetCount = repetitions,
                                        maxGapDay = repetitionInterval,
                                        lastCompletedTime = habit!!.lastCompletedTime + System.currentTimeMillis(),
                                        creatHabit = habit!!.creatHabit
                                    )
                                    habitViewmodel.update(editHabit) { result ->
                                        if (result.isSuccess) {
                                            Toast.makeText(
                                                mainActivity,
                                                increaseCountTime,
                                                Toast.LENGTH_SHORT
                                            )
                                                .show()
                                            doCheckSuccess = true
                                            habit!!.currentCount++
                                            habit!!.lastCompletedTime += System.currentTimeMillis()
                                            listLastCompletedTime += System.currentTimeMillis()
                                        } else {
                                            Toast.makeText(
                                                mainActivity,
                                                "Exception: ${result.exceptionOrNull()?.message ?: "Unknown error"}",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                }
                            }
                        },

                        modifier = Modifier
                            .height(60.dp)
                            .shadow(10.dp, RoundedCornerShape(16.dp))
                            .then(if (locale.language == "en") Modifier.weight(1f) else Modifier),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FairlyDark,
                            contentColor = LightGray
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(R.string.increaseCountDoBtn),
                                fontFamily = fontFamily,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            if (doCheckSuccess) {
                                val composition by rememberLottieComposition(
                                    LottieCompositionSpec.RawRes(R.raw.check)
                                )
                                val progress by animateLottieCompositionAsState(composition)
                                LottieAnimation(
                                    composition,
                                    progress = progress,
                                    modifier = Modifier.size(34.dp)
                                )
                            } else {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = "",
                                    tint = GreenCheck,
                                    modifier = Modifier.size(23.dp)
                                )
                            }
                        }
                    }
                    Spacer(Modifier.width(4.dp))
                    /*------------------------edit habit------------------------------*/
                    Button(
                        onClick = {
                            isErrorInputHabit = inputHabit.isBlank()
                            isErrorHabitPurpose = habitPurpose.isBlank()
                            isErrorMotivationQuote = motivationQuote.isBlank()

                            if (!isErrorInputHabit && !isErrorHabitPurpose && !isErrorMotivationQuote && !isErrorRepetitionInterval) {

                                val editHabit = Habit(
                                    id = habit!!.id,
                                    title = inputHabit,
                                    purpose = habitPurpose,
                                    motivationQuote = motivationQuote,
                                    currentCount = habit!!.currentCount,
                                    targetCount = repetitions,
                                    maxGapDay = repetitionInterval,
                                    lastCompletedTime = habit!!.lastCompletedTime,
                                    creatHabit = habit!!.creatHabit
                                )
                                habitViewmodel.update(editHabit) { result ->
                                    if (result.isSuccess) {
                                        Toast.makeText(
                                            mainActivity,
                                            editYourHabit,
                                            Toast.LENGTH_SHORT
                                        )
                                            .show()
                                        navController.popBackStack()
                                    } else {
                                        Toast.makeText(
                                            mainActivity,
                                            "Exception: ${result.exceptionOrNull()?.message ?: "Unknown error"}",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .height(60.dp)
                            .shadow(10.dp, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FairlyDark,
                            contentColor = LightGray // رنگ متن
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.editHabitButtonText),
                            fontFamily = fontFamily,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                /*------------------------delete habit-------------------------*/
                Button(
                    onClick = {
                        showDialogDelete = true
                    },
                    modifier = Modifier
                        .height(60.dp)
                        .shadow(10.dp, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedButton,
                        contentColor = Color.White // رنگ متن
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.delete),
                        fontFamily = fontFamily,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        /*-------------------------history do habit----------------------------------*/
        item {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 0.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.schedule_icon),
                    tint = WarmWhite,
                    contentDescription = "", modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.titleHistoryHabit),
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Bold, fontSize = 24.sp,
                    color = WarmWhite
                )
            }

            LazyVerticalGrid(
                GridCells.Fixed(5),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
                    .height(300.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(listLastCompletedTime.size) { index ->
                    val timestamp = listLastCompletedTime[index]
                    CompletionCard(timestamp = timestamp)
                }
            }
        }
    }

    /*------------------------show dialog----------------------------------*/
    if (showDialogBreak) {
        BrokenHabitDialog(missedDays, expectedDay, locale.language) {
            showDialogBreak = false
            navController.popBackStack()
            return@BrokenHabitDialog
        }
    }

    if (showDialogCongrats) {
        CongratsDialog { showDialogCongrats = false }
    }
//-------------------show dialog delete and delete it-----------------
    if (showDialogDelete) {
        DeleteHabitDialog(habit!!.title, locale, {
            confirmDelete = true

            val editHabit = Habit(
                id = habit!!.id,
                title = inputHabit,
                purpose = habitPurpose,
                motivationQuote = motivationQuote,
                currentCount = habit!!.currentCount,
                targetCount = repetitions,
                maxGapDay = repetitionInterval,
                lastCompletedTime = emptyList(),
                creatHabit = habit!!.creatHabit
            )
            if (confirmDelete) {
                habitViewmodel.delete(editHabit) { result ->
                    if (result.isSuccess) {
                        Toast.makeText(
                            mainActivity,
                            deleteYourHabit,
                            Toast.LENGTH_SHORT
                        )
                            .show()
                        navController.popBackStack()
                    } else {
                        Toast.makeText(
                            mainActivity,
                            "Exception: ${result.exceptionOrNull()?.message ?: "Unknown error"}",
                            Toast.LENGTH_SHORT
                        ).show()
                        confirmDelete = false
                    }
                }
            }
            showDialogDelete = false
        }) {
            showDialogDelete = false
        }
    }
}

