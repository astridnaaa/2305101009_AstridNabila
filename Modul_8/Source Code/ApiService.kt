package com.example.modul8webservice

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

data class ApiResponse(
    val message: String,
    val data: List<DataItem>? = null
)

data class DataItem(
    val id: Long,
    val name: String
)

data class PostRequest(
    val name: String
)

interface ApiService {

    @GET("api/data")
    fun getData(): Call<ApiResponse>

    @POST("api/data")
    fun sendData(
        @Body request: PostRequest
    ): Call<ApiResponse>
}