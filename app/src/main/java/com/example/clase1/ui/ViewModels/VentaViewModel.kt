package com.example.clase1.ui.ViewModels

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.db.AppDatabase
import com.example.clase1.data.local.Producto
import com.example.clase1.data.local.Venta
import com.example.clase1.data.repo.VentaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VentaViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: VentaRepository

    // Productos seleccionados en la venta actual
    var productosSeleccionados by mutableStateOf<List<Producto>>(emptyList())
        private set

    init {
        val db = AppDatabase.getDatabase(application)
        repo = VentaRepository(db.ventaDao())
    }

    val ventas: StateFlow<List<Venta>> = repo.obtenerVentas()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun registrarVenta(total: Double, productos: List<Producto>) {
        viewModelScope.launch {
            repo.registrarVenta(Venta(total = total))
            productosSeleccionados = productos // ← guardamos para el recibo
        }
    }
}



