package com.example.cinelist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.cinelist.ui.screens.CadastroScreen
import com.example.cinelist.ui.theme.CineListTheme
import com.example.cinelist.viewmodel.CadastroViewModel

class CadastroActivity : ComponentActivity() {

    private val viewModel by viewModels<CadastroViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CineListTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    CadastroScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel,
                        onSalvarConcluido = {
                            finish()
                        }
                    )
                }
            }
        }
    }
}