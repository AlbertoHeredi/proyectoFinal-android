package com.example.clase1.data.repo

import com.example.clase1.data.local.Venta
import com.example.clase1.data.local.VentaDao

class VentaRepository(private val ventaDao: VentaDao) {
    fun obtenerVentas() = ventaDao.obtenerVentas()
    suspend fun registrarVenta(venta: Venta) = ventaDao.insertarVenta(venta)
}
