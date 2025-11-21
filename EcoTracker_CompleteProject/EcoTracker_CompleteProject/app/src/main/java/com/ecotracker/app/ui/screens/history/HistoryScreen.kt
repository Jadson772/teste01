package com.ecotracker.app.ui.screens.history

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ecotracker.app.ui.viewmodel.HistoryViewModel

@Composable
fun HistoryScreen(navController: NavController, vm: HistoryViewModel = hiltViewModel()) {
    val list = vm.uiState.collectAsState().value
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Histórico de medições")
        LazyColumn(modifier = Modifier.fillMaxSize()) { items(list) { item ->
            Text("\${item.parameter ?: ""} — \${item.value ?: 0.0} \${item.unit ?: ""} — \${item.timestamp ?: ""}", modifier = Modifier.padding(8.dp))
        } }
    }
}
