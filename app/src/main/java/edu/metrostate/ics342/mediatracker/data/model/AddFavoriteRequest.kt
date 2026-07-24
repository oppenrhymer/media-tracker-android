package edu.metrostate.ics342.mediatracker.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AddFavoriteRequest(
    val mediaId: Int

)