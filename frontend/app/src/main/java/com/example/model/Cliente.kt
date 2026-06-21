package com.example.model

data class Cliente(
    val id: Long? = null,
    val nombres: String,
    val apellidos: String,
    val dni: String,
    val telefono: String,
    val correo: String
)