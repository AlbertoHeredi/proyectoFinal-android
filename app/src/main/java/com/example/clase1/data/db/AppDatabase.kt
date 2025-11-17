package com.example.clase1.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.clase1.data.local.Producto
import com.example.clase1.data.local.ProductoDao
import com.example.clase1.data.local.Venta
import com.example.clase1.data.local.VentaDao

@Database(entities = [Producto::class, Venta::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao
    abstract fun ventaDao(): VentaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "minimarket_db"
                )
                    .fallbackToDestructiveMigration() // opcional
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
