package com.example.practicaapp.screens.vender

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun VenderScreen(
    viewModel: VenderViewModel = viewModel(),
    onNavigateToHome: () -> Unit
){

    Column() {
        Button(onClick = { viewModel.venderProducto() }) {
            Text("Comprar")
        }
        Text("Cantidad de productos: ${viewModel.cantidadProducto}")

        if (viewModel.cantidadProducto == 0) {
            viewModel.continuar(onNavigateToHome)
        }

    }
}