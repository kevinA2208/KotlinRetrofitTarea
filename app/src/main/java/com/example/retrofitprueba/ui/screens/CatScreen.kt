package com.example.retrofitprueba.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.retrofitprueba.viewmodel.CatViewModel

@Composable
fun CatScreen(viewModel: CatViewModel = viewModel()) {
    val catUrl by viewModel.catUrl.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { viewModel.fetchCat() }) {
            Text("Obtener gato aleatorio")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (catUrl.isNotEmpty()) {
            AsyncImage(
                model = catUrl,
                contentDescription = "Imagen de gato",
                modifier = Modifier.size(250.dp)
            )
        }
    }
}
