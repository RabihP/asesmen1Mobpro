package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.network

import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Abnormality
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.supabase.Supabase_Keys
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

private const val BASE_URL = Supabase_Keys.API_URL

private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
private val retrofit = Retrofit.Builder().addConverterFactory(MoshiConverterFactory.create(moshi)).baseUrl(BASE_URL).build()


interface AbnoApiService {
    @GET("rest/v1/abnormality")
    suspend fun getAbno(
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization") token: String = "Bearer ${Supabase_Keys.API_KEY}"
    ): List<Abnormality>

    @GET("rest/v1/abnormality")
    suspend fun getAbnoId(
        @Query("id") id: String,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization") token: String = "Bearer ${Supabase_Keys.API_KEY}"
    ): List<Abnormality>

    @PATCH("rest/v1/abnormality")
    suspend fun updateAbno(
        @Query("id") id: String,
        @Body abnormality: Abnormality,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization") token: String = "Bearer ${Supabase_Keys.API_KEY}"
    )

    @POST("storage/v1/object/abno_profiles/{path}")
    @Multipart
    suspend fun uploadImage(
        @Path("path") fileName: String,
        @Part image: MultipartBody.Part,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization") token: String = "Bearer ${Supabase_Keys.API_KEY}"
    ): ResponseBody
    @POST("rest/v1/abnormality")
    suspend fun postAbno(
        @Body abnormality: Abnormality,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization")token: String = "Bearer ${Supabase_Keys.API_KEY}",
        @Header("Prefer") prefer: String = "return=representation"
    ): List<Abnormality>

    @DELETE("rest/v1/abnormality")
    suspend fun deleteAbno(
        @Query("id") id: String,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization")token: String = "Bearer ${Supabase_Keys.API_KEY}",
    )
    @DELETE("storage/v1/object/abno_profiles/{path}")
    suspend fun deleteImage(
        @Path("path") fileName: String,
        @Header("apikey") apiKey: String = Supabase_Keys.API_KEY,
        @Header("Authorization")token: String = "Bearer ${Supabase_Keys.API_KEY}"
    )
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