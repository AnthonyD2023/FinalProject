package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert

@Dao
interface TaskEntityDAO {

    @Insert
    suspend fun insert(task: TaskEntity)

    @Delete
    suspend fun delete(task: TaskEntity)
}