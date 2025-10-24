package com.example.olddragondatabase.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import androidx.room.OnConflictStrategy

@Dao
interface DaoPersonagem {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(personagem: Personagem)

    @Query("SELECT * FROM personagens")
    suspend fun listAll(): List<Personagem>

    @Delete
    suspend fun deletar(personagem: Personagem)
}