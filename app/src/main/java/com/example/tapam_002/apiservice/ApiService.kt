package com.example.tapam_002.apiservice

import com.example.tapam_002.modeldata.*
import retrofit2.http.*

interface ApiService {
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginData>

    @GET("api/dashboard")
    suspend fun getDashboard(): ApiResponse<DashboardData>

    @GET("api/produk")
    suspend fun getAllProduk(): ApiResponse<List<Produk>>

    @GET("api/produk/{id}")
    suspend fun getProdukById(@Path("id") id: Int): ApiResponse<Produk>

    @POST("api/produk")
    suspend fun createProduk(@Body request: ProdukRequest): ApiResponse<Produk>

    @PUT("api/produk/{id}")
    suspend fun updateProduk(
        @Path("id") id: Int,
        @Body request: ProdukRequest
    ): ApiResponse<SimpleResponse>

    @DELETE("api/produk/{id}")
    suspend fun deleteProduk(@Path("id") id: Int): ApiResponse<SimpleResponse>

    @GET("api/pengirim")
    suspend fun getAllPengirim(): ApiResponse<List<Pengirim>>

    @GET("api/pengirim/{id}")
    suspend fun getPengirimById(@Path("id") id: Int): ApiResponse<Pengirim>

    @POST("api/pengirim")
    suspend fun createPengirim(@Body request: PengirimRequest): ApiResponse<Pengirim>

    @PUT("api/pengirim/{id}")
    suspend fun updatePengirim(
        @Path("id") id: Int,
        @Body request: PengirimRequest
    ): ApiResponse<SimpleResponse>

    @DELETE("api/pengirim/{id}")
    suspend fun deletePengirim(@Path("id") id: Int): ApiResponse<SimpleResponse>

    @GET("api/pengiriman")
    suspend fun getAllPengiriman(): ApiResponse<List<Pengiriman>>

    @GET("api/pengiriman/{id}")
    suspend fun getPengirimanById(@Path("id") id: Int): ApiResponse<Pengiriman>

    @POST("api/pengiriman")
    suspend fun createPengiriman(@Body request: PengirimanRequest): ApiResponse<SimpleResponse>

    @PUT("api/pengiriman/{id}")
    suspend fun updatePengiriman(
        @Path("id") id: Int,
        @Body request: PengirimanRequest
    ): ApiResponse<SimpleResponse>

    @DELETE("api/pengiriman/{id}")
    suspend fun deletePengiriman(@Path("id") id: Int): ApiResponse<SimpleResponse>
}
