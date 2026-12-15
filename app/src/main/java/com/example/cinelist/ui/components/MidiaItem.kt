package com.example.cinelist.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinelist.model.Midia
import com.example.cinelist.model.TipoMidia

@Composable
fun MidiaItem(
    midia: Midia,
    onRemoverClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(text = midia.titulo)

                Text(
                    text = if (midia.tipo == TipoMidia.FILME) {
                        "Filme"
                    } else {
                        "Série"
                    }
                )
            }

            TextButton(onClick = onRemoverClick) {
                Text("Excluir")
            }
        }
    }
}