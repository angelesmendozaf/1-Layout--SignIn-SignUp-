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
fun RegisterScreen(
    modifier: Modifier = Modifier,

    onRegister: () -> Unit = {},
    onGoToLogin: () -> Unit = {},
    onGoogle: () -> Unit = {},
    onFacebook: () -> Unit = {},
    onApple: () -> Unit = {}
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }
    val passOk = pass.length >= 6 && pass == pass2
    val isValid = email.isNotBlank() && passOk

    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally,verticalArrangement = Arrangement.Center ) {
        Spacer(Modifier.height(40.dp))
        ScreenHeader("Create Account", "Create an account so you can explore all the\nexisting jobs")

        Spacer(Modifier.height(32.dp))
        EmailField(email, onChange = { email = it }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        PasswordField("Password", pass, onChange = { pass = it }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        PasswordField("Confirm Password", pass2, onChange = { pass2 = it }, modifier = Modifier.fillMaxWidth())

        if (!passOk && pass.isNotEmpty() && pass2.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text("Passwords must match and be at least 6 characters.",
                color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(24.dp))
        PrimaryButton("Sign up", onClick = onRegister, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(24.dp))
        Text("Already have an account", color = Color(0xFF404040))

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
