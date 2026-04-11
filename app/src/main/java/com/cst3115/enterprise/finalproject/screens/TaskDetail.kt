package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar


@Composable
// TODO : replace with proper types once implemented
fun TaskDetailScreen(navController: NavHostController, taskViewModel: String, taskId: String?) {

    val task = "TODO : load task from viewmodel using taskId"

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Task Detail") },
        content = { padding ->
            Box(
                modifier = Modifier.padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center,
                content = {
                    TaskDetailContent(task)

                    // -- Delete / Deactivate button --
                    Button(
                        onClick = {
                            // TODO : Implement delete / deactivate task functionality using viewmodel
                        },
                        content = {
                            Text("Delete / Deactivate Asset")
                        }

                    ) //Button
                } //BoxContent
            ) //Box
        } //ScaffoldContent
    ) //Scaffold
}

@Composable
private fun TaskDetailContent(task: String) {
    // TODO : Implement the UI for displaying task details
}