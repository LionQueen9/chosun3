package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.SillokArticle
import com.example.model.SillokLocation
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleDetailModal(
    article: SillokArticle,
    isBookmarked: Boolean = false,
    onDismiss: () -> Unit,
    onBookmarkToggle: (SillokArticle) -> Unit,
    onShareClick: (SillokArticle) -> Unit,
    onOpenMapLocation: (SillokLocation) -> Unit
) {
    val context = LocalContext.current
    var selectedTextTab by remember { mutableStateOf(0) } // 0 = 국역 (Korean), 1 = 원문 (Hanja)
    val scrollState = rememberScrollState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = DarkSurface,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState)
        ) {
            // --- Top Bar: Dismiss, Bookmark, Share ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .background(AccentBlue, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = article.king,
                            color = OnAccentBlue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "서기 ${article.gregorianYear}년 (${article.kingReignYear})",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Row {
                    IconButton(onClick = { onBookmarkToggle(article) }) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "책갈피",
                            tint = if (isBookmarked) JoseonGold else TextMuted
                        )
                    }

                    IconButton(onClick = { onShareClick(article) }) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "공유",
                            tint = AccentBlue
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "닫기", tint = TextPrimary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Title ---
            Text(
                text = article.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                fontFamily = FontFamily.Serif,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- Korean / Hanja Tab Selector ---
            TabRow(
                selectedTabIndex = selectedTextTab,
                containerColor = DarkBackground,
                contentColor = AccentBlue
            ) {
                Tab(
                    selected = selectedTextTab == 0,
                    onClick = { selectedTextTab = 0 },
                    text = { Text("국역 (한글 번역)", fontWeight = FontWeight.Bold, color = if (selectedTextTab == 0) AccentBlue else TextSecondary) }
                )
                Tab(
                    selected = selectedTextTab == 1,
                    onClick = { selectedTextTab = 1 },
                    text = { Text("원문 (漢文)", fontWeight = FontWeight.Bold, color = if (selectedTextTab == 1) AccentBlue else TextSecondary) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- Text Content Area ---
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = DarkBackground,
                border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder)
            ) {
                Box(modifier = Modifier.padding(14.dp)) {
                    val displayText = if (selectedTextTab == 0) {
                        article.fullText.ifBlank { article.excerpt }
                    } else {
                        article.originalHanjaText.ifBlank { "본 기사의 원문(漢文) 데이터는 조선왕조실록 공식 웹사이트에서 조회하실 수 있습니다." }
                    }

                    Text(
                        text = displayText,
                        fontSize = 14.sp,
                        color = TextPrimary,
                        fontFamily = FontFamily.Serif,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- Related Locations Component ---
            if (article.locations.isNotEmpty()) {
                Text(
                    text = "📍 사건 관련 구글맵 장소",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    fontFamily = FontFamily.Serif
                )

                Spacer(modifier = Modifier.height(8.dp))

                article.locations.forEach { location ->
                    MapViewComponent(
                        location = location,
                        onOpenInGoogleMaps = { onOpenMapLocation(it) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- Official Web Link Button ---
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(article.url))
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentBlue, contentColor = OnAccentBlue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.OpenInNew,
                    contentDescription = "공식 사이트",
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "조선왕조실록 공식 사이트에서 원문 보기",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
