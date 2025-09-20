package com.example.goldenhabit.ui.screens.changeHabitScreen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goldenhabit.R
import com.example.goldenhabit.ui.theme.LightDark
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.Purple40
import com.example.goldenhabit.ui.theme.PurpleGrey80
import com.example.goldenhabit.ui.theme.RedApp
import com.example.goldenhabit.ui.theme.fontFamily

@Composable
fun CustomTextField(
    modifier: Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    limitLength: Int,
    isError: Boolean,
    textHolderId: Int
) {
    OutlinedTextField(
        value = value,
        onValueChange = {
            val lines = it.lines().size
            if (it.length <= limitLength && lines <= 5) {
                onValueChange(it)
            }
        },
        modifier = modifier,
        label = {
            Text(
                stringResource(textHolderId),
                color = LightDark,
                fontFamily = fontFamily
            )
        },
        isError = isError,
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
        maxLines = 5,
        singleLine = false,
        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
        keyboardActions = KeyboardActions(onNext = {})

    )

    if (isError) {
        Text(
            text = stringResource(R.string.errorEnterField),
            color = Color.Red,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}
