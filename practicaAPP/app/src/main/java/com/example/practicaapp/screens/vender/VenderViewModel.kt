package com.example.practicaapp.screens.vender

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel

class VenderViewModel : ViewModel() {

    var cantidadProducto by mutableStateOf(5)

    fun venderProducto() {
        if (cantidadProducto > 0) {
            cantidadProducto--
        }
    }
    fun continuar(onNavigateToHome: () -> Unit){
        onNavigateToHome()
    }
}
