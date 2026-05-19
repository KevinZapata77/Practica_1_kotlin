package com.sena.myapplication.ui.theme.Components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ProfileButtons() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {},
            modifier = Modifier.width(140.dp)
        ) {
            Text("Editar")
        }

        Spacer(modifier = Modifier.width(30.dp))

        Button(
            onClick = {},
            modifier = Modifier.width(140.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF12B76A)
            )
        ) {
            Text("Guardar")
        }
    }
}
