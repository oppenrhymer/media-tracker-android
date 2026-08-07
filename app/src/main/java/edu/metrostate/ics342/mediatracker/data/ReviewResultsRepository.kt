package edu.metrostate.ics342.mediatracker.data

import android.util.Log
import edu.metrostate.ics342.mediatracker.data.model.PostReviewRequest
import edu.metrostate.ics342.mediatracker.data.model.Review
import edu.metrostate.ics342.mediatracker.data.model.UpdateReviewRequest
import edu.metrostate.ics342.mediatracker.data.network.ApiConstants
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class ReviewResultsRepository() {
    suspend fun getReviews(id: Int, accessToken: String?) : List<Review> {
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

        Log.d("ReviewRepository", "getReviews-->id: $id");
        val result = api.getReviews(
            id = id
        )
        if (result != null) {
            Log.d("ReviewRepository","getReviews result: $result")
            Log.d("ReviewRepository","getReviews result.body: " + result.body())
        }

        if (result.code() == 404) {
            return emptyList()
        }
        return result.body()!!
    }
    suspend fun postReview(id: Int, rating: Int, reviewText: String = "", shareToFeed: Boolean = true, accessToken: String?) : Int {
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
        val postReviewRequest = PostReviewRequest(
            mediaId = id,
            rating = rating,
            reviewText = reviewText,
            shareToFeed = shareToFeed
        )

        val result = api.postReview(
            postReviewRequest
        )
        Log.d("ReviewRepository", "postReview-->id: $id");
        Log.d("ReviewRepository", "as json" + Json.encodeToString(postReviewRequest))
        if (result != null) {
            Log.d("ReviewRepository","postReview result: $result")
            Log.d("ReviewRepository","postReview result.body: " + result.body())
        }

        if (result.code() == 409) {
            Log.d("ReviewRepository","User has already reviewed this")
        }
        return result.code()
    }

    suspend fun updateReview(id: Int, rating: Int, reviewText: String = "", accessToken: String?) : Int {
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
        val updateReviewRequest = UpdateReviewRequest(
            rating = rating,
            reviewText = reviewText
        )

        val result = api.updateReview(
                id,
                updateReviewRequest
        )
        Log.d("ReviewRepository", "updateReview-->id: $id");
        Log.d("ReviewRepository", "as json" + Json.encodeToString(updateReviewRequest))
        if (result != null) {
            Log.d("ReviewRepository","updateReview result: $result")
            Log.d("ReviewRepository","updateReview result.body: " + result.body())
        }

        if (result.code() == 404) {
            Log.d("ReviewRepository","Review not found")
        }
        return result.code()
    }

    suspend fun deleteReview(id: Int, accessToken: String?) : Unit {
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

        Log.d("ReviewRepository", "deleteReview-->id: $id");
        api.deleteReview(id)


        return
    }
}