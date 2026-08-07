package edu.metrostate.ics342.mediatracker.data

import edu.metrostate.ics342.mediatracker.data.model.AddFavoriteRequest
import edu.metrostate.ics342.mediatracker.data.model.CreateUserRequest
import edu.metrostate.ics342.mediatracker.data.model.CreateUserResponse
import edu.metrostate.ics342.mediatracker.data.model.Favorite
import edu.metrostate.ics342.mediatracker.data.model.LibraryItem
import edu.metrostate.ics342.mediatracker.data.model.Media
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.model.MediaSearchResponse
import edu.metrostate.ics342.mediatracker.data.model.PostReviewRequest

import edu.metrostate.ics342.mediatracker.data.model.PutIntoLibraryRequest
import edu.metrostate.ics342.mediatracker.data.model.PutIntoLibraryResponse
import edu.metrostate.ics342.mediatracker.data.model.PutLibraryRequest

import edu.metrostate.ics342.mediatracker.data.model.Review
import edu.metrostate.ics342.mediatracker.data.model.TokenRequest
import edu.metrostate.ics342.mediatracker.data.model.TokenResponse
import edu.metrostate.ics342.mediatracker.data.model.UpdateReviewRequest
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("users")
    suspend fun createUser(@Body request: CreateUserRequest): CreateUserResponse

    @POST("tokens")
    suspend fun login(@Body request: TokenRequest): TokenResponse


    /*@GET("media")
    suspend fun media() : List<Media>*/

    @GET("media")
    suspend fun media(
        @Query("query") query: String? = null,
        @Query("type") type: String? = null,
        @Query("limit") limit: Int = 20,
        @Query("after") after: String? = null
    ) : Response<List<Media>>

    @GET("media/{id}")
    suspend fun mediaDetail(@Path("id") id: Int = -1
    ) :Response<MediaDetail>

    @GET("library")
    suspend fun getLibraryItems(
        @Query("status") status: String = "want_to",
        @Query("limit") limit: Int = 20,
        @Query("after") after: String? = null
    ) : Response<List<LibraryItem>>
    @GET("library/{id}")
    suspend fun getLibrary(
        @Path("id") id: Int = -1
    ) : Response<LibraryItem>


    @POST("library")
    suspend fun putIntoLibrary(@Body request: PutIntoLibraryRequest) : Response<PutIntoLibraryResponse>

    @PUT("library/{mediaId}")
    suspend fun updateLibrary(
        @Path("mediaId") mediaId: Int = -1,
        @Body request: PutLibraryRequest
    ) : Response<LibraryItem>

    @DELETE("library/{mediaId}")
    suspend fun deleteFromLibrary(
        @Path("mediaId") mediaId: Int = -1
    ) : Unit

    @GET("reviews")
    suspend fun getReviews(
        @Query("mediaId") id: Int = -1
    ) : Response<List<Review>>
    @POST("favorites")
    suspend fun addToFavorites(@Body request: AddFavoriteRequest) : Response<Favorite>

    @GET("favorites/{id}")
    suspend fun checkFavorites(
        @Path("id") id: Int = -1
    ) : Response<Favorite>

    @POST("reviews")
    suspend fun postReview(
        @Body request: PostReviewRequest
    ) : Response<Review>

    @PUT("reviews/{id}")
    suspend fun updateReview(
        @Path ("id") id: Int = -1,
        @Body request: UpdateReviewRequest
    ) : Response<Review>

    @DELETE("reviews/{id}")
    suspend fun deleteReview(
        @Path("id") id: Int = -1
    ) : Unit
}