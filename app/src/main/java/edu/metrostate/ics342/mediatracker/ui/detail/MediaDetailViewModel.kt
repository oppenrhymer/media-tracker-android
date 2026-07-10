package edu.metrostate.ics342.mediatracker.ui.detail

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.metrostate.ics342.mediatracker.data.LibraryResultsRepository
import edu.metrostate.ics342.mediatracker.data.MediaResultsRepository
import edu.metrostate.ics342.mediatracker.data.ReviewResultsRepository
import edu.metrostate.ics342.mediatracker.data.SessionRepository
import edu.metrostate.ics342.mediatracker.data.datastore.DefaultSessionRepository
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.model.Review
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MediaDetailViewModel( application: Application) : AndroidViewModel(application) {

    private val sessionRepository: SessionRepository = DefaultSessionRepository(application)

    private val mediaResultsRepository = MediaResultsRepository()

    private val reviewResultsRepository = ReviewResultsRepository()

    //TODO REMOVE. FOR TESTING ONLY
    private val libraryResultsRepository = LibraryResultsRepository()
    // TODO (Week 7): Accept mediaId, call GET /media/{id}, expose MediaDetail state.
    // Also call GET /library to load current status for this item.

    private var token: String? = ""
    fun getUserToken() {
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
        }
    }
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _mediaId = MutableStateFlow(-1)
    val mediaId: StateFlow<Int> = _mediaId.asStateFlow()

    private val _mediaNotFound = MutableStateFlow(false)
    val mediaNotFound = _mediaNotFound.asStateFlow()

    private val _currMedia = MutableStateFlow<MediaDetail>(MediaDetail(id = -1, mediaType = "blank", title="NOT FOUND"))
    val currMedia: StateFlow<MediaDetail> = _currMedia.asStateFlow()
    fun setMediaId(id: Int) { _mediaId.value = id }

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())

    val reviews = _reviews.asStateFlow()

    suspend fun getMediaDetail() {
        viewModelScope.launch {

            token = sessionRepository.getAccessToken()
            Log.d("MediaDetVM", "Accesstoken in getMediaDetail() : " + token)
            val result = mediaResultsRepository.getMediaDetail(mediaId.value, token)
            _mediaId.value = result.id
            if (_mediaId.value == -404) {
                _mediaNotFound.value = true
            } else {
                _reviews.value = reviewResultsRepository.getReviews(_mediaId.value, token)

                val result = libraryResultsRepository.checkLibrary(_mediaId.value, token)
                Log.d("MediaDetVM","checkLibary result: $result")
            }
            _currMedia.value = result
            _isLoading.value = false
        }
    }

}
