package com.example.network

import com.example.model.Cliente
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ClienteApi {
    @GET("api/clientes")
    suspend fun listar(): List<Cliente>

    @POST("api/clientes")
    suspend fun guardar(@Body cliente: Cliente): Cliente

    @PUT("api/clientes/{id}")
    suspend fun actualizar(@Path("id") id: Long, @Body cliente: Cliente): Response<Unit>

    @DELETE("api/clientes/{id}")
    suspend fun eliminar(@Path("id") id: Long): Response<Unit>
}