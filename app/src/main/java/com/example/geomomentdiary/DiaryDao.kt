package com.example.geomomentdiary

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface DiaryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDiary(diary: DiaryEntity)

    // Fungsi untuk memperbarui/mengedit catatan diary
    @Update
    suspend fun updateDiary(diary: DiaryEntity)

    // Fungsi untuk menghapus catatan diary
    @Delete
    suspend fun deleteDiary(diary: DiaryEntity)

    // Fungsi untuk mengambil semua data diary dan diurutkan dari yang terbaru
    @Query("SELECT * FROM diary_table ORDER BY id DESC")
    fun getAllDiaries(): Flow<List<DiaryEntity>>
}