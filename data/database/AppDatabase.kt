package com.example.olddragondatabase.data.database

import android.content.Context
import androidx.room.*

@Database(entities = [Personagem::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun daoPersonagem(): DaoPersonagem

    companion object {
        @Volatile
        private var INSTANCIA: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCIA ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "old_dragon_database"
                ).build()

                INSTANCIA = instancia

                instancia
            }
        }
    }
}