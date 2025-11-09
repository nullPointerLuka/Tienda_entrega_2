package com.example.tienda.data.local

import com.example.tienda.data.local.HistoryDao
import com.example.tienda.data.local.HistoryEntity
import kotlinx.coroutines.flow.Flow

class HistoryRepository(private val dao: HistoryDao) {

    fun getAllHistory(): Flow<List<HistoryEntity>> = dao.getAllHistory()

    suspend fun insertHistory(item: HistoryEntity) = dao.insertHistory(item)
}
