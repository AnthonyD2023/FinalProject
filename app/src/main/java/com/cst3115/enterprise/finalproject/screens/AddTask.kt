package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import java.sql.Date

@Composable
fun AddTaskScreen(navController: NavHostController, viewModel: MainViewModel) {
    val assets by viewModel.assetList.collectAsState()

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Add Task") },
        content = { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.TopCenter,
                content = {
                    TaskInputForm(
                        assets = assets,
                        onSave = { task ->
                            viewModel.upsertTask(task)
                            navController.popBackStack()
                        }
                    ) // Task Input Form
                } // Box Content
            ) // Box
        } // Scaffold Content
    ) // Scaffold
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskInputForm(assets: List<AssetEntity>, onSave: (TaskEntity) -> Unit) {
    var selectedAsset by remember { mutableStateOf<AssetEntity?>(null) }
    var description by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var complete by remember { mutableStateOf(false) }
    var isExpanded by remember { mutableStateOf(false) }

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
                        text = "Task Details",
                        style = MaterialTheme.typography.titleLarge
                    )

                    // Asset Dropdown
                    ExposedDropdownMenuBox(
                        expanded = isExpanded,
                        onExpandedChange = { isExpanded = !isExpanded },
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            OutlinedTextField(
                                value = selectedAsset?.let { "${it.make} ${it.model} (${it.serialNumber})" } ?: "",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Select Asset") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            ) // OutlinedTextField

                            ExposedDropdownMenu(
                                expanded = isExpanded,
                                onDismissRequest = { isExpanded = false },
                                content = {
                                    assets.forEach { asset ->
                                        DropdownMenuItem(
                                            text = { Text("${asset.make} ${asset.model} - ${asset.serialNumber}") },
                                            onClick = {
                                                selectedAsset = asset
                                                isExpanded = false
                                            },
                                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                                        ) // DropdownMenuItem
                                    } // Foreach
                                } // ExposedDropdownMenu Content
                            ) // ExposedDropdownMenu
                        }  // ExposedDropdownMenuBox Content
                    ) // ExposedDropdownMenuBox

                    // Text Inputs
                    OutlinedTextField(
                        value = contact,
                        onValueChange = { contact = it },
                        label = { Text("Contact Person") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Task Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            Checkbox(
                                checked = complete,
                                onCheckedChange = { complete = it }
                            )
                            Text(text = "Mark as Complete")
                        } // Row Content
                    ) // Row

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            selectedAsset?.let { asset ->
                                val task = TaskEntity(
                                    assetCode = asset.assetCode,
                                    description = description,
                                    contact = contact,
                                    dateCreated = Date(System.currentTimeMillis()),
                                    complete = complete
                                ) // Task Entity
                                onSave(task)
                            } // Foreach
                        },
                        enabled = selectedAsset != null && description.isNotBlank() && contact.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        content = { Text("Save Task") }
                    ) // Button
                } // Column Content
            ) // Column
        } // Card Content
    ) // Card
}
