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
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity

// TODO : Add viewmodel to params
@Composable
fun AssetListScreen(navController: NavHostController) {

    // TODO : Replace with final Asset data entity as type of list
    var assetList by remember { mutableStateOf(listOf<TaskEntity>()) }

    // TODO : load the assets from the view model into the asset list

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Assets") },
        content = { padding ->
            LazyColumn(
                modifier = Modifier.padding(padding),
                content = {
                    items(assetList.size) { index ->
                        val asset = assetList[index]
                        AssetListItem(asset, onClick = {
                            // TODO : Navigate to Asset Detail Screen with asset.id
                        })
                    } //LazyColumn items
                } //LazyColumn content
            ) //LazyColumn

            FloatingActionButton(
                modifier = Modifier.padding(16.dp),
                onClick = {
                    // TODO : Navigate to Asset Creation Screen
                },
                content = {
                    Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.Add,
                    contentDescription = "Add Asset"
                    ) //Icon
                } //FloatingActionButton content
            ) //FloatingActionButton
        } //Scaffold content
    ) //Scaffold
}


// TODO : replace TaskEntity with AssetEntity once defined
@Composable
private fun AssetListItem(asset: TaskEntity, onClick : () -> Unit) {
    // TODO : Implement list item UI, and trigger onClick
}