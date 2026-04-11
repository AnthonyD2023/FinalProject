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

// TODO : Implement Task Detail Screen, includes deleting / deactivating the asset

@Composable
// TODO : replace with proper types once implemented
fun AssetDetailScreen(navController: NavHostController, assetViewModel: String, assetId: String?) {

    val asset = "TODO : load asset from viewmodel using assetId"

    Scaffold(
        topBar = { CustomTopAppBar(navController, "Asset Detail") },
        content = { padding ->
            Box(
                modifier = Modifier.padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center,
                content = {
                    AssetDetailContent(asset)

                    // -- Delete / Deactivate button --
                    Button(
                        onClick = {
                            // TODO : Implement delete / deactivate asset functionality using viewmodel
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

// TODO : replace with appropriate type
@Composable
private fun AssetDetailContent(asset: String) {
    // TODO : Implement the UI for displaying asset details
}