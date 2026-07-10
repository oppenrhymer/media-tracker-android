package edu.metrostate.ics342.mediatracker.ui.search

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.metrostate.ics342.mediatracker.data.MediaResultsRepository
import edu.metrostate.ics342.mediatracker.data.SessionRepository
import edu.metrostate.ics342.mediatracker.data.datastore.DefaultSessionRepository
import edu.metrostate.ics342.mediatracker.data.fakeSearchResults
import edu.metrostate.ics342.mediatracker.data.model.Media
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchResultsViewModel(application: Application) : AndroidViewModel(application) {
    private val sessionRepository: SessionRepository = DefaultSessionRepository(application)
    private val mediaResultsRepository = MediaResultsRepository()

    //FOR TESTING, a BAD ID
    val badMedia = Media(id = 99999,  mediaType = "book",  title = "Dune",                                      author = "Frank Herbert",           publishedYear = 1965, averageRating = 4.8f, ratingCount = 1847, genres = listOf("Science Fiction", "Epic"))
    private var token: String? = ""
    fun getUserToken() {
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
        }
    }
    private val _results = MutableStateFlow<List<Media>>(emptyList())
    val results: StateFlow<List<Media>> = _results.asStateFlow()

    private val _selectedType = MutableStateFlow("")
    val selectedType: StateFlow<String> = _selectedType.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private var currentQuery = ""

    private var nextCursor: String? = null
    private var hasMore = true

    fun search(query: String) {
        currentQuery = query
        viewModelScope.launch {

            token = sessionRepository.getAccessToken()
            Log.d("SearchResultsVM", "Accesstoken in search() : " + token)
            val page = mediaResultsRepository.searchMedia(query, selectedType.value, null, token)

            _results.value = page.items

        }

        //applyFilter()
    }

    fun onTypeSelect(type: String) {
        _selectedType.value = type
        _results.value = emptyList()
        nextCursor = null
        hasMore = true
        loadNextPage()
        //applyFilter()
    }
    fun loadNextPage() {
        if (_isLoading.value || !hasMore) return
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val page = mediaResultsRepository.searchMedia(
                    query = currentQuery,
                    type  = _selectedType.value.ifBlank { null },
                    after = nextCursor,
                    token
                )
                _results.value += page.items
                nextCursor     = page.nextCursor
                hasMore        = page.hasMore
            } catch (e: Exception) {
                // network errors silently ignored
            } finally {
                _isLoading.value = false
            }
        }
    }

/*
    private fun applyFilter() {
        val type = _selectedType.value
        _results.value = fakeSearchResults
    }*/
}