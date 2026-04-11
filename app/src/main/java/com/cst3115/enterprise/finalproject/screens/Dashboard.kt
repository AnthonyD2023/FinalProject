package com.cst3115.enterprise.finalproject.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.cst3115.enterprise.finalproject.CustomTopAppBar


@Composable
fun DashboardScreen(navController: NavHostController){
    Scaffold(
        topBar = { CustomTopAppBar(navController, "Fleet Dashboard") },
        content = { innerPadding ->

            // -- This column ensures content is stacked vertically
            Column (
                modifier = androidx.compose.ui.Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                content = {

                    DashboardStatCard()

                    DashboardNavButtons(navController)

                }
            )
        }
    )
}

@Composable
private fun DashboardStatCard(){
        // TODO : implement basic statistics card
}

@Composable
private fun DashboardNavButtons(navController: NavHostController){
        // TODO : implement navigation buttons to other screens

}