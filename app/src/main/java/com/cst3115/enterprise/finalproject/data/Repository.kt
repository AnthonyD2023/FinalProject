package com.cst3115.enterprise.finalproject.data

import android.content.Context
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import com.cst3115.enterprise.finalproject.data.entities.AssetEntityDAO
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import com.cst3115.enterprise.finalproject.data.entities.TaskEntityDAO
import kotlinx.coroutines.flow.Flow

class Repository(ctx: Context) {

    private val assetDao: AssetEntityDAO = AppDatabase.getDatabase(ctx).assetDao()
    private val taskDao: TaskEntityDAO = AppDatabase.getDatabase(ctx).taskDao()

    // Assets ======================================================================

    suspend fun upsertAsset(asset: AssetEntity) { assetDao.upsert(asset) }
    suspend fun getAssetById(id: Int): AssetEntity { return assetDao.getAssetById(id) }
    fun getAllAssets(): Flow<List<AssetEntity>> { return assetDao.getAllAssets() }
    suspend fun deleteAsset(asset: AssetEntity) { assetDao.delete(asset) }

    // Tasks =======================================================================

    suspend fun upsertTask(task: TaskEntity) { taskDao.upsert(task) }
    suspend fun getTaskById(id: Int): TaskEntity { return taskDao.getTaskById(id) }
    fun getTaskByCompletion(completed: Boolean): Flow<List<TaskEntity>> { return taskDao.getTaskByCompletion(completed) }
    fun getAllTasks(): Flow<List<TaskEntity>> { return taskDao.getAllTasks() }
    suspend fun deleteTask(task: TaskEntity) { taskDao.delete(task) }
}