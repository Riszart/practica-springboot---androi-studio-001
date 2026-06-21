package com.example.network
object RetrofitClient {
    private const val BASE_URL = "http://192.168.0.117:8080/" // IP local del emulador
    val instance: ClienteApi by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(ClienteApi::class.java)
    }
}