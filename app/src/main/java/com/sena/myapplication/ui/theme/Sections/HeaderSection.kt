package com.sena.myapplication.ui.theme.Sections

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun HeaderSection() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Mi Perfil",
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF071737)
        )

        Text(
            text = "Jetpack Compose Básico",
            fontSize = 20.sp,
            color = Color.DarkGray
        )
    }
}