package com.example.basedatos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.basedatos.databinding.ActivityMainBinding
import com.example.basedatos.model.Usuario
import com.example.basedatos.repositories.UsuarioRepository
import com.example.basedatos.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: UsuarioViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Usar binding.root en lugar de R.id.main
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = AppDatabase.getDatabase(this)
        val repository = UsuarioRepository(db.usuarioDao())
        viewModel = UsuarioViewModel(repository)

        // Botón para agregar usuario
        binding.btnInsert.setOnClickListener {
            val nombre = binding.ettName.text.toString()
            val edad = binding.ettAge.text.toString().toIntOrNull() ?: 0

            val usuario = Usuario(
                id = 0,
                nombre = nombre,
                edad = edad
            )
            viewModel.agregarUsuario(usuario)
        }

        // Botón para mostrar todos los usuarios
        binding.btnShowUsers.setOnClickListener {
            viewModel.cargarUsuarios()
        }

        // Botón para filtrar por nombre
        binding.ettFilter.setOnEditorActionListener { _, _, _ ->
            val filtro = binding.ettFilter.text.toString()
            if (filtro.isNotEmpty()) {
                viewModel.buscarUsuarioPorNombre(filtro)
            }
            true
        }

        // Observa los cambios en la lista de usuarios
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.usuarios.collect { listaDeUsuarios ->
                    if (listaDeUsuarios.isEmpty()) {
                        binding.tvwUsers.text = "La base de datos está vacía."
                    } else {
                        val stringBuilder = StringBuilder()
                        listaDeUsuarios.forEach { usuario ->
                            stringBuilder.append("ID: ${usuario.id} | Nombre: ${usuario.nombre} | Edad: ${usuario.edad}\n")
                        }
                        binding.tvwUsers.text = stringBuilder.toString()
                    }
                }
            }
        }
    }
}
