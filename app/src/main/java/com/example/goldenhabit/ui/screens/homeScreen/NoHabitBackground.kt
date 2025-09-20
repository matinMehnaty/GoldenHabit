package com.example.goldenhabit.ui.screens.homeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goldenhabit.R
import com.example.goldenhabit.ui.theme.LightGray
import com.example.goldenhabit.ui.theme.fontFamily
import java.util.Locale

@Composable
fun NoHabitBackground() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 120.dp)
    ) {
        val context = LocalContext.current
        val locale: Locale =
            context.resources.configuration.locales.get(0)
        if (locale.language == "en"){
            Image(
                painter = painterResource(R.drawable.background),
                contentDescription = "add habit",
                alignment = Alignment.Center, modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            )
        }else{
            Image(
                painter = painterResource(R.drawable.background),
                contentDescription = "add habit",
                alignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
                    .graphicsLayer {//revise the photo
                        scaleX = -1f
                    }
            )
        }

        Text(
            stringResource(R.string.underPhotoText),
            fontFamily = fontFamily,
            fontSize = 18.sp, color = LightGray
        )
    }
}