package com.sena.myapplication.ui.theme.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sena.myapplication.ui.theme.Components.AvatarComponent
import com.sena.myapplication.ui.theme.Components.ProfileButtons
import com.sena.myapplication.ui.theme.Sections.FooterSection
import com.sena.myapplication.ui.theme.Sections.HeaderSection
import com.sena.myapplication.ui.theme.Sections.ProfileInfoSection

@Composable
fun ProfileScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FF)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            HeaderSection()

            Spacer(modifier = Modifier.height(40.dp))

            AvatarComponent()

            Spacer(modifier = Modifier.height(35.dp))

            ProfileInfoSection()

            Spacer(modifier = Modifier.height(25.dp))

            ProfileButtons()

            Spacer(modifier = Modifier.height(30.dp))

            FooterSection()
        }
    }
}