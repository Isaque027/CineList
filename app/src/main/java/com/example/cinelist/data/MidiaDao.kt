package com.example.cinelist.dao

import com.example.cinelist.model.Midia
import com.example.cinelist.sampledata.sampleMidias
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MidiaDao {

    companion object {
        private val _midias = MutableStateFlow<List<Midia>>(sampleMidias)
    }

    fun midias(): StateFlow<List<Midia>> = _midias.asStateFlow()

    fun salvar(midia: Midia) {
        _midias.update { listaAtual ->
            listaAtual + midia
        }
    }

    fun remover(midia: Midia) {
        _midias.update { listaAtual ->
            listaAtual - midia
        }
    }
}