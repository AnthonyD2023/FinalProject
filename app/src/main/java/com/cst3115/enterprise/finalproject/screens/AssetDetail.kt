package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar
import com.cst3115.enterprise.finalproject.data.MainViewModel
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import java.sql.Date

@Composable
fun AssetDetailScreen(navController: NavHostController, assetViewModel: MainViewModel, assetId: String?) {
    val id = assetId?.toIntOrNull() ?: 0
    var asset by remember { mutableStateOf<AssetEntity?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(id) { asset = assetViewModel.getAssetById(id) }

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Asset Detail") },
        content = { padding ->
            if (asset == null) {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(12.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    EditableDetailItem(label = "Asset Code", value = asset!!.assetCode.toString(), onSave = {}, isReadOnly = true)
                    EditableDetailItem(label = "Make", value = asset!!.make, onSave = {
                        asset = asset!!.copy(make = it)
                    })
                    EditableDetailItem(label = "Model", value = asset!!.model, onSave = {
                        asset = asset!!.copy(model = it)
                    })
                    EditableDetailItem(label = "Serial Number", value = asset!!.serialNumber, onSave = {
                        asset = asset!!.copy(serialNumber = it)
                    })
                    EditableDetailItem(label = "Purchase Date", value = asset!!.datePurchased.toString(), onSave = {
                        try {
                            val newDate = Date.valueOf(it)
                            asset = asset!!.copy(datePurchased = newDate)
                        } catch (e: Exception) {}
                    })
                    EditableDetailItem(label = "Lifespan", value = asset!!.expectedLifespan.toString(), onSave = {
                        val years = it.toIntOrNull() ?: asset!!.expectedLifespan
                        asset = asset!!.copy(expectedLifespan = years)
                    })
                    EditableDetailItem(label = "Description", value = asset!!.description, onSave = {
                        asset = asset!!.copy(description = it)
                    })

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            asset?.let {
                                assetViewModel.upsertAsset(it)
                                navController.popBackStack()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save Changes")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { showDeleteDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Delete Asset")
                    }
                }
            }

            if (showDeleteDialog) {
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = false },
                    title = { Text("Delete Asset") },
                    text = { Text("Are you sure you want to delete this asset? This action cannot be undone.") },
                    confirmButton = {
                        TextButton(onClick = {
                            asset?.let { assetViewModel.deleteAsset(it) }
                            showDeleteDialog = false
                            navController.popBackStack()
                        }) { Text("Delete") }
                    }, // Confirm Button
                    dismissButton = {
                        TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
                    } // Dismiss Button
                ) // AlertDialog
            } // Show Delete Dialog
        } // Scaffold Content
    ) // Scaffold
}

@Composable
private fun EditableDetailItem(
    label: String,
    value: String,
    onSave: (String) -> Unit,
    isReadOnly: Boolean = false
) {
    var isEditing by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf(value) }

    LaunchedEffect(value) {
        text = value
    }

    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        if (isEditing && !isReadOnly) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    Row {
                        IconButton(onClick = {
                            onSave(text)
                            isEditing = false
                        }) {
                            Icon(Icons.Default.Done, contentDescription = "Save")
                        }
                        IconButton(onClick = {
                            text = value
                            isEditing = false
                        }) {
                            Icon(Icons.Default.Clear, contentDescription = "Cancel")
                        }
                    }
                }
            )
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "$label: ",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                )
                if (!isReadOnly) {
                    IconButton(onClick = { isEditing = true }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit $label", modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
    }
}