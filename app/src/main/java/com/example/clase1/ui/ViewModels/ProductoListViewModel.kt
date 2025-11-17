package com.example.clase1.ui.ViewModels

import android.app.Application
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clase1.data.local.AppDatabase
import com.example.clase1.data.local.Producto
import com.example.clase1.data.repo.ProductoRepository
import kotlinx.coroutines.launch

class ProductoListViewModel(
    private val repository: ProductoRepository) : ViewModel()
{
        var listaProductos by mutableStateOf<List<Producto>>(emptyList())

    init{
        //cargarDatosDefault()
        load()
    }
    private fun cargarDatosDefault (){
        viewModelScope.launch {
            val productoActuales = repository.listarProductos()

            if(productoActuales.isEmpty()){
                repository.agregarProducto("Leche Pil 1Lts", 10.00)
                repository.agregarProducto("Soda Retornable Coca Cola 2Lts", 12.00)
                repository.agregarProducto("Soda Coca Cola 3Lts", 21.00)
                repository.agregarProducto("Harina 1Kilo", 10.00)
                repository.agregarProducto("PilFrut 2Lts", 15.00)
            }
            listaProductos = repository.listarProductos()
        }
    }

    fun load(){
        viewModelScope.launch {
            listaProductos = repository.listarProductos()
        }
    }

    fun agregar(nombre:String, precio: Double){
        viewModelScope.launch {
            repository.agregarProducto(nombre,precio)
            listaProductos = repository.listarProductos()
        }
    }

    @Composable
    fun PantallaRegistrarProducto(
        vm: ProductoListViewModel = viewModel(
            factory = ProductoListViewModelFactory(LocalContext.current.applicationContext as Application)
        ),
        onProductoRegistrado: () -> Unit
    ) {
        var nombre by remember { mutableStateOf("") }
        var precio by remember { mutableStateOf("") }
        var error by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Registrar Producto", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            if (error.isNotEmpty()) {
                Text(error, color = Color.Red)
            }

            Button(
                onClick = {
                    val precioDouble = precio.toDoubleOrNull()
                    if (nombre.isBlank() || precioDouble == null) {
                        error = "Ingrese un nombre válido y un precio numérico"
                    } else {
                        vm.agregar(nombre, precioDouble)
                        onProductoRegistrado() // callback para volver a la lista
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }

}

