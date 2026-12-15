package com.example.practicaunidad4_2.models

data class Persona(
    var id: String = "",
    var nombre: String = "",
    var apellidos: String = "",
    var correo: String = ""
) {
    override fun toString(): String {
        return nombre
    }
}