package com.example.cinelist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinelist.model.Midia
import com.example.cinelist.ui.components.MidiaItem
import com.example.cinelist.viewmodel.HomeViewModel

data class HomeScreenUiState(
    val midias: List<Midia> = emptyList(),
    val busca: String = ""
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel,
    onCadastrarClick: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    HomeScreen(
        modifier = modifier,
        state = state,
        onBuscaChange = {
            viewModel.atualizarBusca(it)
        },
        onRemoverClick = {
            viewModel.remover(it)
        },
        onCadastrarClick = onCadastrarClick
    )
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeScreenUiState = HomeScreenUiState(),
    onBuscaChange: (String) -> Unit = {},
    onRemoverClick: (Midia) -> Unit = {},
    onCadastrarClick: () -> Unit = {}
) {
    val midiasFiltradas = state.midias.filter {
        it.titulo.contains(state.busca, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "CineList")

        OutlinedTextField(
            value = state.busca,
            onValueChange = onBuscaChange,
            label = { Text("Pesquisar filme ou série") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onCadastrarClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cadastrar mídia")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(midiasFiltradas) { midia ->
                MidiaItem(
                    midia = midia,
                    onRemoverClick = {
                        onRemoverClick(midia)
                    }
                )
            }
        }
    }
}