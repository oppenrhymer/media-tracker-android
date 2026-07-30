package edu.metrostate.ics342.mediatracker.data

import android.util.Log
import edu.metrostate.ics342.mediatracker.data.model.AddFavoriteRequest
import edu.metrostate.ics342.mediatracker.data.model.LibraryItem
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.model.PutIntoLibraryRequest
import edu.metrostate.ics342.mediatracker.data.model.PutLibraryRequest
import edu.metrostate.ics342.mediatracker.data.network.ApiConstants
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class LibraryResultsRepository() {
    suspend fun getLibraryItems(status: String, accessToken: String?) : List<LibraryItem> {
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

        Log.d("LibraryRepository", "getLibraryItems-->id: $status");
        val result = api.getLibraryItems(
            status = status
        )
        if (result != null) {
            Log.d("LibraryRepository","getLibraryItems result: $result")
            Log.d("LibraryRepository","getLibraryItems result.body: " + result.body())
        }

        if (result.code() == 404) {
            Log.d("LibraryRepository", "NOT IN LIBRARY")
        }
        return result.body()!!
    }
    suspend fun checkLibrary(id: Int, accessToken: String?) : Int {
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

        Log.d("LibraryRepository", "etLibrary-->id: $id");
        val result = api.getLibrary(
            id = id
        )
        if (result != null) {
            Log.d("LibraryRepository","etLibrary result: $result")
            Log.d("LibraryRepository","etLibrary result.body: " + result.body())
        }

        if (result.code() == 404) {
            Log.d("LibraryRepository", "NOT IN LIBRARY")
        }
        return result.code()
    }

    suspend fun putIntoLibrary(id: Int, accessToken: String?) : Int {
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

        Log.d("LibraryRepository", "etLibrary-->id: $id");
        val libraryRequest = PutIntoLibraryRequest(
            mediaId = id,
            status = "want_to"
        )
        Log.d("LibraryRepository", "as json" + Json.encodeToString(libraryRequest))
        val result = api.putIntoLibrary(libraryRequest)
        if (result != null) {
            Log.d("LibraryRepository","putIntoLibrary result: $result")
            Log.d("LibraryRepository","putIntoLibrary result.body: " + result.body())
        }

        return result.code()
    }

    suspend fun updateLibraryItem(mediaId: Int, status: String, accessToken: String?) : Int {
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

        Log.d("LibraryRepository", "etLibrary-->id: $mediaId");
        val putLibraryRequest = PutLibraryRequest(
            status = status
        )

        val result = api.updateLibrary(mediaId,putLibraryRequest)
        if (result != null) {
            Log.d("LibraryRepository","putIntoLibrary result: $result")
            Log.d("LibraryRepository","putIntoLibrary result.body: " + result.body())
        }

        return result.code()
    }

    suspend fun removeFromLibrary(id: Int, accessToken: String?) : Int {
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

        Log.d("LibraryRepository", "etLibrary-->id: $id");

        api.deleteFromLibrary(id)


        return 1
    }

    suspend fun addToFavorites(id: Int, accessToken: String?): Int {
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

        Log.d("LibraryRepository", "saveToFavorites-->id: $id");

        val favoriteRequest = AddFavoriteRequest(mediaId = id)
        val result = api.addToFavorites(favoriteRequest)
        if (result != null) {
            Log.d("LibraryRepository","addToFavorites result: $result")
            Log.d("LibraryRepository","addToFavorites result.body: " + result.body())
        }
        if (result.code() == 409) {
            Log.d("LibraryRepository","Already in favorites!")
        }
        return result.code()
    }

    suspend fun checkFavorites(id: Int, accessToken: String?): Boolean {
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

        Log.d("LibraryRepository", "checkFavorites-->id: $id");

        val result = api.checkFavorites(id)
        if (result != null) {
            Log.d("LibraryRepository","checkFavorites result: $result")
            Log.d("LibraryRepository","checkFavorites result.body: " + result.body())
        }
        if (result.code() == 200) {
            Log.d("LibraryRepository","Already in favorites!")
            return true
        } else {
            Log.d("LibraryRepository","Not in favorites!")
            return false
        }
    }
}