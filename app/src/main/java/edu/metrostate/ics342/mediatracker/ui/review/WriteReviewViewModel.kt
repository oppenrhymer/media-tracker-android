package edu.metrostate.ics342.mediatracker.ui.review

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

class WriteReviewViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionRepository: SessionRepository = DefaultSessionRepository(application)

    private val mediaResultsRepository = MediaResultsRepository()

    private val reviewResultsRepository = ReviewResultsRepository()
    private val _mediaId = MutableStateFlow(-1)
    val mediaId: StateFlow<Int> = _mediaId.asStateFlow()

    private val _reviewText = MutableStateFlow("")
    val reviewText: StateFlow<String> = _reviewText.asStateFlow()

    private val _shareFeed = MutableStateFlow(true)
    val shareFeed: StateFlow<Boolean> = _shareFeed.asStateFlow()

    // TODO (Week 8): Add rating StateFlow, reviewText StateFlow, shareToFeed StateFlow.
    // Wire to POST /reviews on submit.
    private val _rating = MutableStateFlow(0)
    val rating: StateFlow<Int> = _rating.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _currMedia = MutableStateFlow<MediaDetail>(MediaDetail(id = -1, mediaType = "blank", title="NOT FOUND"))
    val currMedia: StateFlow<MediaDetail> = _currMedia.asStateFlow()
    private val _review = MutableStateFlow<Review>(Review(id = 0, userId = "", mediaId = -1, rating = 0, createdAt = ""))

    val review = _review.asStateFlow()
    private var token: String? = ""
    fun setMediaId(id: Int) { _mediaId.value = id }

    fun onRatingChange(value: Int) { _rating.value = value }

    suspend fun getMediaDetail() {
        token = sessionRepository.getAccessToken()
        viewModelScope.launch {
            _currMedia.value = mediaResultsRepository.getMediaDetail(mediaId.value, token)
            token = sessionRepository.getAccessToken()
            val result = reviewResultsRepository.getReviews(_mediaId.value, token)
            if (result.size > 0) {
                Log.d("WriteReviewVM","Review found!")
                _review.value = result.get(0)
                _rating.value = _review.value.rating
                _reviewText.value = _review.value.reviewText.toString()

            } else {
                Log.d("WriteReviewVM","Review not found!")
            }

            _isLoading.value = false
        }
    }
    fun postReview(reviewTxt: String, shareToFeed: Boolean) {

        viewModelScope.launch {
            reviewResultsRepository.postReview(id = _currMedia.value.id,rating = _rating.value, reviewText = reviewTxt, shareToFeed = shareToFeed, accessToken = token)

        }
    }
}
