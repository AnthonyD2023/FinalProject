package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AssetEntityDAO {

    @Upsert
    suspend fun upsert(asset: AssetEntity)

    @Query("SELECT * FROM tbl_asset WHERE assetCode = :id")
    suspend fun getAssetById(id: Int): AssetEntity

    @Query("SELECT * FROM tbl_asset")
    fun getAllAssets(): Flow<List<AssetEntity>>

    @Delete
    suspend fun delete(asset: AssetEntity)
}