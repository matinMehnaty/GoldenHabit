package com.example.goldenhabit.ui.screens.changeHabitScreen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.goldenhabit.R

@Composable
fun BrokenHabitDialog(
    missedDays: Long,
    expectedDay: String,
    language: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.titleDialogBreakHabit),
                fontWeight = FontWeight.Bold,
                color = Color.Red
            )
        },
        text = {
            if (language == "en"){
                Text(
                    text = "You've missed your habit for $missedDays days (last expected: $expectedDay).\nIt's okay — restart strong from now! 💪",
                    fontSize = 14.sp,
                )
            }else{
                Text(
                    text = "شما $missedDays روز عادت‌تان را انجام ندادید (آخرین روز مورد انتظار: $expectedDay).\nعادت شکسته شد، ولی اشکالی نداره! از همین حالا دوباره شروع کن 💪",
                    fontSize = 14.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.okDialogRestart))
            }
        }
    )
}
