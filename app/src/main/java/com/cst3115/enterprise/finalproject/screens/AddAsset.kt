package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar
import com.cst3115.enterprise.finalproject.data.MainViewModel
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import java.sql.Date

@Composable
fun AddAssetScreen(navController: NavHostController, viewModel: MainViewModel) {

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Add Asset") },
        content = { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.TopCenter,
                content = {
                    InputForm(
                        onSave = { asset ->
                                viewModel.upsertAsset(asset)
                            navController.popBackStack()
                        }
                    ) // Input Form
                } // Box Content
            ) // Box
        } // Scaffold Content
    ) // Scaffold
}

@Composable
private fun InputForm(onSave: (AssetEntity) -> Unit) {
    var make by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var serialNumber by remember { mutableStateOf("") }
    var expectedLifespan by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        content = {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = {
                    Text(
                        text = "Asset Details",
                        style = MaterialTheme.typography.titleLarge
                    )

                    OutlinedTextField(
                        value = make,
                        onValueChange = { make = it },
                        label = { Text("Make") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = model,
                        onValueChange = { model = it },
                        label = { Text("Model") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = serialNumber,
                        onValueChange = { serialNumber = it },
                        label = { Text("Serial Number") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = expectedLifespan,
                        onValueChange = { expectedLifespan = it },
                        label = { Text("Expected Lifespan (Years)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            val asset = AssetEntity(
                                make = make,
                                model = model,
                                serialNumber = serialNumber,
                                expectedLifespan = expectedLifespan.toIntOrNull() ?: 0,
                                description = description,
                                datePurchased = Date(System.currentTimeMillis()) // Default to today
                            )
                            onSave(asset)
                        },
                        enabled = make.isNotBlank() && model.isNotBlank() && serialNumber.isNotBlank() && serialNumber.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            Text("Save Asset")
                        } // Button Content
                    ) // Button
                } // Column Content
            ) // Column
        } // Card Content
    ) // Card
}
