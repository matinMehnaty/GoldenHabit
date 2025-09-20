@file:Suppress("DEPRECATION")

package com.example.goldenhabit.ui.screens.changeHabitScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.goldenhabit.R
import com.example.goldenhabit.ui.theme.ButtonGreen
import com.example.goldenhabit.ui.theme.FairlyDark
import com.example.goldenhabit.ui.theme.WarmWhite
import com.example.goldenhabit.ui.theme.fontFamily


@Composable
fun CongratsDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(20.dp),
            color = WarmWhite,
            tonalElevation = 4.dp,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.congradsTitleDialog),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = ButtonGreen, fontFamily = fontFamily
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.wellDownAndKeep),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    color = FairlyDark, fontFamily = fontFamily
                )

                Spacer(modifier = Modifier.height(2.dp))

                //------------------------Lottie animation-------------------------
                val composition by rememberLottieComposition(
                    LottieCompositionSpec.RawRes(R.raw.success)
                )
                val progress by animateLottieCompositionAsState(composition)

                LottieAnimation(
                    composition,
                    progress = progress,
                    modifier = Modifier.size(200.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ButtonGreen,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.thanksButtonText), fontFamily = fontFamily)
                }
            }
        }
    }
}
