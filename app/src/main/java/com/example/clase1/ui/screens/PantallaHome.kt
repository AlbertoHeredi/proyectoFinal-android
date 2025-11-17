package com.example.clase1.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.R
import com.example.clase1.data.local.Producto
import com.example.clase1.data.repo.PostRepository
import com.example.clase1.ui.ViewModels.PostListViewModel
import com.example.clase1.ui.ViewModels.ProductoListViewModel



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(onSalir: () -> Unit, vm: PostListViewModel) {


    LazyColumn {
        items(vm.uiState.listaPost) { prod ->
            ItemLista(prod.title, prod.body)
        }
    }
}

@Composable
fun ItemLista(titulo:String, detalle:String) {

        Row (modifier = Modifier.padding(8.dp)){
            MostrarImagen()
            MostrarTexto(titulo, detalle)
        }
}

@Composable
fun MostrarImagen(){
    Image(
        painterResource(R.drawable.ic_launcher_foreground),
        contentDescription = "text",
        modifier = Modifier
            .clip(CircleShape)
            .background(color = MaterialTheme.colorScheme.primary)
            .size(64.dp)
    )
}

@Composable
fun MostrarTexto(titulo: String, detalle:String){
    var esExpandido by remember { mutableStateOf(false) }
    Column (modifier = Modifier.padding(10.dp)){
        Text(titulo,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary)
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            detalle,
            style = MaterialTheme.typography.titleSmall,
            maxLines = if (esExpandido) Int.MAX_VALUE else 1)
    }
}


/*data class ItemText(val titulo:String, val detalle:String)

private val ItemList: List<ItemText> = listOf(
    ItemText("Titulo1","DetallhfghgfhgfhDetallhfghgfhgfDetallhfDetallhfghgfhgfhgfhgfhfhfghgfhfghgfhe1ghgfhgfhgfhgfhfhfghgfhfghgfhe1gfhgfhfhfghgfhfghgfhe1gfhgfhfhfghgfhfghgfhe1"),
    ItemText("Titulo2","Detalle1"),
    ItemText("Titulo3","Detalle1"),
    ItemText("Titulo4","Detalle1"),
    ItemText("Titulo5","Detalle1"),
    ItemText("Titulo6","Detalle1"),
    ItemText("Titulo7","Detalle1"),
    ItemText("Titulo8","Detalle1"),
    ItemText("Titulo9","Detalle1"),
    ItemText("Titulo10","Detalle1"),
    ItemText("Titulo11","Detalle1"),
    ItemText("Titulo12","Detalle1"),
)*/