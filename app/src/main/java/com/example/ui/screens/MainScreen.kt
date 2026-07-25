package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.SillokViewModel
import com.example.ui.components.ArticleDetailModal
import com.example.ui.components.SillokBottomNavigationBar
import com.example.ui.components.SillokHeader
import com.example.ui.components.SnsShareDialog
import com.example.ui.theme.DarkBackground

@Composable
fun MainScreen(viewModel: SillokViewModel) {
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val filterState by viewModel.filterState.collectAsStateWithLifecycle()
    val articles by viewModel.articles.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val searchHistoryList by viewModel.searchHistoryList.collectAsStateWithLifecycle()
    val bookmarkList by viewModel.bookmarkList.collectAsStateWithLifecycle()

    val selectedArticleForDetail by viewModel.selectedArticleForDetail.collectAsStateWithLifecycle()
    val selectedArticleForSns by viewModel.selectedArticleForSns.collectAsStateWithLifecycle()
    val selectedMapLocation by viewModel.selectedMapLocation.collectAsStateWithLifecycle()

    val bookmarkedIds = bookmarkList.map { it.articleId }.toSet()

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            SillokHeader(
                bookmarkCount = bookmarkList.size,
                historyCount = searchHistoryList.size,
                onBookmarkClick = { viewModel.setActiveTab(3) },
                onHistoryClick = { viewModel.setActiveTab(2) }
            )
        },
        bottomBar = {
            SillokBottomNavigationBar(
                currentTab = activeTab,
                historyCount = searchHistoryList.size,
                bookmarkCount = bookmarkList.size,
                onTabSelected = { viewModel.setActiveTab(it) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (activeTab) {
                0 -> SearchScreen(
                    filterState = filterState,
                    articles = articles,
                    bookmarkedIds = bookmarkedIds,
                    isLoading = isLoading,
                    onQueryChange = { viewModel.updateQuery(it) },
                    onSearchExecute = { viewModel.executeSearch() },
                    onKingSelect = { viewModel.updateKingFilter(it) },
                    onYearRangeChange = { start, end -> viewModel.updateYearRange(start, end) },
                    onSearchTypeChange = { viewModel.updateSearchType(it) },
                    onQuickTagSelect = { viewModel.executeQuickTagSearch(it) },
                    onArticleClick = { viewModel.openArticleDetail(it) },
                    onMapClick = { viewModel.openMapForLocation(it) },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) },
                    onShareClick = { viewModel.openSnsShareDialog(it) }
                )

                1 -> MapScreen(
                    initialLocation = selectedMapLocation,
                    onOpenInGoogleMaps = { /* Handled inside component */ }
                )

                2 -> HistoryScreen(
                    historyList = searchHistoryList,
                    onHistoryItemClick = { viewModel.applyHistoryItem(it) },
                    onDeleteItem = { viewModel.deleteHistoryItem(it) },
                    onClearAll = { viewModel.clearAllHistory() }
                )

                3 -> BookmarksScreen(
                    bookmarks = bookmarkList,
                    onArticleClick = { viewModel.openArticleDetail(it) },
                    onMapClick = { viewModel.openMapForLocation(it) },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) },
                    onShareClick = { viewModel.openSnsShareDialog(it) }
                )

                4 -> KingsTimelineScreen(
                    onKingSelectForSearch = { kingName ->
                        viewModel.updateKingFilter(kingName)
                        viewModel.setActiveTab(0)
                    },
                    onTimelineEventClick = { preset ->
                        viewModel.executeQuickTagSearch(preset.queryKeyword)
                        viewModel.setActiveTab(0)
                    }
                )
            }
        }
    }

    // --- Modal Dialogs ---

    // 1. Article Full Text Detail Modal
    selectedArticleForDetail?.let { article ->
        ArticleDetailModal(
            article = article,
            isBookmarked = bookmarkedIds.contains(article.articleId),
            onDismiss = { viewModel.closeArticleDetail() },
            onBookmarkToggle = { viewModel.toggleBookmark(it) },
            onShareClick = {
                viewModel.closeArticleDetail()
                viewModel.openSnsShareDialog(it)
            },
            onOpenMapLocation = { location ->
                viewModel.closeArticleDetail()
                viewModel.openMapForLocation(location)
            }
        )
    }

    // 2. SNS Share Selection Modal (KakaoTalk, Facebook, Instagram, General Share)
    selectedArticleForSns?.let { article ->
        SnsShareDialog(
            article = article,
            onDismiss = { viewModel.closeSnsShareDialog() }
        )
    }
}
