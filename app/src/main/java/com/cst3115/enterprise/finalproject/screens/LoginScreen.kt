package com.cst3115.enterprise.finalproject.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar
import com.cst3115.enterprise.finalproject.Routes

const val VALID_USERNAME = "admin"
const val VALID_PASSWORD = "1234"

@Composable
fun LoginScreen(navController: NavHostController) {
    Scaffold(
        topBar = { CustomTopAppBar(navController, "LoginScreen") }, //TopBar
        content = { padding ->
            LoginScreenContent(navController, Modifier.padding(padding))
        } //ScaffoldContent
    ) //Scaffold
}

@Composable
private fun LoginScreenContent(navController: NavHostController, modifier: Modifier) {

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center,
        content = {
            LoginForm(navController)
        } //BoxContent
    ) //Box
}

@Composable
private fun LoginForm(navController: NavHostController) {
    var username by remember { mutableStateOf("admin") }
    var password by remember {mutableStateOf("1234")}
    val ctx = LocalContext.current
    Column(
        content = {
            Text(text="Asset Management Login", fontSize = 8.em, modifier = Modifier.padding(bottom = 16.dp))

            // Username input
            OutlinedTextField(
                value = username,
                onValueChange = { username = it},
                label = { Text("Username") },
                modifier = Modifier.padding(8.dp)
            )

            // Password input
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.padding(8.dp)
            )

            // Submit
            Button(
                content = { Text("Login") },
                modifier = Modifier.padding(8.dp),
                onClick = {
                    if (username == VALID_USERNAME &&
                        password == VALID_PASSWORD) {
                        navController.navigate(Routes.DASHBOARD)
                    } else {
                        Toast.makeText(ctx,"Invalid credentials. Please try again.",Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }
    )

}