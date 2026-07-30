package edu.metrostate.ics342.mediatracker.ui.library

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.metrostate.ics342.mediatracker.data.FakeMediaRepository
import edu.metrostate.ics342.mediatracker.data.LibraryResultsRepository
import edu.metrostate.ics342.mediatracker.data.SessionRepository
import edu.metrostate.ics342.mediatracker.data.datastore.DefaultSessionRepository
import edu.metrostate.ics342.mediatracker.data.model.LibraryItem
import edu.metrostate.ics342.mediatracker.data.model.LibraryStatus
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LibraryViewModel( application: Application) : AndroidViewModel(application) {

    private val sessionRepository: SessionRepository = DefaultSessionRepository(application)

    private val libraryResultsRepository = LibraryResultsRepository()
    private val _libraryItems = MutableStateFlow<List<LibraryItem>>(emptyList())
    val libraryItems: StateFlow<List<LibraryItem>> = _libraryItems.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _filterState = MutableStateFlow(LibraryStatus.WANT_TO);
    val filterState: StateFlow<LibraryStatus> = _filterState.asStateFlow()

    init {
        loadLibrary("want_to")
    }

    fun loadLibrary(status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _libraryItems.value = libraryResultsRepository.getLibraryItems(status,sessionRepository.getAccessToken())
            Log.d("LibraryViewMod","Number of library items found " + _libraryItems.value.size)
            _isLoading.value = false
        }
    }

    fun removeItem(mediaId: Int) {
        val backup = _libraryItems.value.find { it.mediaId == mediaId}
        _libraryItems.value = _libraryItems.value.filter { it.mediaId != mediaId }
        viewModelScope.launch {
            try {
                libraryResultsRepository.removeFromLibrary(mediaId, sessionRepository.getAccessToken())
            } catch (e: Exception) {
                Log.d("LibraryViewMod","Exception: " + e)
                _libraryItems.value = _libraryItems.value + listOfNotNull(backup) // roll back on failure
            }
        }
    }
//updateLibraryItem
    fun updateStatus(mediaId: Int, newStatus: LibraryStatus) {
        _libraryItems.value = _libraryItems.value.map { item ->
            if (item.mediaId == mediaId) item.copy(status = newStatus) else item
        }
    viewModelScope.launch {
        libraryResultsRepository.updateLibraryItem(mediaId, newStatus.toApiString(), sessionRepository.getAccessToken())
    }
    }

    fun updateFilter(status: LibraryStatus) {
        _filterState.value = status;
        loadLibrary(status.toApiString())
    }
}
