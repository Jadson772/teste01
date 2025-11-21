package com.ecotracker.app.ui.screens.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ecotracker.app.ui.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(navController: NavController, vm: DashboardViewModel = hiltViewModel()) {
    val state = vm.uiState.collectAsState().value
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Eco Tracker - Dashboard")
        when (state) {
            is com.ecotracker.app.ui.viewmodel.UiState.Loading -> Text("Carregando...")
            is com.ecotracker.app.ui.viewmodel.UiState.Error -> Text("Erro: \${(state as com.ecotracker.app.ui.viewmodel.UiState.Error).message}" )
            is com.ecotracker.app.ui.viewmodel.UiState.Success -> {
                val list = (state as com.ecotracker.app.ui.viewmodel.UiState.Success).data
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { navController.navigate("history") }) {
                    Column(modifier = Modifier.padding(12.dp)) { Text("Ver histórico de medições") }
                }
                LazyColumn(modifier = Modifier.fillMaxSize()) { items(list) { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { navController.navigate("detail/" + item.id) }) {
                        Column(modifier = Modifier.padding(12.dp)) { Text(item.parameter ?: "-"); Text("Valor: \${item.value ?: 0.0} \${item.unit ?: ""}") }
                    }
                } }
            }
        }
    }
}
