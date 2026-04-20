package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.Routes
import com.cst3115.enterprise.finalproject.data.MainViewModel
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController, viewModel: MainViewModel) {
    val assets by viewModel.assetList.collectAsState()
    val tasks by viewModel.taskList.collectAsState()

    // Top Bar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                actions = {

                    // Log Out Button
                    TextButton(
                        onClick = {
                            navController.navigate(Routes.LOGIN)
                        },
                        content = {
                            Text(
                                text = "Log Out",
                                color = MaterialTheme.colorScheme.error
                            ) // Text
                        } // TextButton Content
                    ) // TextButton
                } // TopAppBar Actions
            ) // TopAppBar
        }, // TopBar

        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                content = {
                    DashboardStatCard(assets, tasks)
                    Spacer(modifier = Modifier.height(16.dp))
                    DashboardTabbedCard(
                        assets = assets,
                        tasks = tasks,
                        onAddAsset = { navController.navigate(Routes.CREATE_ASSET) },
                        onAddTask = { navController.navigate(Routes.CREATE_TASK) },
                        onAssetClick = { asset -> navController.navigate("${Routes.ASSET_DETAIL}/${asset.assetCode}") },
                        onTaskClick = { task -> navController.navigate("${Routes.TASK_DETAIL}/${task.taskId}") },
                        onDeleteAsset = { asset -> viewModel.deleteAsset(asset) },
                        onDeleteTask = { task -> viewModel.deleteTask(task) }
                    ) // Dashboard Tabbed Card
                } // Column Content
            ) // Column
        } // Scaffold Content
    ) // Scaffold
}

@Composable
private fun DashboardStatCard(assets: List<AssetEntity>, tasks: List<TaskEntity>) {

    // Stats card
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        content = {
            Column(
                modifier = Modifier.padding(16.dp),
                content = {
                    Text(
                        text = "Overview",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    ) // Text

                    Spacer(modifier = Modifier.height(8.dp))

                    // Stats items (The count of assets and open tasks)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        StatItem(label = "Total Assets", value = assets.size.toString(), modifier = Modifier.weight(1f))
                        StatItem(label = "Open Tasks", value = tasks.count { !it.complete }.toString(), modifier = Modifier.weight(1f))
                    } // Row
                } // Column Content
            ) // Column
        } // Row Content
    ) // Card
}

@Composable
private fun StatItem(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
            content = {
            Text(text = value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(text = label, style = MaterialTheme.typography.bodySmall)
        } // Column Content
    ) // Column
}

@Composable
private fun DashboardTabbedCard(assets: List<AssetEntity>, tasks: List<TaskEntity>, onAddAsset: () -> Unit, onAddTask: () -> Unit, onAssetClick: (AssetEntity) -> Unit, onTaskClick: (TaskEntity) -> Unit, onDeleteAsset: (AssetEntity) -> Unit, onDeleteTask: (TaskEntity) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 2 })
    val coroutineScope = rememberCoroutineScope()
    val titles = listOf("Assets", "Tasks")
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(400.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        content = {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.background(MaterialTheme.colorScheme.surface),
                    content =  {
                        TabRow(
                            selectedTabIndex = pagerState.currentPage,
                            modifier = Modifier.weight(1f),
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.primary,
                            indicator = { tabPositions -> if (pagerState.currentPage < tabPositions.size)
                                TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[pagerState.currentPage])) }
                        ) {
                            titles.forEachIndexed { index, title ->
                                Tab(
                                    selected = pagerState.currentPage == index,
                                    onClick = {
                                        coroutineScope.launch { pagerState.animateScrollToPage(index) }
                                    },
                                    text = { Text(text = title) }
                                ) // Tab
                            } // ForEach
                        } // Tab Row

                        Box(
                            modifier = Modifier
                                .height(48.dp)
                                .padding(end = 8.dp),
                            contentAlignment = Alignment.Center,
                            content = {

                                // + button for adding a task or asset
                                IconButton(
                                    onClick = { expanded = true },
                                    modifier = Modifier.size(48.dp),
                                    content = {
                                        Icon(
                                            imageVector = Icons.Default.Add,
                                            contentDescription = "Add",
                                            tint = MaterialTheme.colorScheme.primary
                                        ) // Icon
                                    } // IconButton Content
                                ) // IconButton

                                // Dropdown menu for adding a task or asset
                                DropdownMenu(
                                    expanded = expanded,
                                    shape = RoundedCornerShape(16.dp),
                                    onDismissRequest = { expanded = false },
                                    content = {
                                        DropdownMenuItem(
                                            text = { Text("Add Asset") },
                                            onClick = {
                                                expanded = false
                                                onAddAsset()
                                            }
                                        ) // DropdownMenuItem (Asset)

                                        DropdownMenuItem(
                                            text = { Text("Add Task") },
                                            onClick = {
                                                expanded = false
                                                onAddTask()
                                            }
                                        ) // DropdownMenuItem (Task)
                                    } // DropdownMenu Content
                                ) // DropdownMenu
                            } // Box Content
                        )
                    } // Row Content
                ) // Row

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    when (page) {
                        0 -> AssetListTab(assets, onAssetClick, onDeleteAsset)
                        1 -> TaskListTab(tasks, onTaskClick, onDeleteTask)
                    } // Page switch
                } // HorizontalPager (Asset/Task List)
            } // Column
        } // Card Content
    ) // Card
}

