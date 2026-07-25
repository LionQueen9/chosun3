package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.SillokDataPresets
import com.example.data.SillokRepository
import com.example.data.local.SearchHistoryEntity
import com.example.model.SearchFilter
import com.example.model.SillokArticle
import com.example.model.SillokLocation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SillokViewModel(private val repository: SillokRepository) : ViewModel() {

    // --- Search Filter State ---
    private val _filterState = MutableStateFlow(SearchFilter(query = "훈민정음"))
    val filterState: StateFlow<SearchFilter> = _filterState.asStateFlow()

    // --- Search Results UI State ---
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _articles = MutableStateFlow<List<SillokArticle>>(emptyList())
    val articles: StateFlow<List<SillokArticle>> = _articles.asStateFlow()

    // --- Active Screen Tab ---
    // 0 = 검색 (Search), 1 = 지도 (Map), 2 = 히스토리 (History), 3 = 책갈피 (Bookmarks), 4 = 연표 (Timeline)
    private val _activeTab = MutableStateFlow(0)
    val activeTab: StateFlow<Int> = _activeTab.asStateFlow()

    // --- Modal States ---
    private val _selectedArticleForDetail = MutableStateFlow<SillokArticle?>(null)
    val selectedArticleForDetail: StateFlow<SillokArticle?> = _selectedArticleForDetail.asStateFlow()

    private val _selectedArticleForSns = MutableStateFlow<SillokArticle?>(null)
    val selectedArticleForSns: StateFlow<SillokArticle?> = _selectedArticleForSns.asStateFlow()

    private val _selectedMapLocation = MutableStateFlow<SillokLocation?>(null)
    val selectedMapLocation: StateFlow<SillokLocation?> = _selectedMapLocation.asStateFlow()

    // --- Room Flows ---
    val searchHistoryList: StateFlow<List<SearchHistoryEntity>> = repository.allSearchHistory.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val bookmarkList: StateFlow<List<SillokArticle>> = repository.allBookmarks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        // Execute initial default search on start ("훈민정음")
        executeSearch()
    }

    fun updateQuery(newQuery: String) {
        _filterState.value = _filterState.value.copy(query = newQuery)
    }

    fun updateKingFilter(kingName: String) {
        val kingObj = SillokDataPresets.JOSEON_KINGS.find { it.name == kingName }
        val newStartYear = kingObj?.startYear ?: _filterState.value.startYear
        val newEndYear = kingObj?.endYear ?: _filterState.value.endYear

        _filterState.value = _filterState.value.copy(
            selectedKing = kingName,
            startYear = if (kingName == "전체 왕") 1392 else newStartYear,
            endYear = if (kingName == "전체 왕") 1910 else newEndYear
        )
        executeSearch()
    }

    fun updateYearRange(start: Int, end: Int) {
        _filterState.value = _filterState.value.copy(
            startYear = start,
            endYear = end
        )
    }

    fun updateSearchType(type: String) {
        _filterState.value = _filterState.value.copy(searchType = type)
        executeSearch()
    }

    fun setActiveTab(tabIndex: Int) {
        _activeTab.value = tabIndex
    }

    fun executeSearch() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val results = repository.searchSillok(_filterState.value)
                _articles.value = results
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun executeQuickTagSearch(tagKeyword: String) {
        _filterState.value = _filterState.value.copy(
            query = tagKeyword,
            selectedKing = "전체 왕",
            startYear = 1392,
            endYear = 1910
        )
        _activeTab.value = 0
        executeSearch()
    }

    fun applyHistoryItem(history: SearchHistoryEntity) {
        _filterState.value = SearchFilter(
            query = history.query,
            selectedKing = history.selectedKing,
            startYear = history.startYear,
            endYear = history.endYear,
            searchType = history.searchType
        )
        _activeTab.value = 0
        executeSearch()
    }

    fun deleteHistoryItem(id: Long) {
        viewModelScope.launch {
            repository.deleteHistoryById(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    fun toggleBookmark(article: SillokArticle) {
        viewModelScope.launch {
            val isBookmarked = bookmarkList.value.any { it.articleId == article.articleId }
            if (isBookmarked) {
                repository.removeBookmark(article.articleId)
            } else {
                repository.saveBookmark(article)
            }
        }
    }

    fun openArticleDetail(article: SillokArticle) {
        _selectedArticleForDetail.value = article
    }

    fun closeArticleDetail() {
        _selectedArticleForDetail.value = null
    }

    fun openSnsShareDialog(article: SillokArticle) {
        _selectedArticleForSns.value = article
    }

    fun closeSnsShareDialog() {
        _selectedArticleForSns.value = null
    }

    fun openMapForLocation(location: SillokLocation) {
        _selectedMapLocation.value = location
        _activeTab.value = 1 // Switch to map tab
    }

    fun clearSelectedMapLocation() {
        _selectedMapLocation.value = null
    }
}

class SillokViewModelFactory(private val repository: SillokRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SillokViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SillokViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
