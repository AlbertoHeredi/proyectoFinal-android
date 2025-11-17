package com.example.clase1.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VentaDao {
    @Insert
    suspend fun insertarVenta(venta: Venta)

    @Query("SELECT * FROM ventas ORDER BY fecha DESC")
    fun obtenerVentas(): Flow<List<Venta>>
}
