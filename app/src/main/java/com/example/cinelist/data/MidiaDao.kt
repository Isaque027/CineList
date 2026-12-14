package com.example.cinelist.data

import com.example.cinelist.model.Midia

class MidiaDao {

    private val midias = mutableListOf<Midia>()

    fun listar(): List<Midia> {
        return midias.toList()
    }

    fun inserir(midia: Midia) {
        midias.add(midia)
    }

    fun excluir(id: Int) {
        midias.removeAll { it.id == id }
    }
}