package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val articleId: String,
    val title: String,
    val king: String,
    val kingReignYear: String,
    val gregorianYear: Int,
    val lunarDate: String,
    val excerpt: String,
    val fullText: String,
    val originalHanjaText: String,
    val url: String,
    val locationNamesJson: String, // Comma separated location names
    val savedAt: Long = System.currentTimeMillis(),
    val userNote: String = ""
)
