package com.example.olddragondatabase.data.database

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.olddragondatabase.data.database.AppDatabase
import com.example.olddragondatabase.data.database.Personagem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.asStateFlow

class PersonagemViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).daoPersonagem()

    private val personagensAux = MutableStateFlow<List<Personagem>>(emptyList())
    val personagens = personagensAux.asStateFlow()

    init {
        listAll()
    }

    private fun listAll() {
        viewModelScope.launch {
            personagensAux.value = dao.listAll()
        }
    }

    fun inserirPersonagem(personagem: Personagem) {
        viewModelScope.launch {
            dao.insert(personagem)
            listAll()
        }
    }

    fun deletarPersonagem(personagem: Personagem) {
        viewModelScope.launch {
            dao.deletar(personagem)
            listAll()
        }
    }

    class PersonagemViewModelFactory(private val application: Application) : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PersonagemViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return PersonagemViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}