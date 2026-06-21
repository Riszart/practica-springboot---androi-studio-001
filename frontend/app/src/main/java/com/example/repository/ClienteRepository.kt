package com.example.repository

import com.example.model.Cliente
import com.example.network.RetrofitClient

class ClienteRepository {
    private val api = RetrofitClient.instance
    suspend fun getClientes() = api.listar()
    suspend fun eliminarCliente(id: Long) = api.eliminar(id)
    suspend fun guardarCliente(cliente: Cliente) = api.guardar(cliente)
    suspend fun actualizarCliente(id: Long, cliente: Cliente) = api.actualizar(id,cliente)

}