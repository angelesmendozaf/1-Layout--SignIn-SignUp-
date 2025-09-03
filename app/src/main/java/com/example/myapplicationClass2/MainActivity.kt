package com.example.myapplicationClass2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.myapplicationClass2.ui.screens.LoginScreen
import com.example.myapplicationClass2.ui.screens.RegisterScreen
import com.example.myapplicationClass2.ui.screens.WelcomeScreen
import com.example.myapplicationClass2.ui.theme.MyApplicationTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val nav = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = nav,
                        startDestination = "welcome",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("welcome") {
                            WelcomeScreen(
                                onLogin = { nav.navigate("login") },
                                onRegister = { nav.navigate("register") }
                            )
                        }
                        composable("login") {
                            LoginScreen(
                                onLogin = { /* TODO: ir a Home si luego lo agregás */ },
                                onRegister = { nav.navigate("register") }
                            )
                        }
                        composable("register") {
                            RegisterScreen(
                                onRegister = { /* TODO: ir a Home */ },
                                onGoToLogin = { nav.navigate("login") }
                            )
                        }
                    }
                }
            }
        }
    }
}
