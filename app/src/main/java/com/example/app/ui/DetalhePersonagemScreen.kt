package com.example.app.ui


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.app.model.Personagem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalhePersonagemScreen(personagem: Personagem, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(personagem.nome) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(paddingValues)
        ) {
            Text("Nome: ${personagem.nome}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(6.dp))
            Text("Espécie: ${personagem.especie}", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(6.dp))
            Text("Classe: ${personagem.classe}", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(6.dp))
            Text("Level: ${personagem.nivel}", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(6.dp))
        }
    }
}