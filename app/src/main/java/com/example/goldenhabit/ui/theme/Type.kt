package com.example.goldenhabit.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.goldenhabit.R
import java.util.Locale


val sans = FontFamily(
    Font(R.font.notosansarabicmedium, FontWeight.Medium),
    Font(R.font.notosansarabicbold, FontWeight.Bold)
)
val grid = FontFamily(
    Font(R.font.ibm_bold, FontWeight.Bold),
    Font(R.font.ibm_medium, FontWeight.Medium),
    Font(R.font.ibm_thin, FontWeight.Thin)
)


val fontFamily: FontFamily
    get() {
        return when (Locale.getDefault().language) {
            Locale("en").language -> grid
            Locale("fa").language -> sans
            else -> grid
        }
    }

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)