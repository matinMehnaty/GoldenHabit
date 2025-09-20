package com.example.goldenhabit.ui.screens.homeScreen

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.goldenhabit.R
import com.example.goldenhabit.db.models.Habit
import com.example.goldenhabit.ui.theme.FairlyDark
import com.example.goldenhabit.ui.theme.LightDarkAlpha
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.Purple40
import com.example.goldenhabit.ui.theme.PurpleGrey80
import com.example.goldenhabit.ui.theme.fontFamily
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun HabitShowCard(habit: Habit, navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(7.dp)
            .height(100.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = LightDarkAlpha),
        onClick = {
            navController.navigate("changeHabit/${habit.id}")
        }
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(FairlyDark, LightDarkAlpha)
                    )
                )
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        modifier = Modifier.weight(1f),
                        text = habit.title,
                        fontWeight = FontWeight.Bold,
                        fontFamily = fontFamily,
                        fontSize = 15.sp, maxLines = 1,
                        overflow = TextOverflow.Ellipsis, color = Color.White
                    )
                    Spacer(Modifier.height(1.dp))
                    Text(
                        modifier = Modifier.weight(1f),
                        text = habit.purpose,
                        fontFamily = fontFamily,
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis, color = Color.White
                    )

                    //time add or change habit condition
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.schedule_icon),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = Color.White
                        )
                        Spacer(Modifier.width(4.dp))
                        val formatter =
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")


                        if (habit.currentCount == 0) {
                            val timeAdded =
                                Instant.ofEpochMilli(habit.creatHabit)
                                    .atZone(ZoneId.systemDefault())
                                    .format(formatter)
                            Text(
                                text = "${stringResource(R.string.AddDateHomeText)} : $timeAdded",
                                fontFamily = fontFamily,
                                fontSize = 13.sp, color = LightGray
                            )
                        } else {
                            val timeAdded =
                                Instant.ofEpochMilli(habit.lastCompletedTime[habit.lastCompletedTime.lastIndex])
                                    .atZone(ZoneId.systemDefault())
                                    .format(formatter)
                            Text(
                                text = "${stringResource(R.string.ChangeTimeTextHome)} : $timeAdded",
                                fontFamily = fontFamily,
                                fontSize = 13.sp, color = LightGray
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    val progress =
                        if (habit.currentCount == 0)
                            0f else habit.currentCount.toFloat() / habit.targetCount
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .padding(5.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        val animatedProgress by animateFloatAsState(
                            targetValue = progress.coerceIn(0f, 1f),
                            animationSpec = tween(durationMillis = 500)
                        )

                        CircularProgressIndicator(
                            progress = { animatedProgress },
                            modifier = Modifier.fillMaxSize(),
                            color = Purple40,
                            strokeWidth = 6.dp,
                            trackColor = PurpleGrey80,
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            style = TextStyle(
                                color = Color.White,
                                fontSize = 14.sp,
                                fontFamily = fontFamily
                            ), color = Color.White
                        )
                    }

                    val progressColor =
                        if (habit.currentCount >= habit.targetCount / 2) Color.Green else Color.White
                    Text(
                        text = "${habit.currentCount} / ${habit.targetCount}",
                        fontSize = 12.sp,
                        fontFamily = fontFamily,
                        color = progressColor
                    )
                }
            }
        }
    }
}