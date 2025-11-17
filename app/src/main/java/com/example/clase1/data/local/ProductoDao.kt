package com.example.clase1.data.local

import android.util.Log
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ProductoDao {
    @Query("SELECT * FROM productos")
    suspend fun getProductos(): List<Producto>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(producto: Producto): Long
    
    @Update
    suspend fun actualizar(producto: Producto)
}