package com.example.geomomentdiary

import kotlinx.coroutines.flow.Flow

class DiaryRepository(private val diaryDao: DiaryDao) {

    // Mengambil semua data diary dalam bentuk Flow (otomatis update kalau ada perubahan)
    val allDiaries: Flow<List<DiaryEntity>> = diaryDao.getAllDiaries()

    // Fungsi untuk menambah data
    suspend fun insert(diary: DiaryEntity) {
        diaryDao.insertDiary(diary)
    }

    // Fungsi untuk memperbarui data
    suspend fun update(diary: DiaryEntity) {
        diaryDao.updateDiary(diary)
    }

    // Fungsi untuk menghapus data
    suspend fun delete(diary: DiaryEntity) {
        diaryDao.deleteDiary(diary)
    }
}