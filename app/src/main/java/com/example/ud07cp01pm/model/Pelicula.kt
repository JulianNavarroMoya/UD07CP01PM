package com.example.ud07cp01pm.model

data class Pelicula(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val imagen: Int,
    val duracion: Int,
    val anio: Int,
    val nacionalidad: String
) : java.io.Serializable