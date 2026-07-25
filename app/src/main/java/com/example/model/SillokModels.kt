package com.example.model

/**
 * Represents a geographical location tied to a historical event in the Sillok.
 */
data class SillokLocation(
    val name: String,             // e.g., "경복궁 집현전"
    val latitude: Double,         // e.g., 37.5796
    val longitude: Double,        // e.g., 126.9770
    val description: String,      // Historical explanation of the location
    val address: String,          // Street or administrative address
    val regionName: String = "한양 (서울)"
) {
    fun getGoogleMapsUrl(): String {
        return "https://www.google.com/maps/search/?api=1&query=$latitude,$longitude($name)"
    }
}

/**
 * Represents a single article from the Joseon Dynasty Annals (조선왕조실록).
 */
data class SillokArticle(
    val articleId: String,          // e.g. "kda_12512030_002"
    val title: String,              // Full title in Korean
    val king: String,               // e.g. "세종"
    val kingReignYear: String,      // e.g. "세종 25년"
    val gregorianYear: Int,         // e.g. 1443
    val lunarDate: String,          // e.g. "12월 30일 경술"
    val articleNumber: String = "", // e.g. "2번째기사"
    val excerpt: String,            // Short summary or excerpt
    val fullText: String = "",      // Full Korean translation
    val originalHanjaText: String = "", // Original Hanja text if available
    val url: String,                // Official URL on sillok.history.go.kr
    val locations: List<SillokLocation> = emptyList(),
    val categoryTags: List<SillokCategory> = emptyList()
)

enum class SillokCategory(val displayName: String) {
    CULTURE("문화/학문"),
    MILITARY("군사/전쟁"),
    POLITICS("정치/제도"),
    SCIENCE("과학/기술"),
    FOREIGN("외교/사신"),
    ROYAL("왕실/가례"),
    DISASTER("천재지변/재해")
}

/**
 * Joseon Dynasty King information for timeline and filtering.
 */
data class JoseonKing(
    val kingNumber: Int,         // 1 to 27
    val name: String,            // e.g. "세종"
    val hanjaName: String,       // e.g. "世宗"
    val reignPeriod: String,     // e.g. "1418년 ~ 1450년"
    val startYear: Int,          // 1418
    val endYear: Int,            // 1450
    val keyAchievements: String, // Major events during reign
    val sillokName: String       // e.g. "세종실록"
)

/**
 * Key historical timeline event preset.
 */
data class TimelinePreset(
    val year: Int,
    val king: String,
    val title: String,
    val description: String,
    val mainLocation: SillokLocation,
    val queryKeyword: String
)

/**
 * Filter configuration for searching Sillok articles.
 */
data class SearchFilter(
    val query: String = "",
    val selectedKing: String = "전체 왕", // "전체 왕" or King name like "세종"
    val startYear: Int = 1392,
    val endYear: Int = 1910,
    val searchType: String = "k" // "k" = 국역 (Korean), "w" = 원문 (Hanja)
)
