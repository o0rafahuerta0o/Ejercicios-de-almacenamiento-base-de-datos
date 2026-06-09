package com.example.basedatos.repositories

import com.example.basedatos.dao.UsuarioDao
import com.example.basedatos.model.Usuario

class UsuarioRepository(private val usuarioDao: UsuarioDao) {
    suspend fun insertUsuario(usuario: Usuario) = usuarioDao.insertUsuario(usuario)
    suspend fun getAllUsuarios(): List<Usuario> = usuarioDao.getAllUsuarios()
    suspend fun buscarPorNombre(nombre: String): List<Usuario> = usuarioDao.buscarPorNombre(nombre)
}
