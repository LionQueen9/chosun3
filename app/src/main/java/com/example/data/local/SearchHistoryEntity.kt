package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val query: String,
    val selectedKing: String,
    val startYear: Int,
    val endYear: Int,
    val searchType: String,
    val timestamp: Long = System.currentTimeMillis(),
    val resultCount: Int = 0
)
