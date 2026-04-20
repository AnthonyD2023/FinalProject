package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskEntityDAO {

    @Upsert
    suspend fun upsert(task: TaskEntity)

    @Query("SELECT * FROM tbl_task WHERE complete = :completed")
    fun getTaskByCompletion(completed: Boolean): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tbl_task WHERE taskId = :id")
    suspend fun getTaskById(id: Int): TaskEntity

    @Query("SELECT * FROM tbl_task")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Delete
    suspend fun delete(task: TaskEntity)
}