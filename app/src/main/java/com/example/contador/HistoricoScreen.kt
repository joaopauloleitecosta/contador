package com.example.contador

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest

@Composable
fun HistoricoScreen(navController: NavController, dataStoreManager: DataStoreManager) {
    var historico by remember { mutableStateOf(listOf< String>()) }

    LaunchedEffect(Unit) {
        dataStoreManager.historico.collectLatest { dados ->
            historico = dados.toList()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Histórico de contagens", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(historico) { item ->
                Text(item)
                Divider()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Voltar")
        }
    }
}