package com.example.clase1.ui.screens
import ContadorViewModel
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clase1.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaContador(){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Contador") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ShowContador()
        }
    }

}

@Composable
private  fun ShowContador(viewModel: ContadorViewModel = viewModel()){
    ContenidoContador(
        viewModel.contador,
        viewModel::incrementar,
        viewModel::reset)
}

@Composable
private fun ContenidoContador( contador: Int,onIncrementar: () -> Unit, onReiniciar: ()-> Unit){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(26.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        ShowButton(onInc=onIncrementar, "Incrementar")
        ShowText(contador.toString())
        ShowButton(onInc=onReiniciar, "Reiniciar")
    }
}

@Composable
private fun ShowText(txt:String){
    Text(txt)
}

@Composable
private fun ShowButton(onInc:()-> Unit, txt:String){
    Button(
        onClick = onInc
    ) {
        Text(txt)
    }
}