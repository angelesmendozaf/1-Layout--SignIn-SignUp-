package com.example.myapplicationClass2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myapplicationClass2.R
import com.example.myapplicationClass2.ui.components.*
import com.example.myapplicationClass2.ui.theme.AppColors

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLogin: () -> Unit = {},
    onRegister: () -> Unit = {},
    onForgotPassword: () -> Unit = {},
    onGoogle: () -> Unit = {},
    onFacebook: () -> Unit = {},
    onApple: () -> Unit = {}
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally,verticalArrangement = Arrangement.Center ) {
        Spacer(Modifier.height(40.dp))
        ScreenHeader("Login here", "Welcome back you’ve\nbeen missed!")

        Spacer(Modifier.height(32.dp))
        EmailField(email, onChange = { email = it }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        PasswordField("Password", password, onChange = { password = it }, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onForgotPassword, modifier = Modifier.align(Alignment.End)) {
            Text("Forgot your password?", color = AppColors.BrandBlue)
        }

        Spacer(Modifier.height(12.dp))
        PrimaryButton("Sign in", onClick = onLogin, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(24.dp))
        Text("Create new account", color = Color(0xFF404040))

        Spacer(Modifier.height(24.dp))
        Text("Or continue with", color = AppColors.BrandBlue, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            SocialIcon(R.drawable.ic_google, onClick = onGoogle)
            SocialIcon(R.drawable.ic_facebook, onClick = onFacebook)
            SocialIcon(R.drawable.ic_apple, onClick = onApple)
        }
    }
}
