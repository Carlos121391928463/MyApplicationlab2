package com.example.myapplicationlab2

// Clase para almacenar la información de cada registro
class Estudiante(var nombreCompleto: String, var anios: String, var area: String) {

    // Esto asegura que la lista solo muestre el nombre del estudiante
    override fun toString(): String {
        return nombreCompleto
    }
}