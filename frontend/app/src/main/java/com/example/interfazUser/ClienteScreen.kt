package com.example.interfazUser

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.Cliente
import com.example.viewnmodel.ClienteViewModel
import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon

@Composable
fun ClienteScreen(viewModel: ClienteViewModel = viewModel()) {
    val context = LocalContext.current
    val listaClientes by viewModel.clientes // Asegúrate de importar androidx.compose.runtime.getValue

    // Estados para el formulario
    var id by remember { mutableStateOf("") }
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }



    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Formulario
        OutlinedTextField(value = nombres, onValueChange = { nombres = it }, label = { Text("Nombres") })
        OutlinedTextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") })
        OutlinedTextField(value = dni, onValueChange = { dni = it }, label = { Text("DNI") })
        OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") })
        OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo") })

        Button(onClick = {
            val nuevoCliente = Cliente(
                id = if (id.isEmpty()) null else id.toLong(),
                nombres = nombres, apellidos = apellidos, dni = dni, telefono = telefono, correo = correo
            )

            // Lógica de Guardar/Actualizar (ajusta según tu ViewModel)
            if (id.isEmpty()) {
                viewModel.guardar(nuevoCliente)
                Toast.makeText(context, "Cliente guardado", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.actualizar(nuevoCliente)
                Toast.makeText(context, "Cliente actualizado", Toast.LENGTH_SHORT).show()
            }

            // Limpiar campos
            id = ""; nombres = ""; apellidos = ""; dni = ""; telefono = ""; correo = ""
        }) {
            Text(if (id.isEmpty()) "Guardar" else "Actualizar")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Lista
        LazyColumn {
            items(listaClientes) { cliente ->
                Card(modifier = Modifier.fillMaxWidth().padding(5.dp)) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text("${cliente.nombres} ${cliente.apellidos}")
                        Text("DNI: ${cliente.dni}")
                        Row {
                            IconButton(onClick = {
                                // Cargar datos en el formulario
                                id = cliente.id.toString()
                                nombres = cliente.nombres
                                apellidos = cliente.apellidos
                                dni = cliente.dni
                                telefono = cliente.telefono
                                correo = cliente.correo
                            }) { Icon(Icons.Default.Edit, contentDescription = "Editar") }

                            IconButton(onClick = {
                                viewModel.eliminar(cliente.id!!, context)
                            }) { Icon(Icons.Default.Delete, contentDescription = "Eliminar") }
                        }
                    }
                }
            }
        }
    }
}