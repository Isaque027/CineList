package com.example.cinelist.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cinelist.dao.MidiaDao
import com.example.cinelist.model.Midia
import com.example.cinelist.ui.screens.HomeScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {

    private val dao = MidiaDao()

    private val _uiState = MutableStateFlow(
        HomeScreenUiState(
            midias = dao.midias().value
        )
    )

    val uiState = _uiState.asStateFlow()

    fun atualizarBusca(novaBusca: String) {
        _uiState.update {
            it.copy(busca = novaBusca)
        }
    }

    fun remover(midia: Midia) {
        dao.remover(midia)
        atualizarLista()
    }

    fun atualizarLista() {
        _uiState.update {
            it.copy(midias = dao.midias().value)
        }
    }
}