package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert

@Dao
interface AssetEntityDAO {

    @Insert
    suspend fun insert(asset: AssetEntity)

    @Delete
    suspend fun delete(asset: AssetEntity)

}