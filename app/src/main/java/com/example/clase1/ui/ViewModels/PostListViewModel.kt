package com.example.clase1.ui.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.remote.PostDto
import com.example.clase1.data.repo.PostRepository
import kotlinx.coroutines.launch

data class PostListUiState(
    val cargando: Boolean = false,
    val listaPost: List<PostDto> = emptyList(),
    val error: String = ""
)

class PostListViewModel(
    private val repository: PostRepository = PostRepository()
) : ViewModel() {

    var uiState by mutableStateOf( value = PostListUiState(cargando = true))

    init {
        cargaPosts()
    }

    private fun cargaPosts() {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = "")

            try {
                val postList = repository.getPosts()
                uiState = uiState.copy(
                    cargando = false,
                    listaPost = postList,
                    error = ""
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    cargando = false,
                    error = e.message ?: "Error al conectar con servidor"
                )
            }
        }
    }
}

class PostListViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = PostRepository()
        return PostListViewModel(repo) as T
    }
}