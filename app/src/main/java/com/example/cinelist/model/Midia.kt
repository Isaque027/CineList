package com.example.cinelist.model

enum class TipoMidia {
    FILME,
    SERIE
}

data class Midia(
    val id: Int,
    val titulo: String,
    val tipo: TipoMidia,
    val favorito: Boolean = false
)