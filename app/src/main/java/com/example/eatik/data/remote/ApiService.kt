package com.example.eatik.data.remote

import com.example.eatik.data.model.MenuResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

interface ApiService {

    @GET("menu")
    suspend fun getAllMenu(): Response<List<MenuResponse>>

    @Multipart
    @POST("menu")
    suspend fun createMenu(
        @Part nama: MultipartBody.Part,
        @Part harga: MultipartBody.Part,
        @Part deskripsi: MultipartBody.Part,
        @Part kategori: MultipartBody.Part,
        @Part status: MultipartBody.Part,
        @Part foto: MultipartBody.Part
    ): Response<MenuResponse>

    @DELETE("menu/{id}")
    suspend fun deleteMenu(@Path("id") id: Int): Response<Unit>
}