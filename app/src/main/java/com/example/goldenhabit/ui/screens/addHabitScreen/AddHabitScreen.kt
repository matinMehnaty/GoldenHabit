package com.example.goldenhabit.ui.screens.addHabitScreen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.goldenhabit.MainActivity
import com.example.goldenhabit.R
import com.example.goldenhabit.db.models.Habit
import com.example.goldenhabit.db.viewmodels.HabitViewmodel
import com.example.goldenhabit.ui.theme.AppDark
import com.example.goldenhabit.ui.theme.FairlyDark
import com.example.goldenhabit.ui.theme.LightDark
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.Purple40
import com.example.goldenhabit.ui.theme.PurpleGrey80
import com.example.goldenhabit.ui.theme.RedApp
import com.example.goldenhabit.ui.theme.fontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHabitScreen(
    navController: NavHostController,
    habitViewmodel: HabitViewmodel,
    mainActivity: MainActivity
) {

    val habitLength = 70
    val purposeLength = 130
    val motivationLength = 130

    //states
    var inputHabit by remember { mutableStateOf("") }
    var isErrorInputHabit by remember { mutableStateOf(false) }
    var habitPurpose by remember { mutableStateOf("") }
    var isErrorHabitPurpose by remember { mutableStateOf(false) }
    var motivationQuote by remember { mutableStateOf("") }
    var isErrorMotivationQuote by remember { mutableStateOf(false) }
    var repetitions by remember { mutableIntStateOf(21) }
    var indexRepetitionsInterval by remember { mutableIntStateOf(0) }
    val repetitionInterval by remember { mutableStateOf("1") }
    var isErrorRepetitionInterval by remember { mutableStateOf(false) }

    var selectedText by remember { mutableIntStateOf(R.string.optionItemRepetition1) }
    var expanded by remember { mutableStateOf(false) }

    val successAddNewHabit = stringResource(R.string.succesAddNewHabit)

    //option list repetition interval
    val options = listOf(
        R.string.optionItemRepetition1,
        R.string.optionItemRepetition2,
        R.string.optionItemRepetition3
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(AppDark)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(17.dp, 17.dp, 17.dp, 0.dp)
        ) {
            IconButton(onClick = {navController.popBackStack()}) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "close",
                    modifier = Modifier.size(20.dp), tint = Color.White
                )
            }
        }
        Text(
            stringResource(R.string.addHabitTitle),
            fontFamily = fontFamily,
            fontWeight = FontWeight.Bold,
            color = Color.White, fontSize = 28.sp, modifier = Modifier.padding(20.dp)
        )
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
                /*-------------------------repetition count field----------------------------*/
                OutlinedTextField(
                    value = " $repetitions ${stringResource(R.string.labelCountTimes)}",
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
                /*----------------drop down menu repetition days-----------------------*/
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }, modifier = Modifier.weight(0.6f)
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
                                    indexRepetitionsInterval = index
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
            /*-----------------button and check data input--------------------*/
            Button(
                onClick = {
                    isErrorInputHabit = inputHabit.isBlank()
                    isErrorHabitPurpose = habitPurpose.isBlank()
                    isErrorMotivationQuote = motivationQuote.isBlank()
                    isErrorRepetitionInterval = repetitionInterval.isBlank()

                    if (!isErrorInputHabit && !isErrorHabitPurpose && !isErrorMotivationQuote && !isErrorRepetitionInterval) {
                        val habit = Habit(
                            title = inputHabit,
                            purpose = habitPurpose,
                            motivationQuote = motivationQuote,
                            currentCount = 0,
                            targetCount = repetitions,
                            maxGapDay = indexRepetitionsInterval,
                            lastCompletedTime = emptyList(),
                            creatHabit = System.currentTimeMillis()
                        )
                        habitViewmodel.insert(habit) { result ->
                            if (result.isSuccess) {
                                Toast.makeText(mainActivity, successAddNewHabit, Toast.LENGTH_SHORT)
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
                    .fillMaxWidth()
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
                    text = stringResource(R.string.ButtonAddHabitText),
                    fontFamily = fontFamily,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }

        }
    }
}

