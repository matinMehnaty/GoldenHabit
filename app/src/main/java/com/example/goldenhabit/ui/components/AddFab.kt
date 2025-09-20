package com.example.goldenhabit.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.goldenhabit.ui.theme.DarkGray
import com.example.goldenhabit.ui.theme.LightGray

@Composable
fun AddFab(navController: NavHostController) {
    FloatingActionButton(
        onClick = {navController.navigate("addHabit")},
        containerColor = DarkGray,
        contentColor = LightGray,
        shape = RoundedCornerShape(15.dp),
        elevation = FloatingActionButtonDefaults.elevation(8.dp),
        modifier = Modifier
            .size(60.dp)
    ) {
        Icon(
            Icons.Default.Add,
            contentDescription = "Home", modifier = Modifier.size(35.dp)
        )
    }
}