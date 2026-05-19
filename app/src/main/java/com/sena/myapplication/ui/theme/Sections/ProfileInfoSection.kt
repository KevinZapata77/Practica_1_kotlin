package com.sena.myapplication.ui.theme.Sections


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileInfoSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(18.dp))
            .padding(24.dp)
    ) {
        Text("Nombre:", fontSize = 16.sp, color = Color.DarkGray)
        Text("Kevin Zapata", fontSize = 18.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(18.dp))

        Text("Correo:", fontSize = 16.sp, color = Color.DarkGray)
        Text("KevinSena24@gmail.com", fontSize = 18.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(18.dp))

        Text("Curso:", fontSize = 16.sp, color = Color.DarkGray)
        Text("Desarrollo Android", fontSize = 18.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(18.dp))

        Text("Estado:", fontSize = 16.sp, color = Color.DarkGray)
        Text(
            "Activo",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00A542)
        )
    }
}
