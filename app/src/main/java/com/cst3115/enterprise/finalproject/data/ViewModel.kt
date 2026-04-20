package com.cst3115.enterprise.finalproject.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.cst3115.enterprise.finalproject.data.entities.AssetEntity
import com.cst3115.enterprise.finalproject.data.entities.TaskEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val repository: Repository) : ViewModel() {

    val assetList: StateFlow<List<AssetEntity>> = repository.getAllAssets()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val taskList: StateFlow<List<TaskEntity>> = repository.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun upsertAsset(asset: AssetEntity) {
        viewModelScope.launch {
            repository.upsertAsset(asset)
        }
    }

    suspend fun getAssetById(id: Int): AssetEntity {
        return repository.getAssetById(id)
    }

    fun deleteAsset(asset: AssetEntity) {
        viewModelScope.launch {
            repository.deleteAsset(asset)
        }
    }

    fun upsertTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.upsertTask(task)
        }
    }

    suspend fun getTaskById(id: Int): TaskEntity {
        return repository.getTaskById(id)
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }
}

class ViewModelFactory(private val repository: Repository): ViewModelProvider.Factory {
    override fun<T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(MainViewModel::class.java)) return MainViewModel(repository) as T
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}