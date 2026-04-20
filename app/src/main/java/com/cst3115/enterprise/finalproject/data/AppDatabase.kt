package com.cst3115.enterprise.finalproject.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import com.cst3115.enterprise.finalproject.data.entities.AssetEntityDAO
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import com.cst3115.enterprise.finalproject.data.entities.TaskEntityDAO

@Database(entities = [AssetEntity::class, TaskEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun assetDao(): AssetEntityDAO
    abstract fun taskDao(): TaskEntityDAO

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database")
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
