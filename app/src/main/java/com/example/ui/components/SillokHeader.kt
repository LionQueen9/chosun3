package com.example.ui.components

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun SillokHeader(
    title: String = "조선왕조실록",
    subtitle: String = "朝鮮王朝實錄 • 키워드 및 지도 검색",
    bookmarkCount: Int = 0,
    historyCount: Int = 0,
    onBookmarkClick: () -> Unit = {},
    onHistoryClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2F3033),
                        Color(0xFF1A1C1E)
                    )
                )
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Royal Seal Stamp Icon Container
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(AccentBlue)
                            .border(2.dp, JoseonGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "實",
                            color = OnAccentBlue,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            fontFamily = FontFamily.Serif
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = title,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Serif
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(AccentBlue)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "국역/원문",
                                    color = OnAccentBlue,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                        Text(
                            text = subtitle,
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif
                        )
                    }
                }

                Row {
                    IconButton(onClick = onHistoryClick) {
                        BadgedBox(
                            badge = {
                                if (historyCount > 0) {
                                    Badge(containerColor = AccentBlue, contentColor = OnAccentBlue) {
                                        Text(text = historyCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "검색 히스토리",
                                tint = AccentBlue
                            )
                        }
                    }

                    IconButton(onClick = onBookmarkClick) {
                        BadgedBox(
                            badge = {
                                if (bookmarkCount > 0) {
                                    Badge(containerColor = JoseonGold, contentColor = DarkBackground) {
                                        Text(text = bookmarkCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Book,
                                contentDescription = "책갈피",
                                tint = AccentBlue
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Decorative Traditional Gold Trim Border
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                JoseonGold,
                                Color.White,
                                JoseonGold,
                                Color.Transparent
                            )
                        )
                    )
            )
        }
    }
}

@Composable
fun SillokBottomNavigationBar(
    currentTab: Int,
    historyCount: Int = 0,
    bookmarkCount: Int = 0,
    onTabSelected: (Int) -> Unit
) {
    NavigationBar(
        containerColor = Color(0xFF1A1C1E),
        tonalElevation = 8.dp
    ) {
        val navColors = NavigationBarItemDefaults.colors(
            selectedIconColor = AccentBlue,
            selectedTextColor = AccentBlue,
            unselectedIconColor = TextMuted,
            unselectedTextColor = TextMuted,
            indicatorColor = DarkSurfaceVariant
        )

        NavigationBarItem(
            selected = currentTab == 0,
            onClick = { onTabSelected(0) },
            icon = { Icon(Icons.Default.Search, contentDescription = "실록 검색") },
            label = { Text("실록 검색", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = navColors
        )

        NavigationBarItem(
            selected = currentTab == 1,
            onClick = { onTabSelected(1) },
            icon = { Icon(Icons.Default.Map, contentDescription = "사건 지도") },
            label = { Text("사건 지도", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = navColors
        )

        NavigationBarItem(
            selected = currentTab == 2,
            onClick = { onTabSelected(2) },
            icon = {
                BadgedBox(badge = {
                    if (historyCount > 0) {
                        Badge(containerColor = AccentBlue, contentColor = OnAccentBlue) { Text("$historyCount") }
                    }
                }) {
                    Icon(Icons.Default.History, contentDescription = "검색 히스토리")
                }
            },
            label = { Text("검색 히스토리", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = navColors
        )

        NavigationBarItem(
            selected = currentTab == 3,
            onClick = { onTabSelected(3) },
            icon = {
                BadgedBox(badge = {
                    if (bookmarkCount > 0) {
                        Badge(containerColor = JoseonGold, contentColor = DarkBackground) { Text("$bookmarkCount") }
                    }
                }) {
                    Icon(Icons.Default.Book, contentDescription = "책갈피")
                }
            },
            label = { Text("책갈피", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = navColors
        )

        NavigationBarItem(
            selected = currentTab == 4,
            onClick = { onTabSelected(4) },
            icon = { Icon(Icons.Default.Timeline, contentDescription = "왕대 연표") },
            label = { Text("왕대 연표", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            colors = navColors
        )
    }
}
