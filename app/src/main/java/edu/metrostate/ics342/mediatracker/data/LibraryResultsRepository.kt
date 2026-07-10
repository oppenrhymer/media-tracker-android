package edu.metrostate.ics342.mediatracker.data

import android.util.Log
import edu.metrostate.ics342.mediatracker.data.model.LibraryItem
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.network.ApiConstants
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class LibraryResultsRepository() {
    suspend fun checkLibrary(id: Int, accessToken: String?) : String {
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
            return "NOT IN LIBRARY"
        }
        return result.body()?.status.toString()
    }
}