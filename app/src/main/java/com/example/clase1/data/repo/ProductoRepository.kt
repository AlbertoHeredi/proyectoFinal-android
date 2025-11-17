package com.example.clase1.data.repo

import android.R
import com.example.clase1.data.local.Producto
import com.example.clase1.data.local.ProductoDao

class ProductoRepository(private val dao: ProductoDao) {
    suspend fun listarProductos(): List<Producto> = dao.getProductos()
    suspend fun agregarProducto(nombre: String,precio: Double){
        dao.agregar(Producto(nombre = nombre.trim(), precio = precio))
    }
}