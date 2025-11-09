package com.example.tienda.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val imageUrl: String?,
    val date: String,
    val price: Double,
    val status: String
)
