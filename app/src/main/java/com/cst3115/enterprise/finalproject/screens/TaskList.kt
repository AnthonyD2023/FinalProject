package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar
import com.cst3115.enterprise.finalproject.Routes
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity


// TODO : add view model
@Composable
fun TaskListScreen(navController: NavHostController) {

    // TODO : Replace with final Task data entity as type of list
    var taskList by remember { mutableStateOf(listOf<TaskEntity>()) }

    // TODO : load the tasks from the view model into the tasklist

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Tasks") },
        content = { padding ->
            LazyColumn(
                modifier = Modifier.padding(padding),
                content = {
                    items(taskList.size) { index ->
                        val task = taskList[index]
                        AssetListItem(task, onClick = {

                            navController.navigate(Routes.TASK_DETAIL)
                            // TODO : include task id in navigation
                        })
                    } //LazyColumn items
                } //LazyColumn content
            ) //LazyColumn

            FloatingActionButton(
                modifier = Modifier.padding(padding),
                onClick = {
                    navController.navigate(Routes.CREATE_TASK)
                },
                content = {
                    Icon(
                        imageVector = androidx.compose.material.icons.Icons.Default.Add,
                        contentDescription = "Add Task"
                    ) //Icon
                } //FloatingActionButton content
            ) //FloatingActionButton
        } //Scaffold content
    ) //Scaffold
}


@Composable
private fun AssetListItem(task: TaskEntity, onClick : () -> Unit) {
    // TODO : Implement list item UI, and trigger onClick
}