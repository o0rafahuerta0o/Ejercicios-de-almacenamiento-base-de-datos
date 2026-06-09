package com.example.basedatos.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.basedatos.model.Usuario

@Dao
interface UsuarioDao {
    @Insert
    suspend fun insertUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios")
    suspend fun getAllUsuarios(): List<Usuario>

    @Query("SELECT * FROM usuarios WHERE nombre LIKE :nombre")
    suspend fun buscarPorNombre(nombre: String): List<Usuario>
}
