package com.example.clase1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clase1.ui.ViewModels.PostListViewModel
import com.example.clase1.ui.ViewModels.PostListViewModelFactory
import com.example.clase1.ui.ViewModels.ProductoListViewModel
import com.example.clase1.ui.ViewModels.ProductoListViewModelFactory
import com.example.clase1.ui.ViewModels.VentaViewModel
import com.example.clase1.ui.screens.MenuPrincipal
import com.example.clase1.ui.screens.PantallaInicio
import com.example.clase1.ui.screens.PantallaLogin
import com.example.clase1.ui.screens.PantallaProductos
import com.example.clase1.ui.screens.PantallaRecibo
import com.example.clase1.ui.screens.PantallaRecuperar
import com.example.clase1.ui.screens.PantallaRegistrarProducto
import com.example.clase1.ui.screens.PantallaScafold
import com.example.clase1.ui.screens.PantallaVentas

class MainActivity : ComponentActivity() {
    private fun showToast(txt: String){
        Toast.makeText(this, txt, Toast.LENGTH_SHORT).show()
    }
    private val productoVM by viewModels<ProductoListViewModel>{
        ProductoListViewModelFactory(application)
    }
    private val postVM by viewModels < PostListViewModel>{
        PostListViewModelFactory()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        showToast("ONCREATE")

        setContent {
            //PantallaLogin()
            //PantallaRecuperar()
            //PantallaInicio()
            AppNavHost(productoVM, postVM)
            //val viewModel: ContadorViewModel = viewModel()
            //PantallaContador()
        }
    }

    /*override fun onStart(){
        super.onStart()
        showToast("ONSTART")
    }

    override fun onResume(){
        super.onResume()
        showToast(("ONRESUME"))
    }

    override fun onPause(){
        super.onPause()
        showToast("ONPAUSE")
    }

    override fun onStop(){
        super.onStop()
        showToast("ONSTOP")
    }

    override fun onDestroy(){
        super.onDestroy()
    }*/
}

@Composable
fun AppNavHost(productoListViewModel: ProductoListViewModel, postListViewModel: PostListViewModel) {
    val nav = rememberNavController()
    val ventaVM: VentaViewModel = viewModel()

    NavHost(nav, "login"){
        composable("login") { PantallaLogin(nav) }
        composable("home"){
            PantallaScafold(
                "Pantalla Inicio",
                {PantallaInicio(
                    onSalir = { nav.popBackStack() },
                    vm = postListViewModel
                )})
        }
        composable("recuperar"){
            PantallaScafold(
                "Pantalla Recuperar",
                {PantallaRecuperar()}
            )
        }
        composable("menu") {
            MenuPrincipal(nav)
        }
        composable("productos") {
            PantallaProductos(nav)
        }
        composable("registrar") {
            PantallaRegistrarProducto(
                onProductoRegistrado = { nav.popBackStack() }
            )
        }
        composable("ventas") { PantallaVentas(nav, ventaVM) }
        composable("recibo/{total}") { backStackEntry ->
            val total = backStackEntry.arguments?.getString("total")?.toDoubleOrNull() ?: 0.0
            // Aquí podrías pasar también los productos seleccionados vía ViewModel compartido
            PantallaRecibo(nav, total, ventaVM)
        }
    }
}