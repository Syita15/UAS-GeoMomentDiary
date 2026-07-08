package com.example.geomomentdiary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DiaryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DiaryRepository
    val allDiaries: LiveData<List<DiaryEntity>>

    init {
        // Menginisialisasi DAO, Database, dan Repository
        val diaryDao = DiaryDatabase.getDatabase(application).diaryDao()
        repository = DiaryRepository(diaryDao)
        // Mengubah Flow dari Repository menjadi LiveData agar mudah diobservasi oleh UI
        allDiaries = repository.allDiaries.asLiveData()
    }

    // Menjalankan fungsi insert di Background Thread (Coroutine)
    fun insert(diary: DiaryEntity) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(diary)
    }

    // Menjalankan fungsi update di Background Thread
    fun update(diary: DiaryEntity) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(diary)
    }

    // Menjalankan fungsi delete di Background Thread
    fun delete(diary: DiaryEntity) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(diary)
    }
}