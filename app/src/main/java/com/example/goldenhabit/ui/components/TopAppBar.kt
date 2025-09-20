package com.example.goldenhabit.ui.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.goldenhabit.ui.theme.AppDark
import com.example.goldenhabit.ui.theme.WarmWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoTopAppBar(navController: NavController) {
    TopAppBar(
        title = {
            IconButton(onClick = {navController.navigate("about")}) {
                Icon(
                    Icons.Default.Info,
                    contentDescription = "",
                    modifier = Modifier
                        .padding(10.dp)
                        .size(25.dp)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppDark,
            titleContentColor = WarmWhite
        ),
        modifier = Modifier.height(100.dp)
    )
}
