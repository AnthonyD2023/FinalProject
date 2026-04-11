package com.cst3115.enterprise.finalproject.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.sql.Date

@Entity(
    tableName = "tbl_task",
    foreignKeys = [
        ForeignKey(
            entity = AssetEntity::class,
            parentColumns = ["assetCode"],
            childColumns = ["assetCode"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TaskEntity (
    @PrimaryKey(autoGenerate = true) var taskId: Int = 0,
    var assetCode: Int,
    var dateCreated: Date,
    var description: String,
    var contact: String,
    var complete: Boolean
)