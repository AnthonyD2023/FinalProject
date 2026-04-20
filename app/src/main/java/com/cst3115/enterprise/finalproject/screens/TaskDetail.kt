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
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import java.sql.Date

@Composable
fun TaskDetailScreen(navController: NavHostController, taskViewModel: MainViewModel, taskId: String?) {
    val id = taskId?.toIntOrNull() ?: 0
    var task by remember { mutableStateOf<TaskEntity?>(null) }
    var assetName by remember { mutableStateOf("Loading...") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Fetch the target task (and the asset tied to it)
    LaunchedEffect(id) {
        val fetchedTask = taskViewModel.getTaskById(id)
        task = fetchedTask
        if (fetchedTask != null) {
            val asset = taskViewModel.getAssetById(fetchedTask.assetCode)
            assetName = "${asset.make} ${asset.model}"
        }
    }

    // Topbar
    Scaffold(
        topBar = { CustomTopAppBar(navController, "Task Detail") },
        content = { padding ->
            if (task == null) {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(12.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    content = {

                        // Inputs
                        EditableDetailItem(label = "Task ID", value = task!!.taskId.toString(), onSave = {}, isReadOnly = true)
                        EditableDetailItem(label = "Asset", value = assetName, onSave = {}, isReadOnly = true)
                        EditableDetailItem(label = "Description", value = task!!.description, onSave = { task = task!!.copy(description = it) })
                        EditableDetailItem(label = "Contact", value = task!!.contact, onSave = { task = task!!.copy(contact = it) })
                        EditableDetailItem(label = "Created", value = task!!.dateCreated.toString(), onSave = {
                             try {
                                val newDate = Date.valueOf(it)
                                task = task!!.copy(dateCreated = newDate)
                            } catch (e: Exception) {}
                        })

                        // Status row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            content = {
                                Text(
                                    text = "Status: ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.width(100.dp)
                                )
                                Text(
                                    text = if (task!!.complete) "Complete" else "Pending",
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                                )
                                Switch(
                                    checked = task!!.complete,
                                    onCheckedChange = {
                                        task = task!!.copy(complete = it)
                                    }
                                ) // Switch
                            } // Row Content
                        ) // Row

                        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
                        Spacer(modifier = Modifier.height(24.dp))

                        // Save changes button
                        Button(
                            onClick = {
                                task?.let {
                                    taskViewModel.upsertTask(it)
                                    navController.popBackStack()
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            content = { Text("Save Changes") }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Delete task button
                        Button(
                            onClick = { showDeleteDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                            modifier = Modifier.fillMaxWidth(),
                            content = { Text("Delete Task") }
                        ) // Button
                    } // Column Content
                ) // Column
            } // Else

            // Do a pop up if the user presses the Delete Task button
            if (showDeleteDialog) {
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = false },
                    title = { Text("Delete Task") },
                    text = { Text("Are you sure you want to delete this task? This action cannot be undone.") },

                    // Delete Button
                    confirmButton = {
                        TextButton(onClick = {
                            task?.let { taskViewModel.deleteTask(it) }
                            showDeleteDialog = false
                            navController.popBackStack()
                        }) {
                            Text("Delete")
                        }
                    },

                    // Cancel Button
                    dismissButton = {
                        TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
                    }
                ) // AlertDialog
            } // If
        } // Scaffold Content
    ) // Scaffold
}

@Composable
private fun EditableDetailItem(label: String, value: String, onSave: (String) -> Unit, isReadOnly: Boolean = false) {
    var isEditing by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf(value) }

    LaunchedEffect(value) {
        text = value
    }

    Column(
        modifier = Modifier.padding(vertical = 4.dp)) {
        if (isEditing && !isReadOnly) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            // Make the input field editable if it should be
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {

                    // Save and cancel buttons for the inputs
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
                    } // Row
                } // Trailing Icon
            ) // OutlinedTextField
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
                content = {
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

                    // Draw the text as normal text if it is immutable
                    if (!isReadOnly) {
                        IconButton(
                            onClick = { isEditing = true }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit $label", modifier = Modifier.size(20.dp))
                        } // IconButton
                    } // If
                } // Row Content
            ) // Row
        } // Else

        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))

    } // Column Content
}