import androidx.collection.mutableIntSetOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ContadorViewModel : ViewModel (){
    var contador by mutableStateOf(0)

    fun incrementar() {
    this.contador++
    }
    fun reset(){
        this.contador = 0
    }
}