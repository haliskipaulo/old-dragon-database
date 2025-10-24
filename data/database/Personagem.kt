package com.example.olddragondatabase.data.database

import androidx.room.*

@Entity(tableName = "personagens")
data class Personagem(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val nome: String,
    val raca: String,
    val classe: String,
    val carisma: Int,
    val constituicao: Int,
    val destreza: Int,
    val forca: Int,
    val inteligencia: Int,
    val sabedoria: Int
)