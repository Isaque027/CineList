package com.example.cinelist.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cinelist.dao.MidiaDao
import com.example.cinelist.model.Midia
import com.example.cinelist.model.TipoMidia
import com.example.cinelist.ui.screens.CadastroScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CadastroViewModel : ViewModel() {

    private val dao = MidiaDao()

    private val _uiState = MutableStateFlow(CadastroScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun atualizarTitulo(novoTitulo: String) {
        _uiState.update {
            it.copy(titulo = novoTitulo)
        }
    }

    fun atualizarTipo(novoTipo: TipoMidia) {
        _uiState.update {
            it.copy(tipo = novoTipo)
        }
    }

    fun salvar() {
        val novoId = (dao.midias().value.maxOfOrNull { it.id } ?: 0) + 1

        val midia = Midia(
            id = novoId,
            titulo = _uiState.value.titulo.trim(),
            tipo = _uiState.value.tipo
        )

        dao.salvar(midia)
    }
}