package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.network

import androidx.compose.ui.input.key.Key
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Abnormality
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.supabase.Supabase_Keys
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header

private const val BASE_URL = Supabase_Keys.API_URL

private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
private val retrofit = Retrofit.Builder().addConverterFactory(MoshiConverterFactory.create(moshi)).baseUrl(BASE_URL).build()


interface AbnoApiService {
    @GET("abnormality")
    suspend fun getAbno(
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization") token: String = "Bearer ${Supabase_Keys.API_KEY}"
    ): List<Abnormality>


}

object AbnoApi {
    val service: AbnoApiService by lazy {
        retrofit.create(AbnoApiService::class.java)
    }

    fun getAbnoUrl(image_url: String): String {
        val projectId = "tdgevulkfhhhvnfzyxzu"
        val bucketName = "abno_profiles"

        return "https://$projectId.supabase.co/storage/v1/object/public/$bucketName/$image_url.png"
    }
}

enum class ApiStatus { LOADING, SUCCESS, FAILED }