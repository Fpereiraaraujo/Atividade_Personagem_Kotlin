package com.example.app.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.app.model.Personagem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPersonagensScreen(personagens: List<Personagem>, onPersonagemClick: (Int) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lista de Personagens") })
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            itemsIndexed(personagens) { index, p ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPersonagemClick(index) }
                        .padding(16.dp)
                ) {
                    Text(
                        text = p.nome,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Espécie: ${p.especie}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}