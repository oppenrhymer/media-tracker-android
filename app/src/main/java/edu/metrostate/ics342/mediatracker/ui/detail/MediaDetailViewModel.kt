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
import kotlin.collections.forEachIndexed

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
    private var userId = ""
    private val _isInFavorites = MutableStateFlow(false)
    val isInFavorites: StateFlow<Boolean> = _isInFavorites.asStateFlow()

    private val _isInLibrary = MutableStateFlow(false)
    val isInLibrary: StateFlow<Boolean> = _isInLibrary.asStateFlow()
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _mediaId = MutableStateFlow(-1)
    val mediaId: StateFlow<Int> = _mediaId.asStateFlow()

    private val _hasReviewedIndex = MutableStateFlow(-1)
    val hasReviewedIndex: StateFlow<Int> = _hasReviewedIndex.asStateFlow()

    private val _mediaNotFound = MutableStateFlow(false)
    val mediaNotFound = _mediaNotFound.asStateFlow()

    private val _currMedia = MutableStateFlow<MediaDetail>(MediaDetail(id = -1, mediaType = "blank", title="NOT FOUND"))
    val currMedia: StateFlow<MediaDetail> = _currMedia.asStateFlow()
    fun setMediaId(id: Int) { _mediaId.value = id }

    fun getUserId() : String {return userId}


    private val _reviews = MutableStateFlow<List<Review>>(emptyList())

    val reviews = _reviews.asStateFlow()

    suspend fun getMediaDetail() {
        viewModelScope.launch {

            token = sessionRepository.getAccessToken()
            userId = sessionRepository.getUser()?.id ?: ""
            Log.d("MediaDetVM", "Accesstoken in getMediaDetail() : " + token)
            val result = mediaResultsRepository.getMediaDetail(mediaId.value, token)
            _mediaId.value = result.id
            if (_mediaId.value == -404) {
                _mediaNotFound.value = true
            } else {
                _reviews.value = reviewResultsRepository.getReviews(_mediaId.value, token)

                _reviews.value.forEachIndexed { index, review ->
                    if (review.userId == userId) {
                        _hasReviewedIndex.value = index
                    }

                }
                //val result = libraryResultsRepository.checkLibrary(_mediaId.value, token)
                //Log.d("MediaDetVM","checkLibary result: $result")
                checkLibrary()
                checkFavorites()
            }
            _currMedia.value = result
            _isLoading.value = false
        }
    }

    fun putIntoLibrary() : String {
        var returnStr = ""
        viewModelScope.launch {

            token = sessionRepository.getAccessToken()
            Log.d("MediaDetVM", "Accesstoken in putIntoLibrary() : " + token)
            val result = libraryResultsRepository.putIntoLibrary(mediaId.value, token)

            if (result == 409) {
                returnStr = "Item already in Library"
            } else if (result == 201) {
                _isInLibrary.value = true
                returnStr =  "Added to library"
            }


        }

        return returnStr
    }

    fun saveToFavorites() {
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
            Log.d("MediaDetVM", "Accesstoken in saveToFavorites() : " + token)
            val result = libraryResultsRepository.addToFavorites(mediaId.value, token)
            if (result == 201) {
                Log.d("MediaDetVM", "Saved to favorites!")
                _isInFavorites.value = true
            }

        }
    }
    fun checkLibrary() : Boolean {
        var inLibrary = false
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
            Log.d("MediaDetVM","Checking for library $mediaId")
            val result = libraryResultsRepository.checkLibrary(mediaId.value, token)
            if (result == 200) {
                Log.d("MediaDetVM","It was in library!")
                inLibrary = true
                _isInLibrary.value = true
            } else {
                Log.d("MediaDetVM","It wasn't in library!")
            }
        }
        _isInLibrary.value = inLibrary
        return inLibrary
    }
    fun checkFavorites() : Boolean {
        var inFavorites = false
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
            Log.d("MediaDetVM","Checking for favorite $mediaId")
            val result = libraryResultsRepository.checkFavorites(mediaId.value, token)
            if (result == true) {
                Log.d("MediaDetVM","It was in favorites!")
                inFavorites = true
                _isInFavorites.value = true
            } else {
                Log.d("MediaDetVM","It wasn't in favorites!")
            }
        }
        _isInFavorites.value = inFavorites
        return inFavorites
    }
    fun deleteReview(reviewId: Int) {
        val backup = _reviews.value.find { reviewId == it.id}
        _reviews.value = _reviews.value.filter {reviewId != it.id}
        Log.d("MediaDetVM","deleteReview called on $reviewId")
        viewModelScope.launch {
            token = sessionRepository.getAccessToken()
            try {
                reviewResultsRepository.deleteReview(reviewId, token)
            } catch (e: Exception) {
                Log.d("MediaDetVM","Exception: " + e)
                _reviews.value = _reviews.value + listOfNotNull(backup)

            }

        }
    }

}
