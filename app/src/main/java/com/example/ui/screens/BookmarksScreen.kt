package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.SillokArticle
import com.example.model.SillokLocation
import com.example.ui.components.ArticleCard
import com.example.ui.theme.*

@Composable
fun BookmarksScreen(
    bookmarks: List<SillokArticle>,
    onArticleClick: (SillokArticle) -> Unit,
    onMapClick: (SillokLocation) -> Unit,
    onBookmarkToggle: (SillokArticle) -> Unit,
    onShareClick: (SillokArticle) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Header Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkSurfaceVariant)
                .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Book,
                    contentDescription = null,
                    tint = AccentBlue,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "보관된 조선왕조실록 책갈피 🔖",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontFamily = FontFamily.Serif
                    )
                    Text(
                        text = "나중에 다시 읽어보고 싶은 실록 기사를 확인해보세요.",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }
        }

        if (bookmarks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Bookmark,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = JoseonGold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "책갈피에 보관된 기사가 없습니다.",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontFamily = FontFamily.Serif
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "실록 검색 결과에서 북마크 아이콘을 눌러 책갈피에 저장할 수 있습니다.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 24.dp)
            ) {
                item {
                    Text(
                        text = "🔖 총 ${bookmarks.size}건의 기사가 책갈피에 보관되어 있습니다.",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }

                items(bookmarks, key = { it.articleId }) { article ->
                    ArticleCard(
                        article = article,
                        isBookmarked = true,
                        onArticleClick = onArticleClick,
                        onMapClick = onMapClick,
                        onBookmarkToggle = onBookmarkToggle,
                        onShareClick = onShareClick
                    )
                }
            }
        }
    }
}
