package com.cst3115.enterprise.finalproject.screens

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar


// Need to also take viewmodel
@Composable
fun AddAssetScreen(navController: NavHostController, viewModel: String){

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Add Asset") },
        content = { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center,
                content = {
                    InputForm(viewModel)
                }
            ) //Box
        } //Scaffold content
    ) //Scaffold

}

// TODO : replace types
@Composable
private fun InputForm(viewModel: String) {

    var assetCode by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.padding(16.dp)
            .background(Color.Gray, shape = RoundedCornerShape(25.dp)),
        content = {
            // TODO : Copy this and modify for each input field, directly access the asset
            // -- Asset Name --
            OutlinedTextField(
                value = assetCode,
                onValueChange = { assetCode = it },
                label = { Text("Asset Code") }
            ) //OutlinedTextField

            // TODO : Create more fields and button to add asset, just use viewmodel

        } //Box content
    ) //Box
}