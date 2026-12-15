package com.example.cinelist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinelist.model.TipoMidia
import com.example.cinelist.viewmodel.CadastroViewModel

data class CadastroScreenUiState(
    val titulo: String = "",
    val tipo: TipoMidia = TipoMidia.FILME
)

@Composable
fun CadastroScreen(
    modifier: Modifier = Modifier,
    viewModel: CadastroViewModel,
    onSalvarConcluido: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    CadastroScreen(
        modifier = modifier,
        state = state,
        onTituloChange = {
            viewModel.atualizarTitulo(it)
        },
        onTipoChange = {
            viewModel.atualizarTipo(it)
        },
        onSalvarClick = {
            viewModel.salvar()
            onSalvarConcluido()
        }
    )
}

@Composable
fun CadastroScreen(
    modifier: Modifier = Modifier,
    state: CadastroScreenUiState = CadastroScreenUiState(),
    onTituloChange: (String) -> Unit = {},
    onTipoChange: (TipoMidia) -> Unit = {},
    onSalvarClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Cadastrar mídia")

        OutlinedTextField(
            value = state.titulo,
            onValueChange = onTituloChange,
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Tipo de mídia")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    onTipoChange(TipoMidia.FILME)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Filme")
            }

            Button(
                onClick = {
                    onTipoChange(TipoMidia.SERIE)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Série")
            }
        }

        Button(
            onClick = onSalvarClick,
            modifier = Modifier.fillMaxWidth(),
            enabled = state.titulo.isNotBlank()
        ) {
            Text("Salvar")
        }
    }
}