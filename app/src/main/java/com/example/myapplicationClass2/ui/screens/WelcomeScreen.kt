package com.example.myapplicationClass2.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicationClass2.R

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    onLogin: () -> Unit = {},
    onRegister: () -> Unit = {}
) {
    val BrandBlue = Color(0xFF2443C3)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp), // mismo margen que el mock
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(80.dp))

        // Ilustración superior centrada
        Image(
            painter = painterResource(id = R.drawable.ill_welcome),
            contentDescription = "welcome",
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.height(150.dp))

        // Título centrado (2 líneas) en azul
        Text(
            text = "Discover Your\nDream Job here",
            color = BrandBlue,
            textAlign = TextAlign.Center,
            lineHeight = 40.sp,
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 34.sp
            )
        )

        Spacer(Modifier.height(12.dp))

        // Subtítulo centrado con el mismo ancho de lectura
        Text(
            text = "Explore all the existing job roles based on your interest and study major",
            textAlign = TextAlign.Center,
            color = Color(0xFF404040),
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(60.dp))

        // Fila inferior: ocupa 100% ancho, con extremos alineados
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Botón Login a la izquierda (ancho fijo, mismo alto del mock)
            Button(
                onClick = onLogin,
                modifier = Modifier
                    .width(148.dp)     // ancho ajustado para verse como la maqueta
                    .height(56.dp),    // alto consistente
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 12.dp
                ),
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
            ) {
                Text("Login")
            }

            // Botón Register de texto alineado a la derecha
            TextButton(onClick = onRegister) {
                Text(
                    text = "Register",
                    color = Color(0xFF000000),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }
    }
}
