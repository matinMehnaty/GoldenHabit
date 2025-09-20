package com.example.goldenhabit.ui.screens.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.goldenhabit.R
import com.example.goldenhabit.ui.theme.AppDark
import com.example.goldenhabit.ui.theme.WarmWhite
import com.example.goldenhabit.ui.theme.fontFamily

@Composable
fun AboutScreen(navController: NavHostController) {
    Column(Modifier.fillMaxSize().background(WarmWhite)) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(17.dp, 17.dp, 17.dp, 0.dp)
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "close",
                    modifier = Modifier.size(20.dp), tint = AppDark
                )
            }
        }
        LazyColumn(Modifier.padding(20.dp)) {
            item {
                Text(stringResource(R.string.aboutText), fontFamily = fontFamily, fontSize = 20.sp, color = AppDark)
            }
        }
    }
}