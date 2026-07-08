package com.example.geomomentdiary

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diary_table")
data class DiaryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val date: String,
    // Kolom untuk GPS Lokasi
    val latitude: Double,
    val longitude: Double
)