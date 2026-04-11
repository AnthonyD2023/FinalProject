package com.cst3115.enterprise.finalproject

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cst3115.enterprise.finalproject.screens.*

object Routes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val TASKS = "tasks"
    const val ASSETS = "assets"
    const val ASSET_DETAIL = "asset_detail"
    const val TASK_DETAIL = "task_detail"
    const val CREATE_ASSET = "create_assets"
    const val CREATE_TASK = "create_tasks"
}


// TODO : add view model parameters to the composable functions as needed
@Composable
fun AppNavigation(navController: NavHostController){

    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }
        composable(Routes.DASHBOARD) {
            DashboardScreen(navController)
        }
        composable(Routes.TASKS) {
            TaskListScreen(navController)
        }
        composable(Routes.ASSETS) {
            AssetListScreen(navController)
        }
        composable(Routes.ASSET_DETAIL + "/{assetId}") {
            backStackEntry ->
            val assetId = backStackEntry.arguments?.getString("assetId")
            AssetDetailScreen(navController, "REPLACE WITH VIEW MODEL HERE *****", assetId)
        }
        composable(Routes.TASK_DETAIL + "/{taskId}") {
            backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")
            TaskDetailScreen(navController,"REPLACE WITH VIEW MODEL HERE *****", taskId)
        }
        composable(Routes.CREATE_ASSET) {
            AddAssetScreen(navController, "REPLACE WITH VIEW MODEL HERE *****")
        }
        composable(Routes.CREATE_TASK) {
            CreateTaskScreen(navController)
        }
    }

}