package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.PrimaryKey
import androidx.room.Entity
import java.sql.Date

@Entity(tableName = "tbl_asset")
data class AssetEntity (
    @PrimaryKey(autoGenerate = true) var assetCode: Int = 0,
    var datePurchased: Date,
    var expectedLifespan: Int,
    var make: String,
    var model: String,
    var serialNumber: String,
    var description: String
)