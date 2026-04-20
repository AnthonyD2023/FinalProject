package com.cst3115.enterprise.finalproject.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import androidx.compose.runtime.Composable
import com.cst3115.enterprise.finalproject.CustomTopAppBar
import com.cst3115.enterprise.finalproject.Routes

const val VALID_USERNAME = "admin"
const val VALID_PASSWORD = "1234"

@Composable
fun LoginScreen(navController: NavHostController) {
    Scaffold(
        content = { padding ->
            LoginScreenContent(navController, Modifier.padding(padding))
        } //ScaffoldContent
    ) //Scaffold
}

@Composable
private fun LoginScreenContent(navController: NavHostController, modifier: Modifier) {

    Column(
        modifier = modifier.fillMaxSize(),
        content = {
            LoginForm(navController)
        } //ColumnContent
    ) //Column
}

@Composable
private fun LoginForm(navController: NavHostController) {
    var username by remember { mutableStateOf("admin") }
    var password by remember {mutableStateOf("1234")}
    val ctx = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        content = {
            Text(text="Asset Management Login", fontSize = 6.em, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))

            // Username input
            OutlinedTextField(
                value = username,
                onValueChange = { username = it},
                label = { Text("Username") },
                modifier = Modifier.padding(16.dp).fillMaxWidth()
            )

            // Password input
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.padding(16.dp).fillMaxWidth()
            )

            // Submit
            Button(
                content = { Text("Login") },
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                onClick = {
                    if (username == VALID_USERNAME &&
                        password == VALID_PASSWORD) {
                        navController.navigate(Routes.DASHBOARD)
                    } else {
                        Toast.makeText(ctx,"Invalid credentials. Please try again.",Toast.LENGTH_SHORT).show()
                    } // Else
                } // Button onClick
            ) // Button
        } // Card Content
    ) // Card
}
