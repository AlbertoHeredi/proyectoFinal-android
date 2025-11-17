package com.example.clase1.ui.ViewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.clase1.data.repo.ProductoRepository

class ProductoListViewModelFactory(
    private val aplicacion: Application
): ViewModelProvider.Factory{
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance((aplicacion))
        val repo = ProductoRepository(db.productoDato())
        return ProductoListViewModel(repo) as T
    }
}