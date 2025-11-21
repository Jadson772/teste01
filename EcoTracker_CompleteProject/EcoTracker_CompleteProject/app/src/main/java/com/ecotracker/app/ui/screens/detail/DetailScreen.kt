package com.ecotracker.app.ui.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ecotracker.app.ui.viewmodel.DetailViewModel

@Composable
fun DetailScreen(navController: NavController, id: String, vm: DetailViewModel = hiltViewModel()) {
    LaunchedEffect(id) { vm.loadById(id) }
    val item = vm.item.collectAsState().value
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Detalhes da medição")
        if (item != null) {
            Text("Local: \${item.location}", modifier = Modifier.padding(top = 8.dp))
            Text("Parametro: \${item.parameter}", modifier = Modifier.padding(top = 4.dp))
            Text("Valor: \${item.value} \${item.unit}", modifier = Modifier.padding(top = 4.dp))
            Text("Timestamp: \${item.timestamp}", modifier = Modifier.padding(top = 4.dp))
        } else Text("Carregando...")
    }
}
