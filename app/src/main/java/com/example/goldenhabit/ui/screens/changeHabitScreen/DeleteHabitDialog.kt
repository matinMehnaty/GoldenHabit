package com.example.goldenhabit.ui.screens.changeHabitScreen

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goldenhabit.R
import com.example.goldenhabit.ui.theme.DarkBlue
import com.example.goldenhabit.ui.theme.FairlyDark
import com.example.goldenhabit.ui.theme.Night
import java.util.Locale


@Composable
fun DeleteHabitDialog(
    habitTitle: String,
    locale: Locale,
    onConfirmDelete: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.delete),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp, color = Night
            )
        },
        text = {
            if (locale.language == "en") {
                Text(
                    text = "Are you sure you want to delete the habit \"$habitTitle\"?\nThis action cannot be undone.",
                    fontSize = 16.sp, color = FairlyDark
                )

            } else {
                Text(
                    text = "آیا مطمئنی می‌خواهی عادت \"$habitTitle\" را حذف کنی؟\nاین عملیات قابل بازگشت نیست.",
                    fontSize = 16.sp, color = FairlyDark
                )
            }

        },
        confirmButton = {
            TextButton(
                onClick = onConfirmDelete
            ) {
                Text(stringResource(R.string.deleteText), color = Color.Red)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text(stringResource(R.string.cancle), color = DarkBlue)
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}
