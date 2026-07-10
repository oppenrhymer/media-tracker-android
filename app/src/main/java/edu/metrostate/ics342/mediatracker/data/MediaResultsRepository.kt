package edu.metrostate.ics342.mediatracker.data

import android.util.Log
import edu.metrostate.ics342.mediatracker.data.model.Media
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.model.MediaSearchRequest
import edu.metrostate.ics342.mediatracker.data.network.ApiConstants
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory


data class MediaPage(
    val items: List<Media>,
    val nextCursor: String?,
    val hasMore: Boolean
)
class MediaResultsRepository(
) {

    /*val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val originalRequest = chain.request()
            val newRequest = originalRequest.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
            chain.proceed(newRequest)
        }
        .build()
    private val api: ApiService = Retrofit.Builder()
        .baseUrl(ApiConstants.BASE_URL)
        .addConverterFactory(
            Json.asConverterFactory(
                contentType="application/json; charset=utf-8".toMediaType()))
        .build()
        .create(ApiService::class.java)*/


    suspend fun searchMedia(
        query: String,
        type: String?,
        after: String?,
        accessToken: String?
    ) : MediaPage{
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val originalRequest = chain.request()
                val newRequest = originalRequest.newBuilder()
                    .header("Authorization", "Bearer $accessToken")
                    .build()
                chain.proceed(newRequest)
            }
            .build()
        val api: ApiService = Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(
                Json.asConverterFactory(
                    contentType="application/json; charset=utf-8".toMediaType()))
            .build()
            .create(ApiService::class.java)

        Log.d("MediaRepository", "query: $query type: $type");
        val results = api.media(
            query = query.ifBlank {null},
            type = type?.ifBlank {null},
            after = after
        )

/*        val items      = response.body() ?: emptyList()
        val nextCursor = response.headers()["X-Next-Cursor"]
        val hasMore    = response.headers()["X-Has-More"] == "true"*/

        //val createUserResponse = api.createUser(createUserRequest)
        //Log.d("UserRepository", "createUserResponse: $createUserResponse");
        return MediaPage(results.body() ?: emptyList(), results.headers()["X-Next-Cursor"], results.headers()["X-Has-More"] == "true")
    }

    suspend fun getMediaDetail(id: Int, accessToken: String?) : MediaDetail {
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val originalRequest = chain.request()
                val newRequest = originalRequest.newBuilder()
                    .header("Authorization", "Bearer $accessToken")
                    .build()
                chain.proceed(newRequest)
            }
            .build()
        val api: ApiService = Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(
                Json.asConverterFactory(
                    contentType="application/json; charset=utf-8".toMediaType()))
            .build()
            .create(ApiService::class.java)

        Log.d("MediaRepository", "getMediaDetail-->id: $id");
        val result = api.mediaDetail(
            id = id
        )
        if (result != null) {
            Log.d("MediaRepository","getMediaDetail result: $result")
            Log.d("MediaRepository","getMediaDetail result.body: " + result.body())
        }

        if (result.code() == 404) {
            return MediaDetail(id = -404, title = "TITLE NOT FOUND", mediaType = "book")
        }
        return result.body()!!
    }



}
