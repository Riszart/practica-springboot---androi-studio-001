package com.example.viewnmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.Cliente
import com.example.repository.ClienteRepository
import kotlinx.coroutines.launch

class ClienteViewModel : ViewModel() {
    private val repo = ClienteRepository()
    val clientes = mutableStateOf<List<Cliente>>(emptyList())

    init { cargarClientes() }

    fun cargarClientes() {
        viewModelScope.launch { clientes.value = repo.getClientes() }
    }

    fun eliminar(id: Long, context: Context) {
        viewModelScope.launch {
            repo.eliminarCliente(id)
            cargarClientes()
            Toast.makeText(context, "Cliente eliminado", Toast.LENGTH_SHORT).show()
        }
    }
    fun guardar(cliente: Cliente) {
        viewModelScope.launch {
            repo.guardarCliente(cliente)
            cargarClientes()
        }
    }

    fun actualizar(cliente: Cliente) {
        viewModelScope.launch {
            repo.actualizarCliente(cliente.id!!, cliente)
            cargarClientes()
        }
    }
}