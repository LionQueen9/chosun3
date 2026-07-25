package com.example.data

import com.example.data.local.BookmarkDao
import com.example.data.local.BookmarkEntity
import com.example.data.local.SearchHistoryDao
import com.example.data.local.SearchHistoryEntity
import com.example.model.SearchFilter
import com.example.model.SillokArticle
import com.example.model.SillokCategory
import com.example.model.SillokLocation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit
import java.util.regex.Pattern

class SillokRepository(
    private val searchHistoryDao: SearchHistoryDao,
    private val bookmarkDao: BookmarkDao
) {
    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(8, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()

    // --- Search History Flow from Room ---
    val allSearchHistory: Flow<List<SearchHistoryEntity>> = searchHistoryDao.getAllSearchHistory()

    // --- Bookmarks Flow from Room ---
    val allBookmarks: Flow<List<SillokArticle>> = bookmarkDao.getAllBookmarks().map { entities ->
        entities.map { entity ->
            val locations = parseLocationsFromJson(entity.locationNamesJson)
            SillokArticle(
                articleId = entity.articleId,
                title = entity.title,
                king = entity.king,
                kingReignYear = entity.kingReignYear,
                gregorianYear = entity.gregorianYear,
                lunarDate = entity.lunarDate,
                excerpt = entity.excerpt,
                fullText = entity.fullText,
                originalHanjaText = entity.originalHanjaText,
                url = entity.url,
                locations = locations
            )
        }
    }

    fun isBookmarked(articleId: String): Flow<Boolean> = bookmarkDao.isBookmarked(articleId)

    suspend fun saveBookmark(article: SillokArticle, userNote: String = "") {
        val locationNames = article.locations.joinToString(",") { it.name }
        val entity = BookmarkEntity(
            articleId = article.articleId,
            title = article.title,
            king = article.king,
            kingReignYear = article.kingReignYear,
            gregorianYear = article.gregorianYear,
            lunarDate = article.lunarDate,
            excerpt = article.excerpt,
            fullText = article.fullText,
            originalHanjaText = article.originalHanjaText,
            url = article.url,
            locationNamesJson = locationNames,
            userNote = userNote
        )
        bookmarkDao.insertBookmark(entity)
    }

    suspend fun removeBookmark(articleId: String) {
        bookmarkDao.deleteBookmarkById(articleId)
    }

    suspend fun deleteHistoryById(id: Long) {
        searchHistoryDao.deleteHistoryById(id)
    }

    suspend fun clearHistory() {
        searchHistoryDao.clearAllHistory()
    }

    /**
     * Executes keyword search on Joseon Sillok.
     * Attempts live POST to sillok.history.go.kr, merges results with matching preset Sillok database,
     * and applies King and Year filters.
     */
    suspend fun searchSillok(filter: SearchFilter): List<SillokArticle> = withContext(Dispatchers.IO) {
        val results = mutableListOf<SillokArticle>()

        // 1. Search local preset database matching query, king, and year range
        val localMatches = searchLocalDatabase(filter)
        results.addAll(localMatches)

        // 2. Network live search to sillok.history.go.kr if query is non-empty
        if (filter.query.isNotBlank()) {
            try {
                val liveResults = fetchLiveSillokSearchResults(filter)
                for (liveArt in liveResults) {
                    if (results.none { it.articleId == liveArt.articleId }) {
                        results.add(liveArt)
                    }
                }
            } catch (e: Exception) {
                // Network unreachable or timeout -> graceful local fallback
                e.printStackTrace()
            }
        }

        // 3. Filter results by King and Year range
        var filteredList = results.toList()

        if (filter.selectedKing != "전체 왕") {
            filteredList = filteredList.filter { article ->
                article.king.contains(filter.selectedKing) || filter.selectedKing.contains(article.king)
            }
        }

        filteredList = filteredList.filter { article ->
            article.gregorianYear in filter.startYear..filter.endYear
        }

        // 4. Save search history to Room database
        searchHistoryDao.insertSearchHistory(
            SearchHistoryEntity(
                query = filter.query.ifBlank { "전체 실록" },
                selectedKing = filter.selectedKing,
                startYear = filter.startYear,
                endYear = filter.endYear,
                searchType = filter.searchType,
                resultCount = filteredList.size
            )
        )

        filteredList
    }

    private fun searchLocalDatabase(filter: SearchFilter): List<SillokArticle> {
        val q = filter.query.trim().lowercase()

        return SillokDataPresets.SAMPLE_SILLOK_ARTICLES.filter { article ->
            val matchesQuery = q.isBlank() ||
                    article.title.lowercase().contains(q) ||
                    article.excerpt.lowercase().contains(q) ||
                    article.fullText.lowercase().contains(q) ||
                    article.king.lowercase().contains(q) ||
                    article.locations.any { it.name.lowercase().contains(q) }

            matchesQuery
        }
    }

    private fun fetchLiveSillokSearchResults(filter: SearchFilter): List<SillokArticle> {
        val liveArticles = mutableListOf<SillokArticle>()
        val url = "https://sillok.history.go.kr/search/searchResultList.do"

        val formBody = FormBody.Builder()
            .add("searchKeyword", filter.query)
            .add("searchType", filter.searchType) // "k" = 국역, "w" = 원문
            .add("pageIndex", "1")
            .build()

        val request = Request.Builder()
            .url(url)
            .post(formBody)
            .header("User-Agent", "Mozilla/5.0 (Android; Mobile; rv:110.0)")
            .build()

        val response = okHttpClient.newCall(request).execute()
        val html = response.body?.string() ?: return emptyList()

        // Parse article items from HTML
        // Example href pattern: href="/id/kda_12512030_002"
        val pattern = Pattern.compile("href=\"/id/([a-zA-Z0-9_]+)\"[^>]*>(.*?)</a>", Pattern.DOTALL)
        val matcher = pattern.matcher(html)

        var count = 0
        while (matcher.find() && count < 10) {
            val articleId = matcher.group(1) ?: continue
            var rawTitle = matcher.group(2) ?: continue
            rawTitle = rawTitle.replace(Regex("<[^>]*>"), "").trim()

            if (rawTitle.isBlank() || articleId.isBlank()) continue

            // Determine King & Year from Title / Article ID
            val parsedKing = extractKingFromTitle(rawTitle)
            val parsedYear = extractGregorianYear(rawTitle, parsedKing)
            val locations = autoDetectLocations(rawTitle + " " + filter.query)

            val article = SillokArticle(
                articleId = articleId,
                title = rawTitle,
                king = parsedKing,
                kingReignYear = "${parsedKing}대 실록 기사",
                gregorianYear = parsedYear,
                lunarDate = "실록 본문 수록",
                excerpt = "조선왕조실록 공식 데이터베이스 기사 [ID: $articleId]. 클릭하여 국역/원문 및 지도 확인 가능.",
                fullText = rawTitle,
                url = "https://sillok.history.go.kr/id/$articleId",
                locations = locations
            )

            liveArticles.add(article)
            count++
        }

        return liveArticles
    }

    private fun extractKingFromTitle(title: String): String {
        for (king in SillokDataPresets.JOSEON_KINGS) {
            if (title.contains(king.name) || title.contains(king.sillokName)) {
                return king.name
            }
        }
        return "조선국왕"
    }

    private fun extractGregorianYear(title: String, kingName: String): Int {
        // Find king year match like "세종 25년"
        val kingObj = SillokDataPresets.JOSEON_KINGS.find { it.name == kingName }
        if (kingObj != null) {
            val pattern = Pattern.compile("${kingName}\\s*(\\d+)년")
            val matcher = pattern.matcher(title)
            if (matcher.find()) {
                val reignYear = matcher.group(1)?.toIntOrNull() ?: 1
                return kingObj.startYear + (reignYear - 1)
            }
            return kingObj.startYear
        }
        return 1500
    }

    private fun autoDetectLocations(text: String): List<SillokLocation> {
        val detected = mutableListOf<SillokLocation>()

        if (text.contains("경복궁") || text.contains("근정전")) detected.add(SillokDataPresets.LOC_GYEONGBOKGUNG)
        if (text.contains("집현전") || text.contains("수정전") || text.contains("훈민정음")) detected.add(SillokDataPresets.LOC_JIPHYEONJEON)
        if (text.contains("창덕궁") || text.contains("규장각")) detected.add(SillokDataPresets.LOC_CHANGDEOKGUNG)
        if (text.contains("화성") || text.contains("수원")) detected.add(SillokDataPresets.LOC_HWASEONG)
        if (text.contains("한산도") || text.contains("통제영")) detected.add(SillokDataPresets.LOC_HANSANDO)
        if (text.contains("명량") || text.contains("울돌목") || text.contains("진도")) detected.add(SillokDataPresets.LOC_MYEONGNYANG)
        if (text.contains("남한산성") || text.contains("삼전도")) detected.add(SillokDataPresets.LOC_NAMHANSANSEONG)
        if (text.contains("종묘")) detected.add(SillokDataPresets.LOC_JONGMYO)
        if (text.contains("전주") || text.contains("경기전")) detected.add(SillokDataPresets.LOC_JEONJU_SILLOK)

        if (detected.isEmpty()) {
            detected.add(SillokDataPresets.LOC_GYEONGBOKGUNG)
        }

        return detected
    }

    private fun parseLocationsFromJson(namesJson: String): List<SillokLocation> {
        if (namesJson.isBlank()) return listOf(SillokDataPresets.LOC_GYEONGBOKGUNG)

        val names = namesJson.split(",").map { it.trim() }
        val allPresetLocs = listOf(
            SillokDataPresets.LOC_GYEONGBOKGUNG,
            SillokDataPresets.LOC_JIPHYEONJEON,
            SillokDataPresets.LOC_CHANGDEOKGUNG,
            SillokDataPresets.LOC_HWASEONG,
            SillokDataPresets.LOC_HANSANDO,
            SillokDataPresets.LOC_MYEONGNYANG,
            SillokDataPresets.LOC_NAMHANSANSEONG,
            SillokDataPresets.LOC_JONGMYO,
            SillokDataPresets.LOC_JEONJU_SILLOK,
            SillokDataPresets.LOC_ODAESAN_SILLOK,
            SillokDataPresets.LOC_DEOKSUGUNG
        )

        val matched = allPresetLocs.filter { loc -> names.any { it.contains(loc.name) || loc.name.contains(it) } }
        return matched.ifEmpty { listOf(SillokDataPresets.LOC_GYEONGBOKGUNG) }
    }
}
