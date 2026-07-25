package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.SearchFilter
import com.example.model.SillokArticle
import com.example.model.SillokLocation
import com.example.ui.components.ArticleCard
import com.example.ui.components.SearchFilterSection
import com.example.ui.theme.*

@Composable
fun SearchScreen(
    filterState: SearchFilter,
    articles: List<SillokArticle>,
    bookmarkedIds: Set<String>,
    isLoading: Boolean,
    onQueryChange: (String) -> Unit,
    onSearchExecute: () -> Unit,
    onKingSelect: (String) -> Unit,
    onYearRangeChange: (Int, Int) -> Unit,
    onSearchTypeChange: (String) -> Unit,
    onQuickTagSelect: (String) -> Unit,
    onArticleClick: (SillokArticle) -> Unit,
    onMapClick: (SillokLocation) -> Unit,
    onBookmarkToggle: (SillokArticle) -> Unit,
    onShareClick: (SillokArticle) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        SearchFilterSection(
            filterState = filterState,
            onQueryChange = onQueryChange,
            onSearchExecute = onSearchExecute,
            onKingSelect = onKingSelect,
            onYearRangeChange = onYearRangeChange,
            onSearchTypeChange = onSearchTypeChange,
            onQuickTagSelect = onQuickTagSelect
        )

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = AccentBlue)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "조선왕조실록 사료를 검색하는 중입니다...",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        fontFamily = FontFamily.Serif
                    )
                }
            }
        } else if (articles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.SearchOff,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = TextMuted
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "검색 조건에 해당되는 실록 기사가 없습니다.",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontFamily = FontFamily.Serif
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "검색어를 변경하거나 왕 및 연도 필터를 넓혀보세요.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                item {
                    Text(
                        text = "📜 총 ${articles.size}건의 실록 검색 결과가 검색되었습니다.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextSecondary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                items(articles, key = { it.articleId }) { article ->
                    ArticleCard(
                        article = article,
                        isBookmarked = bookmarkedIds.contains(article.articleId),
                        onArticleClick = onArticleClick,
                        onMapClick = onMapClick,
                        onBookmarkToggle = onBookmarkToggle,
                        onShareClick = onShareClick
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}
