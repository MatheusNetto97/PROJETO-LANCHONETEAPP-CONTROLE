package com.example.lanchoneteapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    var produto by remember { mutableStateOf("") }
    var preco by remember { mutableStateOf("") }
    var estoque by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Cadastro de Produto", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = produto,
            onValueChange = { produto = it },
            label = { Text("Produto") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = preco,
            onValueChange = { preco = it },
            label = { Text("Preço") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = estoque,
            onValueChange = { estoque = it },
            label = { Text("Estoque") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        Button(
            onClick = { /* salvar dados */ },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Salvar Produto")
        }
    }
}