package com.example.tapam_002.apiservice

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

object RetrofitClient {
    
    /**
     * TODO: GANTI x.x DENGAN IP LAPTOP ANDA!
     * 
     * Cara mencari IP laptop:
     * - Windows: Buka CMD, ketik "ipconfig", lihat IPv4 Address
     * - Mac/Linux: Buka Terminal, ketik "ifconfig" atau "ip addr", lihat inet address
     * 
     * Contoh: http://192.168.1.100:3000/
     * 
     * PENTING:
     * - Pastikan laptop dan device Android terhubung ke WiFi yang SAMA
     * - Pastikan backend sudah running di port 3000
     * - Jangan gunakan "localhost" atau "127.0.0.1" (hanya untuk emulator)
     */
    private const val BASE_URL = "http://172.20.10.2:3000/"

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // BODY = detail lengkap
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS) // Timeout koneksi
        .readTimeout(30, TimeUnit.SECONDS)    // Timeout baca data
        .writeTimeout(30, TimeUnit.SECONDS)   // Timeout kirim data
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}

