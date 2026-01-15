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
    private const val BASE_URL = "http://192.168.x.x:3000/"
    
    /**
     * Json configuration untuk Kotlinx Serialization
     * ignoreUnknownKeys = true untuk menangani field yang tidak didefinisikan di data class
     */
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }
    
    /**
     Logging Interceptor untuk debugging
     Menampilkan request/response di Logcat
     Set level ke NONE untuk production
     */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // BODY = detail lengkap
    }
    
    /**
     * OkHttp Client dengan interceptor dan timeout configuration
     */
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS) // Timeout koneksi
        .readTimeout(30, TimeUnit.SECONDS)    // Timeout baca data
        .writeTimeout(30, TimeUnit.SECONDS)   // Timeout kirim data
        .build()
    
    /**
     * Retrofit instance dengan lazy initialization
     * Hanya akan dibuat saat pertama kali digunakan
     */
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }
    
    /**
     * API Service instance
     * Lazy initialization untuk efisiensi memori
     */
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}

