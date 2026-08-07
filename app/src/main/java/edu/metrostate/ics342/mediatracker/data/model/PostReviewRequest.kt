package edu.metrostate.ics342.mediatracker.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PostReviewRequest(
    val mediaId: Int,
    val rating: Int,
    val reviewText: String,
    val shareToFeed: Boolean
)

@Serializable
data class UpdateReviewRequest(
    val rating: Int,
    val reviewText: String
)