@Composable
private fun AssetListTab(assets: List<AssetEntity>, onAssetClick: (AssetEntity) -> Unit, onDeleteAsset: (AssetEntity) -> Unit) {
    var assetToDelete by remember { mutableStateOf<AssetEntity?>(null) }

    // If there are no assets, display a message. Otherwise, show the assets as an ordered list
    if (assets.isEmpty())
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("No assets found") }
    else {
        LazyColumn(
            modifier = Modifier.fillMaxSize()) {
            items(assets) { asset ->
                ListItem(
                    modifier = Modifier.clickable { onAssetClick(asset) },
                    headlineContent = { Text("${asset.make}: ${asset.model}") },
                    supportingContent = { Text("SN: ${asset.serialNumber}") },
                    trailingContent = {

                        // Delete button (on the asset list item)
                        IconButton(onClick = { assetToDelete = asset }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Asset")
                        } // IconButton
                    } // ListItem Content
                ) // ListItem

                HorizontalDivider()

            } // ForEach
        } // LazyColumn
    } // Else

    // Prompt the user to ensure they want to delete the asset
    assetToDelete?.let { asset ->
        AlertDialog(
            onDismissRequest = { assetToDelete = null },
            title = { Text("Delete Asset") },
            text = { Text("Are you sure you want to delete this asset? This action cannot be undone.") },

            // Delete button
            confirmButton = {
                TextButton(onClick = {
                    onDeleteAsset(asset)
                    assetToDelete = null
                }) { Text("Delete") }
            },

            // Cancel button
            dismissButton = {
                TextButton(onClick = { assetToDelete = null }) { Text("Cancel") }
            }
        ) // AlertDialog
    } // Foreach
}

@Composable
private fun TaskListTab(tasks: List<TaskEntity>, onTaskClick: (TaskEntity) -> Unit, onDeleteTask: (TaskEntity) -> Unit) {
    var taskToDelete by remember { mutableStateOf<TaskEntity?>(null) }

    // If there are no tasks, display a message. Otherwise, show the tasks as an ordered list
    if (tasks.isEmpty())
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("No tasks found") }
    else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(tasks) { task ->
                ListItem(
                    modifier = Modifier.clickable { onTaskClick(task) },
                    headlineContent = { Text(task.description) },
                    supportingContent = { Text("Asset Code: ${task.assetCode} - ${if (task.complete) "Done" else "Pending"}") },
                    leadingContent = {
                        if (task.complete) Icon(Icons.Default.Done, contentDescription = null) },
                    trailingContent = {
                        IconButton(onClick = { taskToDelete = task }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Task")
                        } // IconButton
                    } // ListItem Content
                ) // ListItem

                HorizontalDivider()

            } // ForEach
        } // LazyColumn
    }

    // Prompt the user to ensure they want to delete the task
    taskToDelete?.let { task ->
        AlertDialog(
            onDismissRequest = { taskToDelete = null },
            title = { Text("Delete Task") },
            text = { Text("Are you sure you want to delete this task? This action cannot be undone.") },

            // Delete button
            confirmButton = {
                TextButton(onClick = {
                    onDeleteTask(task)
                    taskToDelete = null
                }) { Text("Delete") }
            },

            // Cancel button
            dismissButton = {
                TextButton(onClick = { taskToDelete = null }) { Text("Cancel") }
            } // Dismiss Button
        ) // AlertDialog
    } // Foreach
}
